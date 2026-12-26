package com.example.dogbreedsgallery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.BreedEntity
import com.example.dogbreedsgallery.data.BreedRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException

class BreedViewModel(private val repository: BreedRepository) : ViewModel() {
    private val query = MutableStateFlow("")
    val search = query.asStateFlow()

    private val loading = MutableStateFlow(false)
    private val error = MutableStateFlow<String?>(null)

    // Одноразовые сообщения, например после добавления в избранное.
    private val messages = MutableSharedFlow<String>()
    val events = messages.asSharedFlow()

    // Объединяем данные Room, загрузку и ошибку.
    val catalog = combine(repository.breeds, loading, error) { breeds, busy, problem ->
        CatalogState(breeds, busy, problem)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, CatalogState())

    // Поиск пересчитывается при изменении текста или списка пород.
    val filtered = combine(catalog, search) { state, text ->
        state.breeds.filter { breed ->
            breed.name.contains(text.trim(), ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        refresh()
    }

    fun searchFor(text: String) {
        query.value = text
    }

    fun refresh() {
        // Не запускаем второй запрос, пока выполняется первый.
        if (loading.value) return

        loading.value = true
        error.value = null

        viewModelScope.launch {
            try {
                repository.refresh()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                error.value = when ((e as? HttpException)?.code()) {
                    401, 403 -> "Проверьте ключ The Dog API"
                    429 -> "Лимит запросов исчерпан. Повторите позже"
                    else -> "Не удалось обновить каталог. Проверьте подключение"
                }
            } finally {
                loading.value = false
            }
        }
    }

    fun photos(id: Int) = repository.photos(id)

    suspend fun loadPhotos(id: Int) {
        try {
            repository.refreshPhotos(id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            messages.emit("Галерея недоступна. Показываем сохранённые фото")
        }
    }

    fun toggleFavorite(breed: BreedEntity) {
        viewModelScope.launch {
            repository.toggleFavorite(breed.id)
            messages.emit(
                if (breed.isFavorite) {
                    "Удалено из избранного"
                } else {
                    "Добавлено в избранное"
                }
            )
        }
    }
}
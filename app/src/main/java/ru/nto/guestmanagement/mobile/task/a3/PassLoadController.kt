package ru.nto.guestmanagement.mobile.task.a3

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.nto.guestmanagement.mobile.data.PassRepository
import ru.nto.guestmanagement.mobile.model.PassScreenState

class PassLoadController(
    private val repository: PassRepository,
    private val scope: CoroutineScope,
) {
    private val _state = MutableStateFlow<PassScreenState>(PassScreenState.InitialLoading)
    val state: StateFlow<PassScreenState> = _state

    private var isRequesting = false
    private var isFirstLoad = true

    fun start() {
        if (isRequesting || !isFirstLoad) return
        isFirstLoad = false
        load()
    }

    fun refresh() {
        if (isRequesting || _state.value !is PassScreenState.Content) return
        val currentContent = _state.value as PassScreenState.Content
        _state.value = currentContent.copy(isRefreshing = true)
        load()
    }

    fun retry() {
        if (isRequesting || _state.value !is PassScreenState.InitialError) return
        _state.value = PassScreenState.InitialLoading
        load()
    }

    private fun load() {
        isRequesting = true
        scope.launch {
            val result = repository.load()
            result.onSuccess { data ->
                _state.value = PassScreenState.Content(data, isRefreshing = false, isOffline = false)
            }.onFailure { error ->
                val currentState = _state.value
                if (currentState is PassScreenState.InitialLoading) {
                    _state.value = PassScreenState.InitialError(error.message ?: "Не удалось загрузить пропуск")
                } else if (currentState is PassScreenState.Content) {
                    _state.value = currentState.copy(isRefreshing = false, isOffline = true)
                }
            }
            isRequesting = false
        }
    }
}
package fi.antero.todo.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.antero.todo.models.Todo
import fi.antero.todo.models.TodosApi
import kotlinx.coroutines.launch

sealed interface TodoUiState {
    data class Success(val todos: List<Todo>) : TodoUiState
    object Error : TodoUiState
    object Loading : TodoUiState
}

class TodoViewModel : ViewModel() {

    var todoUiState: TodoUiState by mutableStateOf(TodoUiState.Loading)
        private set

    init {
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            todoUiState = TodoUiState.Loading
            todoUiState = try {
                TodoUiState.Success(TodosApi.getInstance().getTodos())
            } catch (e: Exception) {
                TodoUiState.Error
            }
        }
    }
}

package uz.clicktask3.presentation.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uz.clicktask3.domain.param.TodoParam
import uz.clicktask3.domain.repository.TodoRepository
import javax.inject.Inject

@HiltViewModel
class AddViewModelImpl @Inject constructor(
    private val repository: TodoRepository
) : AddViewModel, ViewModel() {

    private val _title = MutableStateFlow("")
    override val title: StateFlow<String> = _title.asStateFlow()

    private val _isButtonEnabled = MutableStateFlow(false)
    override val isButtonEnabled: StateFlow<Boolean> = _isButtonEnabled.asStateFlow()

    override fun updateTitle(newTitle: String) {
        _title.value = newTitle
        _isButtonEnabled.value = newTitle.trim().isNotEmpty()
    }

    override fun addTodo() {
        val todoTitle = _title.value.trim()
        if (todoTitle.isEmpty()) return

        viewModelScope.launch {
            val newTodo = TodoParam(
                id = 0,
                title = todoTitle,
                isCompleted = false
            )
            repository.insertTodo(newTodo)

            _title.value = ""
            _isButtonEnabled.value = false
        }
    }
}
package uz.clicktask3.presentation.add

import kotlinx.coroutines.flow.StateFlow

interface AddViewModel {
    val title: StateFlow<String>
    val isButtonEnabled: StateFlow<Boolean>

    fun updateTitle(newTitle: String)
    fun addTodo()
}
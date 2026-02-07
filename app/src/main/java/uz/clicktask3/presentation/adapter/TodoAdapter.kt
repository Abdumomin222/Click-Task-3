package uz.clicktask3.presentation.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import uz.clicktask3.databinding.ItemTaskBinding
import uz.clicktask3.domain.param.TodoParam

class TodoAdapter(
    private val onCheckClick: (TodoParam) -> Unit,
    private val onDeleteClick: (TodoParam) -> Unit
) : ListAdapter<TodoParam, TodoAdapter.TodoViewHolder>(TodoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TodoViewHolder(
        private val binding: ItemTaskBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: TodoParam) {
            binding.apply {
                tvTaskName.text = todo.title
                cbTaskCompleted.isChecked = todo.isCompleted

                if (todo.isCompleted) {
                    tvTaskName.paintFlags = tvTaskName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    tvTaskName.alpha = 0.5f
                } else {
                    tvTaskName.paintFlags = tvTaskName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    tvTaskName.alpha = 1.0f
                }

                cbTaskCompleted.setOnClickListener {
                    onCheckClick(todo)
                }

                ivDelete.setOnClickListener {
                    onDeleteClick(todo)
                }
            }
        }
    }
    class TodoDiffCallback : DiffUtil.ItemCallback<TodoParam>() {
        override fun areItemsTheSame(oldItem: TodoParam, newItem: TodoParam): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TodoParam, newItem: TodoParam): Boolean {
            return oldItem == newItem
        }
    }
}
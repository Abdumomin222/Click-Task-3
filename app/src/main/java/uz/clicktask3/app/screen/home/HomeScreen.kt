package uz.clicktask3.app.screen.home

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import uz.clicktask3.R
import uz.clicktask3.databinding.HomeScreenBinding
import uz.clicktask3.presentation.adapter.TodoAdapter
import uz.clicktask3.presentation.home.HomeViewModel
import uz.clicktask3.presentation.home.HomeViewModelImpl

@AndroidEntryPoint
class HomeScreen : Fragment(R.layout.home_screen) {

    private var _binding: HomeScreenBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels<HomeViewModelImpl>()
    private lateinit var todoAdapter: TodoAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = HomeScreenBinding.bind(view)

        setupRecyclerView()
        setupSwipeToDelete()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            onCheckClick = { todo ->
                viewModel.toggleComplete(todo)
            },
            onDeleteClick = { todo ->
                viewModel.deleteTodo(todo)
            }
        )

        binding.rvTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = todoAdapter
        }
    }

    private fun setupSwipeToDelete() {
        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val todo = todoAdapter.currentList[position]
                viewModel.deleteTodo(todo)
            }
        })

        itemTouchHelper.attachToRecyclerView(binding.rvTasks)
    }

    private fun setupClickListeners() {
        binding.fabAddTask.setOnClickListener {
            findNavController().navigate(R.id.action_homeScreen_to_addScreen)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.todos.collect { todos ->
                        todoAdapter.submitList(todos)

                        binding.layoutEmptyState.isVisible = todos.isEmpty()
                        binding.rvTasks.isVisible = todos.isNotEmpty()
                    }
                }
                launch {
                    viewModel.todoCount.collect { count ->
                        binding.tvTaskCount.text = "$count ta vazifa"
                    }
                }
                launch {
                    viewModel.completedCount.collect { count ->
                        binding.tvTaskCompletedCount.text = "tugatilgan vazifalar $count"
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
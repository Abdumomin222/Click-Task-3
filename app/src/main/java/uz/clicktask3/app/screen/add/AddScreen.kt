package uz.clicktask3.app.screen.add

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import uz.clicktask3.R
import uz.clicktask3.databinding.AddScreenBinding
import uz.clicktask3.presentation.add.AddViewModel
import uz.clicktask3.presentation.add.AddViewModelImpl

@AndroidEntryPoint
class AddScreen : Fragment(R.layout.add_screen) {
    private var _binding: AddScreenBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AddViewModel by viewModels<AddViewModelImpl>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = AddScreenBinding.bind(view)

        setupClickListeners()
        setupTextWatcher()
        observeViewModel()
    }

    private fun setupClickListeners() {
        binding.btnAddTask.setOnClickListener {
            viewModel.addTodo()
            findNavController().navigateUp()
        }
    }

    private fun setupTextWatcher() {
        binding.etTaskName.addTextChangedListener { text ->
            viewModel.updateTitle(text.toString())
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.title.collect { title ->
                        binding.tvCharacterCount.text = "${title.length}/100"
                    }
                }
                launch {
                    viewModel.isButtonEnabled.collect { isEnabled ->
                        binding.btnAddTask.isEnabled = isEnabled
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
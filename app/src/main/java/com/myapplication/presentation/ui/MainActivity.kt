package com.myapplication.presentation.ui

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.myapplication.R
import com.myapplication.databinding.ActivityMainBinding
import com.myapplication.databinding.AddTaskItemBinding
import com.myapplication.domain.model.Task
import com.myapplication.presentation.adapter.TaskAdapter
import com.myapplication.presentation.viewModel.TaskViewModel
import com.myapplication.utlis.setStatusBarColor
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()

    private lateinit var taskAdapter: TaskAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStatusBarColor(Color.parseColor("#D9D2D9"), isLight = false, this)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initView() // setup UI + recycler
        initController() // setup click listeners
    }

    private fun initView() {

        // Adapter handles item click (edit/delete)
        taskAdapter = TaskAdapter(object : TaskAdapter.TaskClickListener {
            override fun onEdit(task: Task) {
                bottomSheet(task)
            }

            override fun onDelete(task: Task) {
                viewModel.deleteNote(task)
            }
        })


        binding.taskRecycler.adapter = taskAdapter
        viewModel.tasks.observe(this) { list ->
            taskAdapter.submitList(list)
        }

        // Load initial data
        viewModel.loadTasks()

    }

    private fun initController() {

        // Open add task bottom sheet
        binding.addBtn.setOnClickListener {
            bottomSheet()
        }

        // Search filter on typing
        binding.etSearch.addTextChangedListener { text ->
            viewModel.search(text.toString())
        }

    }


    private var bottomSheetDialog: BottomSheetDialog? = null
    private lateinit var bBinding: AddTaskItemBinding

    private fun bottomSheet(task: Task? = null) {
        if (bottomSheetDialog != null) {
            bottomSheetDialog?.dismiss()
        }

        bBinding = AddTaskItemBinding.inflate(LayoutInflater.from(this))
        bottomSheetDialog = BottomSheetDialog(this, R.style.AppBottomSheetDialogTheme)
        bottomSheetDialog?.behavior?.isFitToContents = true
        bottomSheetDialog?.behavior?.state = BottomSheetBehavior.STATE_EXPANDED
        bottomSheetDialog?.setContentView(bBinding.root)
        bottomSheetDialog?.show()

// If editing a task → prefill fields
        if (task != null) {
            bBinding.ivTitle.setText(task.title)
            bBinding.ivDesc.setText(task.description)
            bBinding.addBtn.text = "Edit Task"
        } else {
            bBinding.addBtn.text = "Add Task"
        }

        bBinding.close.setOnClickListener {
            bottomSheetDialog?.dismiss()
        }

        bBinding.addBtn.setOnClickListener {
            if (validateInputs()) {
                if (task != null) {
                    val updatedTask = task.copy(
                        title = bBinding.ivTitle.text.toString(),
                        description = bBinding.ivDesc.text.toString()
                    )
                    viewModel.editTask(updatedTask)
                } else {
                    viewModel.addTask(
                        Task(
                            title = bBinding.ivTitle.text.toString(),
                            description = bBinding.ivDesc.text.toString(),
                        )
                    )
                }

                bottomSheetDialog?.dismiss()
                viewModel.loadTasks()
            }
        }
    }

    // Basic input validation
    fun validateInputs(): Boolean {
        val title = bBinding.ivTitle.text.toString().trim()
        val desc = bBinding.ivDesc.text.toString().trim()
        if (title.isNullOrEmpty()) {
            Toast.makeText(this, "Please enter title", Toast.LENGTH_SHORT).show()
            return false
        } else if (desc.isNullOrEmpty()) {
            Toast.makeText(this, "Please enter description", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }


}
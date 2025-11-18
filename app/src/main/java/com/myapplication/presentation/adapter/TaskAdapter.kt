package com.myapplication.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.myapplication.databinding.TaskItemBinding
import com.myapplication.domain.model.Task

class TaskAdapter(private val listener: TaskClickListener) :
    ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffUtilCallBack()) {

    inner class TaskViewHolder(val binding: TaskItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = TaskItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }


    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = getItem(position)
        holder.binding.apply {
            ivTitle.text = task.title
            ivDesc.text = task.description

            editBtn.setOnClickListener { listener.onEdit(task) }
            deleteBtn.setOnClickListener { listener.onDelete(task) }
        }

    }

    interface TaskClickListener {
        fun onEdit(note: Task)
        fun onDelete(note: Task)
    }

}
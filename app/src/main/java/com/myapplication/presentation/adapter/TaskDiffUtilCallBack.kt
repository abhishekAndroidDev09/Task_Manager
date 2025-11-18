package com.myapplication.presentation.adapter

import androidx.recyclerview.widget.DiffUtil
import com.myapplication.domain.model.Task

class TaskDiffUtilCallBack : DiffUtil.ItemCallback<Task>() {

    override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
        return oldItem == newItem
    }
}

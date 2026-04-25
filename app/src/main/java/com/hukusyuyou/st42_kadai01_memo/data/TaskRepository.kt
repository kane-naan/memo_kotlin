package com.hukusyuyou.st42_kadai01_memo.data

import com.hukusyuyou.st42_kadai01_memo.data.local.Task
import com.hukusyuyou.st42_kadai01_memo.data.local.TaskDao
import kotlinx.coroutines.flow.Flow

class TaskRepository {
    class TaskRepository(private val taskDao: TaskDao){
        // 全件取得
        val allTasks: Flow<List<Task>> = taskDao.getAlltasks()

        // 追加
        suspend fun insert(task: Task){
            taskDao.insertTask(task)
        }

        // 更新
        suspend fun update(task: Task){
            taskDao.updateTask(task)
        }

        // 削除
        suspend fun delete(task: Task){
            taskDao.deleteTask(task)
        }

    }
}
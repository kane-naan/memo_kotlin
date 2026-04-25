package com.hukusyuyou.st42_kadai01_memo.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao{
    // 全件取得
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAlltasks(): Flow<List<Task>> // Flowを使う事でテーブルを監視し、データが変更されると勝手にデータを取得するようになる

    // 1件取得
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Int): Task?

    // 登録
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)

    // 更新
    @Update
    suspend fun updateTask(task: Task)

    // 削除
    @Delete
    suspend fun deleteTask(task: Task)

}
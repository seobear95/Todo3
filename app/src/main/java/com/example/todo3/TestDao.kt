package com.example.todo3

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TestDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertOrUpdate(testModel: TestModel)

    @Query("SELECT * FROM test_model_table ORDER BY date DESC")
    fun getAllTestModels(): List<TestModel>

    @Query("SELECT * FROM test_model_table WHERE date = :date LIMIT 1")
    fun findByDate(date: String): TestModel?

    @Query("DELETE FROM test_model_table WHERE id = :id")
    fun deleteById(id: String)

    @Query("UPDATE test_model_table SET date = :title, description = :description WHERE id = :id")
    fun updateById(id: String, title: String, description: String)
}

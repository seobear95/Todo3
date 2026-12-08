package com.example.todo3

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "test_model_table")
data class TestModel(
    @PrimaryKey
    var id: String = "",
    var date: String? = "",
    var description: String? = ""
)

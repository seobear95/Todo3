package com.example.todo3

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import java.util.UUID

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val testDao: TestDao = AppDatabase.getInstance(application).testDao()

    val allTestModels by lazy { MutableLiveData<List<TestModel>>() }

    fun addTestModel(title: String, description: String) {
        val newModel = TestModel(
            id = UUID.randomUUID().toString(),
            date = title,
            description = description
        )
        testDao.insertOrUpdate(newModel)
        selectAllTestModel()
    }

    fun selectAllTestModel() {
        this.allTestModels.value = testDao.getAllTestModels()
    }

    fun selectToDo(date: String): TestModel? {
        return testDao.findByDate(date)
    }

    fun deleteTestModel(id: String) {
        testDao.deleteById(id)
        selectAllTestModel()
    }

    fun updateTestModel(id: String, title: String, description: String) {
        testDao.updateById(id, title, description)
        selectAllTestModel()
    }
}

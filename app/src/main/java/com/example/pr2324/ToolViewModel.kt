package com.example.pr2324

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ToolViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val toolDao = db.toolDao()
    private val categoryDao = db.categoryDao()
    private val materialDao = db.materialDao()

    private val _tools = MutableStateFlow<List<ToolWithRelations>>(emptyList())
    val tools: StateFlow<List<ToolWithRelations>> = _tools

    init {
        viewModelScope.launch(Dispatchers.IO) {
            initDatabase()
            _tools.value = toolDao.getToolsWithDetails()
        }
    }

    private suspend fun initDatabase() {

        if (categoryDao.getAll().isNotEmpty()) return


        val catMiningId = categoryDao.insert(Category(name = "Добыча")).toInt()
        val catBuildId = categoryDao.insert(Category(name = "Строительство")).toInt()


        val matIronId = materialDao.insert(Material(name = "Железо", durability = 250)).toInt()
        val matStoneId = materialDao.insert(Material(name = "Камень", durability = 100)).toInt()


        toolDao.insert(Tool(name = "Кирка", damage = 10, categoryId = catMiningId, materialId = matIronId))
        toolDao.insert(Tool(name = "Топор", damage = 8, categoryId = catBuildId, materialId = matStoneId))
    }
}

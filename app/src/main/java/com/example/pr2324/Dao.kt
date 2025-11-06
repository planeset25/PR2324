package com.example.pr2324

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface CategoryDao {
    @Query("SELECT * FROM Category")
    suspend fun getAll(): List<Category>

    @Insert
    suspend fun insert(category: Category): Long
}


@Dao
interface MaterialDao {
    @Query("SELECT * FROM Material")
    suspend fun getAll(): List<Material>

    @Insert
    suspend fun insert(material: Material): Long
}



@Dao
interface ToolDao {
    @Insert
    suspend fun insert(tool: Tool)

    @Query("""
        SELECT Tool.*, Category.name AS categoryName, Material.name AS materialName
        FROM Tool
        JOIN Category ON Tool.categoryId = Category.id
        JOIN Material ON Tool.materialId = Material.id
    """)
    suspend fun getToolsWithDetails(): List<ToolWithRelations>
}

package com.example.pr2324

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

@Entity
data class  Material(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val durability: Int
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(entity = Material::class,
            parentColumns = ["id"],
            childColumns = ["materialId"],
            onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("categoryId"), Index("materialId")]
)
data class Tool(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val damage: Int,
    val categoryId: Int,
    val materialId: Int
)

data class ToolWithRelations(
    @Embedded val tool: Tool,
    @ColumnInfo(name = "categoryName") val categoryName: String,
    @ColumnInfo(name = "materialName") val materialName: String
    )
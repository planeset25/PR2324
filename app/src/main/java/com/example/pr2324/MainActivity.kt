package com.example.pr2324

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pr2324.ui.theme.PR2324Theme

class MainActivity : ComponentActivity() {

    private val viewModel: ToolViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PR2324Theme {
                ToolListScreen(viewModel)
            }
        }
    }
}

@Composable
fun ToolListScreen(viewModel: ToolViewModel) {
    val tools by viewModel.tools.collectAsState()

    LazyColumn (modifier = Modifier.fillMaxSize()) {
        items(tools) { tool ->
            Text(text = "${tool.tool.name} — ${tool.categoryName}, ${tool.materialName}")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ToolListPreview() {
    val fakeTools = listOf(
        ToolWithRelations(Tool(1, "Кирка", 10, 1, 1), "Добыча", "Железо"),
        ToolWithRelations(Tool(2, "Топор", 8, 2, 1), "Строительство", "Камень")
    )
    PR2324Theme {
        LazyColumn (modifier = Modifier.fillMaxSize()){
            items(fakeTools) { tool ->
                Text("${tool.tool.name} — ${tool.categoryName}, ${tool.materialName}")
            }
        }
    }
}


package com.example.ar.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ar.R
import com.example.ar.ui.components.*

data class Project(
    val title: String,
    val date: String,
    val image: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectsScreen(
    onBackClick: () -> Unit
) {
    val projects = listOf(
        Project("Salon Moderne", "12/04/2024", R.drawable.salon),
        Project("Chambre classique", "05/04/2024", R.drawable.chambre),
        Project("Bureau", "28/03/2024", R.drawable.bureau)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mes Projets AR", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        // Using a simple text or icon for back if needed, 
                        // but since it's a main screen, maybe no back? 
                        // User's MainActivity had onBackClick = { navController.popBackStack() }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Retrouvez ici vos designs sauvegardés",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(projects) { project ->
                    ProjectCard(
                        title = project.title,
                        date = project.date,
                        imageRes = project.image
                    )
                }
            }
        }
    }
}

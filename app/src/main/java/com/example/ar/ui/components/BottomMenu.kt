package com.example.ar.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ar.R

@Composable
fun BottomMenu(
    navController: NavController,
    currentRoute: String
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
            .shadow(12.dp, RoundedCornerShape(50.dp))
            .clip(RoundedCornerShape(50.dp))
            .background(Color(0xFFCFDEEC))
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomItem("Accueil", R.drawable.ic_home, currentRoute == "home") {
                if (currentRoute != "home") navController.navigate("home")
            }
            BottomItem("Catalogue", R.drawable.ic_catalogue, currentRoute == "catalogue") {
                if (currentRoute != "catalogue") navController.navigate("catalogue")
            }
            BottomItem("Mes Projets", R.drawable.ic_image, currentRoute == "projects") {
                if (currentRoute != "projects") navController.navigate("projects")
            }
            BottomItem("Profil", R.drawable.ic_user, currentRoute == "profile") {
                if (currentRoute != "profile") navController.navigate("profile")
            }
        }
    }
}

@Composable
fun BottomItem(label: String, icon: Int, isSelected: Boolean, onClick: () -> Unit) {
    val color = if (isSelected) Color(0xFF1A0BE9) else Color.Gray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(4.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(22.dp)
        )
        Text(text = label, fontSize = 10.sp, color = color)
    }
}

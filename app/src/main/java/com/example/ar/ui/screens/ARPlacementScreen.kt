package com.example.ar.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ar.ui.components.TopBar
import io.github.sceneview.ar.ArSceneView
import io.github.sceneview.ar.node.ArModelNode
import io.github.sceneview.ar.node.PlacementMode

@Composable
fun ARPlacementScreen(
    modelName: String,
    onNavigateHome: () -> Unit
) {
    var isMenuOpen by remember { mutableStateOf(false) }
    var modelNode by remember { mutableStateOf<ArModelNode?>(null) }

    val customBlue = Color(0xFF3D5AFE)

    Box(modifier = Modifier.fillMaxSize()) {
        
        // الكاميرا الحقيقية (AR View)
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                ArSceneView(context).apply {
                    // إنشاء الموديل باستعمال الـ Engine ديال الـ SceneView
                    val node = ArModelNode(
                        engine = engine,
                        modelGlbFileLocation = "models/$modelName",
                        autoAnimate = true,
                        scaleToUnits = 0.8f
                    )
                    addChild(node)
                    modelNode = node
                    
                    // إعداد النقرات
                    onTapAr = { hitResult, _ ->
                        node.anchor()
                    }
                }
            }
        )

        // الواجهة (UI Overlay)
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp)
        ) {
            TopBar(
                onMenuClick = { isMenuOpen = !isMenuOpen },
                onLogoClick = { onNavigateHome() }
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Buttons: Annuler / Déplacer
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                SmallActionBtn("Annuler") { 
                    modelNode?.detachAnchor()
                }
                SmallActionBtn("Déplacer") {
                    // Automatically handled by SceneView
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Text Instructions
            Surface(
                color = Color.Black.copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = "وجه الكاميرا للأرض واضغط لوضع الأثاث",
                    color = Color.White,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Button Valider
            Button(
                onClick = { /* Save project logic */ },
                modifier = Modifier.align(Alignment.CenterHorizontally).width(200.dp).height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Valider Placement", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Viewfinder
        Box(
            modifier = Modifier.fillMaxWidth(0.7f).height(180.dp).align(Alignment.Center)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val stroke = 4f
                drawRect(color = customBlue, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            }
            val corners = listOf(Alignment.TopStart, Alignment.TopEnd, Alignment.BottomStart, Alignment.BottomEnd)
            corners.forEach {
                Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color.White).align(it))
            }
        }
        
        // Side Menu Logic
        if (isMenuOpen) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable { isMenuOpen = false }
            )

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(220.dp)
                    .background(Color.White)
                    .padding(20.dp)
            ) {
                Text("SmartHome", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1A0BE9))
                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    "Accueil",
                    color = Color(0xFF1A0BE9),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            isMenuOpen = false
                            onNavigateHome()
                        }
                        .padding(12.dp)
                )
            }
        }
    }
}

@Composable
fun SmallActionBtn(text: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { onClick() },
        color = Color.Black.copy(alpha = 0.6f)
    ) {
        Text(text, color = Color.White, modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp), fontSize = 12.sp)
    }
}

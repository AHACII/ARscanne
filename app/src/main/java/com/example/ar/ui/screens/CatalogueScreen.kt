package com.example.ar.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ar.data.ApiProduct
import com.example.ar.data.RetrofitInstance

// الألوان الموحدة ديال البروجي
val LightBg = Color(0xFFFFFFFF)
val MainBlack = Color(0xFF1A1A1A)
val AccentBlue = Color(0xFF3D5AFE)
val SoftGray = Color(0xFFF5F7FA)
val GrayText = Color(0xFF717171)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogueScreen(onBackClick: () -> Unit, onProductClick: (ApiProduct) -> Unit) {
    // 1. الحالات (States)
    var productList by remember { mutableStateOf(listOf<ApiProduct>()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // 2. جلب البيانات من Spring Boot
    LaunchedEffect(Unit) {
        try {
            productList = RetrofitInstance.api.getProducts()
            isLoading = false
        } catch (e: Exception) {
            errorMessage = "Impossible de se connecter au serveur (Port 8081)"
            isLoading = false
        }
    }

    Scaffold(
        containerColor = LightBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Catalogue AR", fontWeight = FontWeight.Black, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = MainBlack)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = LightBg)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            // شريط البحث (Search Bar) - غير ديكور حالياً
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Rechercher un meuble...", color = GrayText) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                shape = RoundedCornerShape(15.dp),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GrayText) },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = SoftGray,
                    focusedContainerColor = SoftGray,
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = AccentBlue
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // منطق العرض (Loading / Error / List)
            when {
                isLoading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AccentBlue)
                    }
                }
                errorMessage != null -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("⚠️", fontSize = 40.sp)
                        Text(errorMessage!!, color = Color.Red, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        Button(
                            onClick = { isLoading = true; errorMessage = null /* إعادة المحاولة */ },
                            modifier = Modifier.padding(top = 16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MainBlack)
                        ) {
                            Text("Réessayer")
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(bottom = 20.dp)
                    ) {
                        items(productList) { product ->
                            ProductItemCard(
                                product = product,
                                onVoirClick = { onProductClick(product) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductItemCard(product: ApiProduct, onVoirClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SoftGray),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // بلاصة التصويرة (Placeholder)
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.White, RoundedCornerShape(15.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("📦", fontSize = 30.sp) // أيقونة مؤقتة
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MainBlack
                )
                Text(
                    text = "${product.price} DH",
                    fontSize = 16.sp,
                    color = AccentBlue,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // بوطونة Voir
                Button(
                    onClick = onVoirClick,
                    modifier = Modifier.height(36.dp).width(100.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MainBlack),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Voir en AR", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
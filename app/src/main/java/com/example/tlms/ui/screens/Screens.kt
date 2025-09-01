package com.example.tlms.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tlms.viewmodel.CourseViewModel
import com.example.tlms.R

@Composable
fun HomeScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Добро пожаловать в TLMS", style = MaterialTheme.typography.headlineSmall)
    }
}

@Composable
fun LearningScreen(navController: NavController, vm: CourseViewModel) {
    var query by remember { mutableStateOf("") }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                placeholder = { Text("Поиск курсов") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
        item {
            Text("Рекомендуем для вас", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            PromoGrid(onTileClick = { /* navigate to curated collections */ })
        }
        item {
            Text("Популярные курсы", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            PopularGrid(navController = navController, vm = vm)
        }
        item {
            DiscountAndCategories(onDiscountClick = { /* maybe open promo */ }, onCategoriesClick = { /* categories */ })
        }
        item {
            Text("Ваш прогресс", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            ProgressGrid(vm = vm, navController = navController)
        }
        items(vm.courses.filter { it.title.contains(query, true) || it.description.contains(query, true) }) { course ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth().animateContentSize(),
                onClick = { navController.navigate("course/${course.id}") }
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Image(painterResource(R.drawable.ic_lesson), contentDescription = null, modifier = Modifier.size(72.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(course.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(course.description, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    LinearProgressIndicator(progress = { course.progress }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { navController.navigate("course/${course.id}") }, modifier = Modifier.weight(1f)) { Text(if (vm.startedCourses[course.id] == true) "Продолжить" else "Начать") }
                        OutlinedButton(onClick = { navController.navigate("payment/${course.id}") }) { Text("${course.priceRub} ₽") }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun PromoGrid(onTileClick: (String) -> Unit) {
    val tiles = listOf(
        Triple("Основы программиро", Icons.Default.Lightbulb, Color(0xFFFFD633)),
        Triple("Профессия маркетолога", Icons.Default.School, Color(0xFF55A6FF)),
        Triple("Инвестиции", Icons.Default.TrendingUp, Color(0xFF40C29A)),
        Triple("Сторителлинг", Icons.Default.Campaign, Color(0xFFB085F5))
    )
    LazyVerticalGrid(columns = GridCells.Fixed(4), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.height(190.dp)) {
        items(tiles) { (title, icon, bg) ->
            ElevatedCard(onClick = { onTileClick(title) }) {
                Column(modifier = Modifier.size(160.dp, 160.dp).padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
                    Box(modifier = Modifier.size(56.dp)) { Icon(icon, null, tint = Color.Black, modifier = Modifier.fillMaxSize()) }
                    Text(title, style = MaterialTheme.typography.labelLarge, maxLines = 2)
                }
            }
        }
    }
}

@Composable
private fun PopularGrid(navController: NavController, vm: CourseViewModel) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        val left = vm.courses.getOrNull(0)
        val right = vm.courses.getOrNull(1)
        if (left != null) {
            ElevatedCard(onClick = { navController.navigate("course/${left.id}") }, modifier = Modifier.weight(1f)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Excel за\n30 дней", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
                    Image(painterResource(R.drawable.ic_lesson), null, modifier = Modifier.height(80.dp).fillMaxWidth())
                }
            }
        }
        if (right != null) {
            ElevatedCard(onClick = { navController.navigate("course/${right.id}") }, modifier = Modifier.weight(1f)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Лидерство\nдля руководителей", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Повышайте свои\nлидерские навыки")
                    }
                }
            }
        }
    }
}

@Composable
private fun DiscountAndCategories(onDiscountClick: () -> Unit, onCategoriesClick: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        ElevatedCard(onClick = onDiscountClick, modifier = Modifier.weight(1f)) {
            Column(Modifier.padding(16.dp)) {
                Text("Скидка 50%\nна один курс", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Icon(Icons.Default.TrendingUp, contentDescription = null)
            }
        }
        ElevatedCard(onClick = onCategoriesClick, modifier = Modifier.weight(1f)) {
            Column(Modifier.padding(16.dp)) {
                Text("Новые\nкатегории", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Icon(Icons.Default.Category, contentDescription = null)
            }
        }
    }
}

@Composable
private fun ProgressGrid(vm: CourseViewModel, navController: NavController) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        vm.courses.take(2).forEach { course ->
            ElevatedCard(onClick = { navController.navigate("course/${course.id}") }, modifier = Modifier.weight(1f)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(course.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold)
                    LinearProgressIndicator(progress = { course.progress }, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
fun CourseDetailScreen(navController: NavController, vm: CourseViewModel, courseId: String) {
    val course = vm.getCourseById(courseId)
    if (course == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Курс не найден") }
        return
    }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Image(painterResource(R.drawable.ic_lesson), contentDescription = null, modifier = Modifier.fillMaxWidth().height(140.dp))
        }
        Text(course.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(course.description)
        LinearProgressIndicator(progress = { course.progress }, modifier = Modifier.fillMaxWidth())
        Text("Модули:", style = MaterialTheme.typography.titleMedium)
        course.modules.forEachIndexed { index, module ->
            ElevatedCard(modifier = Modifier.fillMaxWidth(), onClick = {
                vm.markStarted(course.id)
                navController.navigate("lesson/${course.id}/${index}")
            }) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${index + 1}. ${module.title}", fontWeight = FontWeight.SemiBold)
                        Text(module.content, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    Button(onClick = {
                        vm.markStarted(course.id)
                        navController.navigate("lesson/${course.id}/${index}")
                    }) { Text("Открыть") }
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Button(onClick = { vm.markStarted(course.id); navController.navigate("lesson/${course.id}/0") }, modifier = Modifier.fillMaxWidth()) { Text("Начать/Продолжить курс") }
    }
}

@Composable
fun LessonScreen(navController: NavController, vm: CourseViewModel, courseId: String, moduleIndex: Int) {
    val course = vm.getCourseById(courseId)
    if (course == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Курс не найден") }
        return
    }
    val safeIndex = moduleIndex.coerceIn(0, course.modules.lastIndex)
    val module = course.modules[safeIndex]

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Image(painterResource(R.drawable.ic_lesson), contentDescription = null, modifier = Modifier.fillMaxWidth().height(140.dp))
        }
        Text(module.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(module.content.repeat(5))
        Spacer(Modifier.weight(1f))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { navController.popBackStack() }, modifier = Modifier.weight(1f)) { Text("Назад") }
            Button(onClick = {
                val next = safeIndex + 1
                val progress = (next.toFloat() / course.modules.size)
                vm.updateProgress(course.id, progress)
                if (next <= course.modules.lastIndex) navController.navigate("lesson/${course.id}/$next") else navController.popBackStack()
            }, modifier = Modifier.weight(1f)) { Text(if (safeIndex < course.modules.lastIndex) "Следующий модуль" else "Завершить") }
        }
    }
}

@Composable
fun PaymentsScreen(navController: NavController, vm: CourseViewModel) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Выберите курс для оплаты из каталога")
    }
}

@Composable
fun CoursePaymentScreen(navController: NavController, vm: CourseViewModel, courseId: String) {
    val course = vm.getCourseById(courseId)
    if (course == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Курс не найден") }
        return
    }
    var promo by remember { mutableStateOf("") }
    var cardIndex by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Image(painterResource(R.drawable.ic_promo_learn), contentDescription = null, modifier = Modifier.fillMaxWidth().height(120.dp))
        }
        Text("Оплата курса", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(course.title, style = MaterialTheme.typography.titleMedium)
        Text("Цена: ${course.priceRub} ₽")
        OutlinedTextField(value = promo, onValueChange = { promo = it }, label = { Text("Промо-код") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Карта:")
            OutlinedButton(onClick = { cardIndex = (cardIndex + 1) % vm.availableCards.size }) {
                Text(vm.availableCards[cardIndex])
            }
        }
        Button(onClick = { vm.markStarted(course.id); navController.navigate("course/${course.id}") }, modifier = Modifier.fillMaxWidth()) { Text("Оплатить") }
    }
}

@Composable
fun ProfileScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Профиль", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Статус: клиент банка")
    }
}

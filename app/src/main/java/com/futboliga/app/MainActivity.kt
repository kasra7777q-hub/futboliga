package com.futboliga.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF18A66A)
private val Gold = Color(0xFFE2B85B)
private val Dark = Color(0xFF101A17)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FutboligaApp() }
    }
}

@Composable
fun FutboligaApp() {
    var selected by remember { mutableIntStateOf(0) }
    var darkMode by remember { mutableStateOf(true) }
    val bg = if (darkMode) Dark else Color(0xFFF4F7F5)
    val surface = if (darkMode) Color(0xFF1B2923) else Color.White
    val ink = if (darkMode) Color.White else Color(0xFF15221C)
    MaterialTheme(colorScheme = if (darkMode)
        darkColorScheme(primary = Green, background = bg, surface = surface)
    else lightColorScheme(primary = Green, background = bg, surface = surface)) {
        Scaffold(
            containerColor = bg,
            bottomBar = {
                NavigationBar(containerColor = surface) {
                    val labels = listOf("خانه", "لیگ‌ها", "نتایج", "اخبار", "تیم‌ها")
                    val icons = listOf(Icons.Default.Home, Icons.Default.EmojiEvents,
                        Icons.Default.SportsSoccer, Icons.Default.Article, Icons.Default.Groups)
                    labels.forEachIndexed { index, label ->
                        NavigationBarItem(selected = selected == index,
                            onClick = { selected = index },
                            icon = { Icon(icons[index], contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) })
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Row(Modifier.fillMaxWidth().padding(top = 18.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("فوتبالیگا", color = Green, fontSize = 27.sp,
                                fontWeight = FontWeight.Black)
                            Text("نبض فوتبال ایران", color = ink.copy(alpha = .7f), fontSize = 12.sp)
                        }
                        IconButton(onClick = { darkMode = !darkMode }) {
                            Icon(if (darkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = "تغییر پوسته", tint = Gold)
                        }
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.NotificationsNone, contentDescription = "اعلان‌ها", tint = ink)
                        }
                    }
                }
                item { SectionTitle("مسابقات امروز", ink) }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface),
                        shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("لیگ برتر ایران", color = Gold, fontWeight = FontWeight.Bold)
                                Text("نمونه نمایشی", color = ink.copy(alpha = .55f), fontSize = 10.sp)
                            }
                            Spacer(Modifier.height(20.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.CenterVertically) {
                                Team("پرسپولیس", "پ")
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("۱۸:۰۰", color = ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                    Text("امروز", color = ink.copy(alpha = .6f), fontSize = 11.sp)
                                }
                                Team("استقلال", "ا")
                            }
                            Spacer(Modifier.height(12.dp))
                            HorizontalDivider(color = ink.copy(alpha = .1f))
                            Text("برنامه مسابقات پس از اتصال منبع داده نمایش داده می‌شود",
                                color = ink.copy(alpha = .6f), fontSize = 10.sp,
                                modifier = Modifier.padding(top = 10.dp))
                        }
                    }
                }
                item { SectionTitle("جدول لیگ برتر", ink) }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface),
                        shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(14.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("تیم", color = ink.copy(alpha = .6f), fontSize = 11.sp)
                                Text("بازی  |  امتیاز", color = ink.copy(alpha = .6f), fontSize = 11.sp)
                            }
                            listOf("تیم نمونه اول", "تیم نمونه دوم", "تیم نمونه سوم").forEachIndexed { i, team ->
                                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Text("${i + 1}", color = Gold, fontWeight = FontWeight.Bold,
                                        modifier = Modifier.width(28.dp))
                                    Text(team, color = ink, modifier = Modifier.weight(1f), fontSize = 13.sp)
                                    Text("${10 - i}       ${25 - i * 3}", color = ink,
                                        fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                                }
                                if (i != 2) HorizontalDivider(color = ink.copy(alpha = .08f))
                            }
                            Text("داده‌های جدول فعلاً نمونه هستند", color = ink.copy(alpha = .55f), fontSize = 10.sp)
                        }
                    }
                }
                item { SectionTitle("آخرین اخبار", ink) }
                items(3) { index ->
                    val headlines = listOf("اخبار و نقل‌وانتقالات فوتبال ایران",
                        "گزارش و تحلیل مسابقات هفته", "مصاحبه و حواشی تیم‌ها")
                    Card(colors = CardDefaults.cardColors(containerColor = surface),
                        shape = RoundedCornerShape(14.dp)) {
                        Row(Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(42.dp).background(Green.copy(alpha = .15f), CircleShape),
                                contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Article, contentDescription = null, tint = Green)
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(headlines[index], color = ink, fontWeight = FontWeight.Medium, fontSize = 13.sp)
                        }
                    }
                }
                item { Spacer(Modifier.height(8.dp)) }
            }
        }
    }
}

@Composable
private fun Team(name: String, mark: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(54.dp).background(Green.copy(alpha = .18f), CircleShape),
            contentAlignment = Alignment.Center) {
            Text(mark, color = Green, fontSize = 24.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(6.dp))
        Text(name, color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}

@Composable
private fun SectionTitle(title: String, color: Color) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(4.dp).height(20.dp).background(Green, RoundedCornerShape(4.dp)))
        Spacer(Modifier.width(8.dp))
        Text(title, color = color, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

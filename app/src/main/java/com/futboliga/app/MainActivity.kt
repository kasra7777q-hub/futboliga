package com.futboliga.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val Green = Color(0xFF16D995)
private val Gold = Color(0xFFFFC857)
private val Background = Color(0xFF07130F)
private val CardBg = Color(0xFF10231B)
private val CardAlt = Color(0xFF19382B)
private val TextMain = Color(0xFFF3FBF6)
private val TextMuted = Color(0xFF9AB2A5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FutboligaApp() }
    }
}

@Composable
fun FutboligaApp() {
    var dark by remember { mutableStateOf(true) }
    var tab by remember { mutableIntStateOf(0) }
    var league by remember { mutableIntStateOf(0) }
    val bg = if (dark) Background else Color(0xFFF2F7F4)
    val surface = if (dark) CardBg else Color.White
    val ink = if (dark) TextMain else Color(0xFF10251B)
    val muted = if (dark) TextMuted else Color(0xFF71877B)

    MaterialTheme(colorScheme = if (dark) darkColorScheme(primary = Green, secondary = Gold, background = bg, surface = surface)
        else lightColorScheme(primary = Color(0xFF087C50), secondary = Color(0xFFB27A12), background = bg, surface = surface)) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Scaffold(
                containerColor = bg,
                bottomBar = {
                    NavigationBar(containerColor = surface, tonalElevation = 10.dp) {
                        val labels = listOf("خانه", "لیگ‌ها", "نتایج", "اخبار", "بیشتر")
                        val icons = listOf(Icons.Default.Home, Icons.Default.EmojiEvents, Icons.Default.SportsSoccer, Icons.Default.Article, Icons.Default.GridView)
                        labels.forEachIndexed { i, label ->
                            NavigationBarItem(
                                selected = tab == i, onClick = { tab = i },
                                icon = { Icon(icons[i], label, modifier = Modifier.size(21.dp)) },
                                label = { Text(label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = Green, selectedTextColor = Green,
                                    indicatorColor = Green.copy(alpha = .13f), unselectedIconColor = muted, unselectedTextColor = muted)
                            )
                        }
                    }
                }
            ) { padding ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 26.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(46.dp).clip(RoundedCornerShape(15.dp))
                                .background(Brush.linearGradient(listOf(Color(0xFF25E6A0), Color(0xFF08764D)))),
                                contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.SportsSoccer, null, tint = Color.White, modifier = Modifier.size(29.dp))
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("فوتبالیگا", color = ink, fontSize = 23.sp, fontWeight = FontWeight.Black)
                                Text("همه فوتبال، یک‌جا", color = muted, fontSize = 11.sp)
                            }
                            IconButton(onClick = { dark = !dark }) {
                                Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "تغییر پوسته", tint = Gold)
                            }
                            IconButton(onClick = {}) { Icon(Icons.Default.Search, "جستجو", tint = ink) }
                        }
                    }
                    item {
                        Column {
                            Text("سلام، هوادار فوتبال! 👋", color = ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            Text("اتفاقات مهم فوتبال ایران را دنبال کن", color = muted, fontSize = 11.sp)
                        }
                    }
                    item {
                        HeroPhotoCard()
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionTitle("مسابقات", "تقویم کامل", ink)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "تیم ملی")) { name ->
                                    val idx = listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "تیم ملی").indexOf(name)
                                    Surface(onClick = { league = idx }, shape = RoundedCornerShape(30.dp),
                                        color = if (league == idx) Green else surface) {
                                        Text(name, Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                                            color = if (league == idx) Color(0xFF052015) else muted,
                                            fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            MatchFeature(surface, ink, muted)
                            Text("نتیجه بالا نمونه نمایشی است و هنوز به سرویس زنده متصل نشده.", color = muted, fontSize = 9.sp)
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                            SectionTitle("جدول لیگ برتر", "جدول کامل", ink)
                            StandingsCard(surface, ink, muted)
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                            SectionTitle("آخرین اخبار", "همه خبرها", ink)
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                NewsPhotoCard("نبض نقل‌وانتقالات", "آخرین خبرهای بازار فوتبال", "https://images.unsplash.com/photo-1522778119026-d647f0596c20?w=800", surface, ink, muted, Modifier.weight(1f))
                                NewsPhotoCard("شب‌های فوتبالی", "اتفاقات مهم مستطیل سبز", "https://images.unsplash.com/photo-1517466787929-bc90951d0974?w=800", surface, ink, muted, Modifier.weight(1f))
                            }
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                            SectionTitle("تیم‌های محبوب", "مشاهده همه", ink)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                items(listOf("پرسپولیس" to Color(0xFFB51F3B), "استقلال" to Color(0xFF1976D2), "سپاهان" to Color(0xFFFFC928), "تراکتور" to Color(0xFFD72D32))) { team ->
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(76.dp)) {
                                        TeamEmblem(team.first.take(1), team.second)
                                        Spacer(Modifier.height(7.dp))
                                        Text(team.first, color = ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
                            .background(Brush.horizontalGradient(listOf(Color(0xFF0B6848), Color(0xFF123326))))
                            .padding(17.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text("هواداری، شخصی‌تر از همیشه", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                    Text("تیمت را انتخاب کن و خبرهایش را از دست نده.", color = Color(0xFFC0E4D2), fontSize = 10.sp)
                                    Spacer(Modifier.height(9.dp))
                                    Surface(onClick = {}, color = Green, shape = RoundedCornerShape(30.dp)) {
                                        Text("انتخاب تیم محبوب", color = Color(0xFF052015), modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Icon(Icons.Default.Star, null, tint = Gold, modifier = Modifier.size(46.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroPhotoCard() {
    Box(Modifier.fillMaxWidth().height(205.dp).clip(RoundedCornerShape(25.dp))) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1522778119026-d647f0596c20?w=1200&q=90",
            contentDescription = "نمای ورزشگاه فوتبال",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Color(0xF5071A12), Color(0x99071912), Color(0x22071912)))))
        Column(Modifier.align(Alignment.CenterStart).padding(19.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(color = Green, shape = RoundedCornerShape(20.dp)) {
                Text("فوتبال، فراتر از ۹۰ دقیقه", color = Color(0xFF052015), modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp), fontSize = 9.sp, fontWeight = FontWeight.Black)
            }
            Text("نبض فوتبال ایران\\nدر دستان توست", color = Color.White, fontSize = 23.sp, lineHeight = 30.sp, fontWeight = FontWeight.Black)
            Text("نتایج • اخبار • جدول لیگ‌ها", color = Color(0xFFE2F5EA), fontSize = 11.sp, fontWeight = FontWeight.Medium)
        }
        Icon(Icons.Default.SportsSoccer, null, tint = Color.White.copy(alpha = .8f), modifier = Modifier.align(Alignment.BottomEnd).padding(17.dp).size(38.dp))
    }
}

@Composable
private fun MatchFeature(surface: Color, ink: Color, muted: Color) {
    Card(shape = RoundedCornerShape(23.dp), colors = CardDefaults.cardColors(containerColor = surface)) {
        Column {
            Box(Modifier.fillMaxWidth().height(74.dp)) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1574629810360-7efbbe195018?w=1000&q=85",
                    contentDescription = "چمن زمین فوتبال",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Color(0xE5092419), Color(0xA5092419)))))
                Row(Modifier.fillMaxSize().padding(horizontal = 15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.EmojiEvents, null, tint = Gold, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.width(7.dp))
                    Text("لیگ برتر خلیج فارس", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Surface(color = Color(0xFFD93445), shape = RoundedCornerShape(20.dp)) {
                        Row(Modifier.padding(horizontal = 9.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(6.dp).background(Color.White, CircleShape))
                            Spacer(Modifier.width(5.dp))
                            Text("LIVE", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        TeamEmblem("پ", Color(0xFFB51F3B))
                        Spacer(Modifier.height(7.dp))
                        Text("پرسپولیس", color = ink, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("۲  :  ۱", color = ink, fontSize = 26.sp, fontWeight = FontWeight.Black)
                        Text("دقیقه ۷۸", color = Green, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        TeamEmblem("ا", Color(0xFF1976D2))
                        Spacer(Modifier.height(7.dp))
                        Text("استقلال", color = ink, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(13.dp))
                HorizontalDivider(color = ink.copy(alpha = .08f))
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Stadium, null, tint = muted, modifier = Modifier.size(15.dp))
                    Spacer(Modifier.width(5.dp))
                    Text("ورزشگاه آزادی", color = muted, fontSize = 10.sp, modifier = Modifier.weight(1f))
                    Text("جزئیات مسابقه", color = Green, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.ChevronLeft, null, tint = Green, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
private fun TeamEmblem(letter: String, color: Color) {
    Box(Modifier.size(49.dp).clip(CircleShape).background(Brush.linearGradient(listOf(color, color.copy(alpha = .68f))))
        .border(2.dp, Color.White.copy(alpha = .2f), CircleShape), contentAlignment = Alignment.Center) {
        Text(letter, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun StandingsCard(surface: Color, ink: Color, muted: Color) {
    Card(shape = RoundedCornerShape(21.dp), colors = CardDefaults.cardColors(containerColor = surface)) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth().padding(bottom = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("رتبه", color = muted, fontSize = 9.sp, modifier = Modifier.width(38.dp))
                Text("تیم", color = muted, fontSize = 9.sp, modifier = Modifier.weight(1f))
                listOf("بازی", "تفاضل", "امتیاز").forEach { Text(it, color = muted, fontSize = 9.sp, textAlign = TextAlign.Center, modifier = Modifier.width(43.dp)) }
            }
            val rows = listOf(listOf("۱", "تیم نمونه اول", "۱۴", "+۱۲", "۳۲"), listOf("۲", "تیم نمونه دوم", "۱۴", "+۹", "۲۹"), listOf("۳", "تیم نمونه سوم", "۱۴", "+۷", "۲۷"))
            rows.forEachIndexed { i, row ->
                Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(row[0], color = Green, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.width(38.dp))
                    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(24.dp).clip(RoundedCornerShape(8.dp)).background(CardAlt), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Shield, null, tint = Green, modifier = Modifier.size(15.dp))
                        }
                        Spacer(Modifier.width(7.dp))
                        Text(row[1], color = ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                    }
                    row.drop(2).forEachIndexed { j, value ->
                        Text(value, color = if (j == 2) Green else muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.width(43.dp))
                    }
                }
                if (i != rows.lastIndex) HorizontalDivider(color = ink.copy(alpha = .06f))
            }
            Text("جدول صرفاً نمونه نمایشی است.", color = muted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun NewsPhotoCard(title: String, subtitle: String, image: String, surface: Color, ink: Color, muted: Color, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = surface)) {
        Column {
            AsyncImage(model = image, contentDescription = title, contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(112.dp))
            Column(Modifier.padding(10.dp)) {
                Text("فوتبال ایران", color = Green, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Text(title, color = ink, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(subtitle, color = muted, fontSize = 9.sp, lineHeight = 14.sp)
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, action: String, ink: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = ink, fontSize = 17.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text(action, color = Green, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Icon(Icons.Default.ChevronLeft, null, tint = Green, modifier = Modifier.size(15.dp))
    }
}

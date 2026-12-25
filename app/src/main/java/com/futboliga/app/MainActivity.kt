package com.futboliga.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Pitch = Color(0xFF19C783)
private val Mint = Color(0xFF8AF0C5)
private val Gold = Color(0xFFFFC857)
private val Night = Color(0xFF07130F)
private val Panel = Color(0xFF10231B)
private val Panel2 = Color(0xFF183329)
private val Muted = Color(0xFF91A99D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FutboligaApp() }
    }
}

@Composable
fun FutboligaApp() {
    var darkMode by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedLeague by remember { mutableIntStateOf(0) }
    val bg = if (darkMode) Night else Color(0xFFF3F7F5)
    val panel = if (darkMode) Panel else Color.White
    val panelAlt = if (darkMode) Panel2 else Color(0xFFE7F1EC)
    val ink = if (darkMode) Color(0xFFF2FAF6) else Color(0xFF10251B)
    val muted = if (darkMode) Muted else Color(0xFF70857A)

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme(
            primary = Pitch, secondary = Gold, background = bg, surface = panel,
            onBackground = ink, onSurface = ink
        ) else lightColorScheme(
            primary = Color(0xFF087C50), secondary = Color(0xFFB27A12),
            background = bg, surface = panel, onBackground = ink, onSurface = ink
        )
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Scaffold(
                containerColor = bg,
                bottomBar = {
                    NavigationBar(
                        containerColor = panel,
                        contentColor = ink,
                        tonalElevation = 12.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        val labels = listOf("خانه", "لیگ‌ها", "نتایج", "اخبار", "بیشتر")
                        val icons = listOf(Icons.Default.Home, Icons.Default.EmojiEvents,
                            Icons.Default.SportsSoccer, Icons.Default.Article, Icons.Default.GridView)
                        labels.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = {
                                    Icon(icons[index], contentDescription = label,
                                        modifier = Modifier.size(21.dp))
                                },
                                label = { Text(label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Pitch,
                                    selectedTextColor = Pitch,
                                    indicatorColor = Pitch.copy(alpha = .13f),
                                    unselectedIconColor = muted,
                                    unselectedTextColor = muted
                                )
                            )
                        }
                    }
                }
            ) { padding ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 16.dp, bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(22.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier.size(46.dp).clip(RoundedCornerShape(15.dp))
                                    .background(Brush.linearGradient(listOf(Pitch, Color(0xFF087A51)))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.SportsSoccer, contentDescription = null,
                                    tint = Color.White, modifier = Modifier.size(27.dp))
                            }
                            Spacer(Modifier.width(11.dp))
                            Column(Modifier.weight(1f)) {
                                Text("فوتبالیگا", color = ink, fontSize = 23.sp,
                                    fontWeight = FontWeight.Black, letterSpacing = (-.5).sp)
                                Text("نبض فوتبال ایران", color = muted, fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium)
                            }
                            IconButton(onClick = { darkMode = !darkMode }) {
                                Icon(if (darkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                                    contentDescription = "تغییر پوسته", tint = Gold)
                            }
                            Box {
                                IconButton(onClick = {}) {
                                    Icon(Icons.Default.NotificationsNone, contentDescription = "اعلان‌ها",
                                        tint = ink, modifier = Modifier.size(24.dp))
                                }
                                Box(Modifier.padding(top = 8.dp, end = 9.dp).size(7.dp)
                                    .background(Color(0xFFFF5D67), CircleShape).align(Alignment.TopEnd))
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text("پنج‌شنبه، ۴ دی", color = muted, fontSize = 12.sp)
                                Text("سلام، هوادار فوتبال! 👋", color = ink,
                                    fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            }
                            Surface(shape = CircleShape, color = panelAlt) {
                                Row(Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Tune, null, tint = Pitch, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text("شخصی‌سازی", color = ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("مسابقات", "همه مسابقات", ink, muted)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "ملی")) { league ->
                                    val index = listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "ملی").indexOf(league)
                                    val active = selectedLeague == index
                                    Surface(
                                        onClick = { selectedLeague = index },
                                        shape = RoundedCornerShape(30.dp),
                                        color = if (active) Pitch else panel,
                                        border = if (active) null else androidx.compose.foundation.BorderStroke(1.dp, ink.copy(alpha = .07f))
                                    ) {
                                        Text(league, modifier = Modifier.padding(horizontal = 17.dp, vertical = 9.dp),
                                            color = if (active) Color(0xFF052015) else muted,
                                            fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("در کانون توجه", color = ink, fontSize = 17.sp, fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f))
                                Surface(color = Color(0xFF3B2026), shape = RoundedCornerShape(20.dp)) {
                                    Row(Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        Box(Modifier.size(6.dp).background(Color(0xFFFF5D67), CircleShape))
                                        Spacer(Modifier.width(5.dp))
                                        Text("LIVE", color = Color(0xFFFF7B83), fontSize = 9.sp,
                                            fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                    }
                                }
                            }
                            Card(
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = panel),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(Modifier.fillMaxWidth()) {
                                    Box(
                                        Modifier.fillMaxWidth().background(
                                            Brush.horizontalGradient(listOf(Color(0xFF124B35), Color(0xFF10251D), Color(0xFF1A3D30)))
                                        ).padding(horizontal = 17.dp, vertical = 13.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.EmojiEvents, null, tint = Gold, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(7.dp))
                                            Text("لیگ برتر خلیج فارس", color = Color(0xFFD5E9DF),
                                                fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.weight(1f))
                                            Text("هفته ۱۴", color = Mint, fontSize = 10.sp)
                                        }
                                    }
                                    Column(Modifier.fillMaxWidth().padding(17.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            TeamBadge("پ", Color(0xFFB51F3B), Color.White, 58)
                                            Spacer(Modifier.width(9.dp))
                                            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("پرسپولیس", color = ink, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                                Text("میزبان", color = muted, fontSize = 10.sp)
                                            }
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("۲  :  ۱", color = ink, fontSize = 25.sp,
                                                    fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                                Text("دقیقه ۷۸", color = Pitch, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                            }
                                            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("استقلال", color = ink, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                                Text("میهمان", color = muted, fontSize = 10.sp)
                                            }
                                            Spacer(Modifier.width(9.dp))
                                            TeamBadge("ا", Color(0xFF1976D2), Color.White, 58)
                                        }
                                        Spacer(Modifier.height(17.dp))
                                        HorizontalDivider(color = ink.copy(alpha = .08f))
                                        Spacer(Modifier.height(12.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Stadium, null, tint = muted, modifier = Modifier.size(14.dp))
                                            Spacer(Modifier.width(5.dp))
                                            Text("ورزشگاه آزادی", color = muted, fontSize = 10.sp, modifier = Modifier.weight(1f))
                                            Text("گزارش مسابقه", color = Pitch, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            Icon(Icons.Default.ChevronLeft, null, tint = Pitch, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                            Text("اطلاعات مسابقه نمونه نمایشی است؛ هنوز به داده زنده متصل نشده‌ایم.",
                                color = muted, fontSize = 10.sp)
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("جدول لیگ برتر", "مشاهده جدول", ink, muted)
                            Card(shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = panel)) {
                                Column(Modifier.padding(15.dp)) {
                                    Row(Modifier.fillMaxWidth().padding(bottom = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        Text("رتبه", color = muted, fontSize = 10.sp, modifier = Modifier.width(43.dp))
                                        Text("تیم", color = muted, fontSize = 10.sp, modifier = Modifier.weight(1f))
                                        listOf("بازی", "تفاضل", "امتیاز").forEach {
                                            Text(it, color = muted, fontSize = 9.sp,
                                                textAlign = TextAlign.Center, modifier = Modifier.width(43.dp))
                                        }
                                    }
                                    val teams = listOf(
                                        listOf("۱", "تیم نمونه اول", "۱۴", "+۱۲", "۳۲"),
                                        listOf("۲", "تیم نمونه دوم", "۱۴", "+۹", "۲۹"),
                                        listOf("۳", "تیم نمونه سوم", "۱۴", "+۷", "۲۷"),
                                        listOf("۴", "تیم نمونه چهارم", "۱۴", "+۵", "۲۴")
                                    )
                                    teams.forEachIndexed { i, row ->
                                        Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically) {
                                            Text(row[0], color = if (i == 0) Pitch else muted,
                                                fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.width(43.dp))
                                            Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                                                Box(Modifier.size(25.dp).clip(RoundedCornerShape(8.dp))
                                                    .background(panelAlt), contentAlignment = Alignment.Center) {
                                                    Text(row[1].take(1), color = Pitch, fontSize = 11.sp, fontWeight = FontWeight.Black)
                                                }
                                                Spacer(Modifier.width(7.dp))
                                                Text(row[1], color = ink, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                            }
                                            row.drop(2).forEachIndexed { j, value ->
                                                Text(value, color = if (j == 2) Pitch else muted,
                                                    fontSize = 11.sp, fontWeight = if (j == 2) FontWeight.Bold else FontWeight.Medium,
                                                    textAlign = TextAlign.Center, modifier = Modifier.width(43.dp))
                                            }
                                        }
                                        if (i != teams.lastIndex) HorizontalDivider(color = ink.copy(alpha = .06f))
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text("جدول و امتیازها صرفاً جهت نمایش طراحی هستند.",
                                        color = muted, fontSize = 9.sp)
                                }
                            }
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("اخبار داغ", "آرشیو اخبار", ink, muted)
                            Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                                NewsCard("بازار نقل‌وانتقالات", "آخرین خبرها و شایعات فوتبال ایران",
                                    "نقل‌وانتقالات", panel, panelAlt, ink, muted, Modifier.weight(1f))
                                NewsCard("تحلیل هفته", "مرور اتفاقات مهم لیگ برتر",
                                    "تحلیل و بررسی", panel, panelAlt, ink, muted, Modifier.weight(1f))
                            }
                        }
                    }

                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF123D2D))
                        ) {
                            Row(Modifier.fillMaxWidth().padding(17.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text("تیم محبوبت کدام است؟", color = Color.White,
                                        fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                    Text("اخبار و نتایج تیم موردعلاقه‌ات را دنبال کن.",
                                        color = Color(0xFFB7D8C8), fontSize = 10.sp)
                                    Spacer(Modifier.height(10.dp))
                                    Surface(color = Pitch, shape = RoundedCornerShape(20.dp), onClick = {}) {
                                        Text("انتخاب تیم محبوب", color = Color(0xFF062417),
                                            fontSize = 10.sp, fontWeight = FontWeight.Black,
                                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp))
                                    }
                                }
                                Icon(Icons.Default.Star, null, tint = Gold, modifier = Modifier.size(50.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, action: String, ink: Color, muted: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = ink, fontSize = 17.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f))
        Text(action, color = Pitch, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Icon(Icons.Default.ChevronLeft, null, tint = Pitch, modifier = Modifier.size(15.dp))
    }
}

@Composable
private fun TeamBadge(letter: String, background: Color, foreground: Color, size: Int) {
    Box(
        Modifier.size(size.dp).clip(RoundedCornerShape(18.dp))
            .background(background).border(1.dp, Color.White.copy(alpha = .12f), RoundedCornerShape(18.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(letter, color = foreground, fontSize = 27.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun NewsCard(
    title: String, summary: String, category: String,
    panel: Color, panelAlt: Color, ink: Color, muted: Color, modifier: Modifier
) {
    Card(modifier = modifier, shape = RoundedCornerShape(19.dp),
        colors = CardDefaults.cardColors(containerColor = panel)) {
        Column(Modifier.fillMaxWidth()) {
            Box(Modifier.fillMaxWidth().height(88.dp)
                .background(Brush.linearGradient(listOf(Color(0xFF1A6548), Color(0xFF102B20)))),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Default.SportsSoccer, null, tint = Color.White.copy(alpha = .85f),
                    modifier = Modifier.size(42.dp))
            }
            Column(Modifier.padding(11.dp)) {
                Text(category, color = Pitch, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Text(title, color = ink, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(summary, color = muted, fontSize = 10.sp, lineHeight = 16.sp)
            }
        }
    }
}

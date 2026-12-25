package com.futboliga.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val Night = Color(0xFF07131F)
private val NightPanel = Color(0xFF102334)
private val NightRaised = Color(0xFF172E40)
private val Lime = Color(0xFFB8F36A)
private val Aqua = Color(0xFF4AD6C2)
private val Gold = Color(0xFFFFC46B)
private val WhiteInk = Color(0xFFF5F8FC)
private val MutedInk = Color(0xFF91A6B8)

private data class Club(val name: String, val logoUrl: String, val accent: Color)

private val IranLeagueClubs = listOf(
    Club("آلومینیوم اراک", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%A2%D9%84%D9%88%D9%85%DB%8C%D9%86%DB%8C%D9%88%D9%85%20%D8%A7%D8%B1%D8%A7%DA%A9.png", Color(0xFF4F8B92)),
    Club("استقلال تهران", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%A7%D8%B3%D8%AA%D9%82%D9%84%D8%A7%D9%84%20%D8%AA%D9%87%D8%B1%D8%A7%D9%86.png", Color(0xFF2D75C7)),
    Club("استقلال خوزستان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%A7%D8%B3%D8%AA%D9%82%D9%84%D8%A7%D9%84%20%D8%AE%D9%88%D8%B2%D8%B3%D8%AA%D8%A7%D9%86.png", Color(0xFF3D83D8)),
    Club("تراکتور تبریز", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%AA%D8%B1%D8%A7%DA%A9%D8%AA%D9%88%D8%B1%20%D8%AA%D8%A8%D8%B1%DB%8C%D8%B2.png", Color(0xFFC92F3B)),
    Club("خیبر خرم‌آباد", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%AE%DB%8C%D8%A8%D8%B1%20%D8%AE%D8%B1%D9%85%E2%80%8C%D8%A2%D8%A8%D8%A7%D8%AF.png", Color(0xFF2E8C5D)),
    Club("ذوب آهن اصفهان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%B0%D9%88%D8%A8%20%D8%A2%D9%87%D9%86%20%D8%A7%D8%B5%D9%81%D9%87%D8%A7%D9%86.png", Color(0xFF1D8A64)),
    Club("سپاهان اصفهان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%B3%D9%BE%D8%A7%D9%87%D8%A7%D9%86%20%D8%A7%D8%B5%D9%81%D9%87%D8%A7%D9%86.png", Color(0xFFE4B326)),
    Club("شمس آذر قزوین", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%B4%D9%85%D8%B3%20%D8%A2%D8%B0%D8%B1%20%D9%82%D8%B2%D9%88%DB%8C%D9%86.png", Color(0xFF36A47B)),
    Club("صنعت نفت آبادان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%B5%D9%86%D8%B9%D8%AA%20%D9%86%D9%81%D8%AA%20%D8%A2%D8%A8%D8%A7%D8%AF%D8%A7%D9%86.png", Color(0xFFE2B943)),
    Club("فجر شهید سپاسی", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%81%D8%AC%D8%B1%20%D8%B4%D9%87%DB%8C%D8%AF%20%D8%B3%D9%BE%D8%A7%D8%B3%DB%8C.png", Color(0xFFCE3842)),
    Club("فولاد خوزستان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%81%D9%88%D9%84%D8%A7%D8%AF%20%D8%AE%D9%88%D8%B2%D8%B3%D8%AA%D8%A7%D9%86.png", Color(0xFFC43C46)),
    Club("مس شهر بابک", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%85%D8%B3%20%D8%B4%D9%87%D8%B1%20%D8%A8%D8%A7%D8%A8%DA%A9.png", Color(0xFFC7773A)),
    Club("ملوان بندرانزلی", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%85%D9%84%D9%88%D8%A7%D9%86%20%D8%A8%D9%86%D8%AF%D8%B1%D8%A7%D9%86%D8%B2%D9%84%DB%8C.png", Color(0xFF2B779D)),
    Club("نساجی مازندران", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%86%D8%B3%D8%A7%D8%AC%DB%8C%20%D9%85%D8%A7%D8%B2%D9%86%D8%AF%D8%B1%D8%A7%D9%86.png", Color(0xFFC63243)),
    Club("پرسپولیس تهران", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%BE%D8%B1%D8%B3%D9%BE%D9%88%D9%84%DB%8C%D8%B3%20%D8%AA%D9%87%D8%B1%D8%A7%D9%86.png", Color(0xFFC6283C)),
    Club("پیکان تهران", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%BE%DB%8C%DA%A9%D8%A7%D9%86%20%D8%AA%D9%87%D8%B1%D8%A7%D9%86.png", Color(0xFF8A929A)),
    Club("چادرملو اردکان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%DA%86%D8%A7%D8%AF%D8%B1%D9%85%D9%84%D9%88%20%D8%A7%D8%B1%D8%AF%DA%A9%D8%A7%D9%86.png", Color(0xFF317D64)),
    Club("گل گهر سیرجان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%DA%AF%D9%84%20%DA%AF%D9%87%D8%B1%20%D8%B3%DB%8C%D8%B1%D8%AC%D8%A7%D9%86.png", Color(0xFF3A6BBA)),
)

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
    var selectedFilter by remember { mutableIntStateOf(0) }
    val background = if (darkMode) Night else Color(0xFFF1F5F7)
    val panel = if (darkMode) NightPanel else Color.White
    val raised = if (darkMode) NightRaised else Color(0xFFE7EEF2)
    val ink = if (darkMode) WhiteInk else Color(0xFF162536)
    val muted = if (darkMode) MutedInk else Color(0xFF6D8292)
    val primary = if (darkMode) Lime else Color(0xFF287B55)

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme(primary = Lime, secondary = Aqua, background = background, surface = panel)
        else lightColorScheme(primary = Color(0xFF287B55), secondary = Color(0xFF1E9B8C), background = background, surface = panel)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Scaffold(
                containerColor = background,
                bottomBar = {
                    NavigationBar(containerColor = panel, tonalElevation = 12.dp) {
                        val labels = listOf("خانه", "لیگ‌ها", "نتایج", "اخبار", "بیشتر")
                        val icons = listOf(Icons.Default.Home, Icons.Default.EmojiEvents, Icons.Default.SportsSoccer, Icons.Default.Article, Icons.Default.MoreHoriz)
                        labels.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = { Icon(icons[index], contentDescription = label, modifier = Modifier.size(21.dp)) },
                                label = { Text(label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = primary, selectedTextColor = primary,
                                    indicatorColor = primary.copy(alpha = 0.13f),
                                    unselectedIconColor = muted, unselectedTextColor = muted
                                )
                            )
                        }
                    }
                }
            ) { safeArea ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(safeArea),
                    contentPadding = PaddingValues(start = 17.dp, end = 17.dp, top = 14.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(22.dp)
                ) {
                    item { TopBar(ink, muted, darkMode) { darkMode = !darkMode } }
                    item { HeroCard() }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("مسابقات", "تقویم مسابقات", ink, muted)
                            val filters = listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "تیم ملی")
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(filters.size) { index ->
                                    val selected = selectedFilter == index
                                    val chipColor by animateColorAsState(if (selected) primary else panel, label = "league-filter")
                                    Surface(
                                        onClick = { selectedFilter = index },
                                        shape = RoundedCornerShape(24.dp),
                                        color = chipColor,
                                        border = if (selected) null else androidx.compose.foundation.BorderStroke(1.dp, muted.copy(alpha = 0.16f))
                                    ) {
                                        Text(filters[index], modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                            color = if (selected) Color(0xFF102018) else muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            MatchPreviewCard(panel, raised, ink, muted, primary)
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                            SectionHeader("جدول لیگ برتر", "جدول کامل", ink, muted)
                            StandingsPreview(panel, raised, ink, muted, primary)
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("باشگاه‌های لیگ برتر", "۱۸ تیم", ink, muted)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(13.dp)) {
                                items(IranLeagueClubs) { ClubTile(it, ink, muted, panel) }
                            }
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("تصاویر و گزارش‌ها", "همه خبرها", ink, muted)
                            Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                                NewsTile("از سکو تا مستطیل سبز", "گزارش تصویری فوتبال",
                                    "https://images.unsplash.com/photo-1522778119026-d647f0596c20?w=900&q=88",
                                    panel, ink, muted, Modifier.weight(1f))
                                NewsTile("شور فوتبال", "لحظه‌های تماشایی بازی",
                                    "https://images.unsplash.com/photo-1517466787929-bc90951d0974?w=900&q=88",
                                    panel, ink, muted, Modifier.weight(1f))
                            }
                        }
                    }
                    item { StatsBanner(ink, muted) }
                    item {
                        Text("فوتبالیگا • همه فوتبال ایران، یک‌جا", color = muted, fontSize = 10.sp,
                            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 2.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun TopBar(ink: Color, muted: Color, darkMode: Boolean, onTheme: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(46.dp).shadow(12.dp, RoundedCornerShape(15.dp)).clip(RoundedCornerShape(15.dp))
                .background(Brush.linearGradient(listOf(Lime, Aqua))),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.SportsSoccer, null, tint = Color(0xFF092117), modifier = Modifier.size(29.dp))
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
            Text("فوتبالیگا", color = ink, fontSize = 22.sp, fontWeight = FontWeight.Black)
            Text("F U T B O L I G A", color = muted, fontSize = 8.sp, fontWeight = FontWeight.Bold)
        }
        IconButton(onClick = onTheme) {
            Icon(if (darkMode) Icons.Default.LightMode else Icons.Default.DarkMode, "تغییر پوسته", tint = Gold)
        }
        IconButton(onClick = {}) { Icon(Icons.Default.Search, "جستجو", tint = ink) }
    }
}

@Composable
private fun HeroCard() {
    Box(
        Modifier.fillMaxWidth().height(238.dp).shadow(20.dp, RoundedCornerShape(27.dp))
            .clip(RoundedCornerShape(27.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF123B35), Color(0xFF081827), Color(0xFF0B1826))))
    ) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=1400&q=90",
            contentDescription = "ورزشگاه فوتبال در شب",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 1.3.dp.toPx()
            val line = Color.White.copy(alpha = 0.19f)
            drawRect(line, Offset(size.width * 0.08f, size.height * 0.12f),
                Size(size.width * 0.84f, size.height * 0.76f), style = Stroke(stroke))
            drawCircle(line, size.height * 0.22f, Offset(size.width * 0.76f, size.height * 0.5f), style = Stroke(stroke))
            drawLine(line, Offset(size.width * 0.5f, size.height * 0.12f),
                Offset(size.width * 0.5f, size.height * 0.88f), strokeWidth = stroke)
            drawCircle(Lime.copy(alpha = 0.12f), size.height * 0.67f, Offset(size.width * 0.92f, size.height * 0.08f))
        }
        Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(
            listOf(Color(0xF0061722), Color(0xC9081D28), Color(0x35101C28))
        )))
        Column(
            Modifier.align(Alignment.CenterStart).padding(horizontal = 20.dp, vertical = 19.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Surface(color = Lime.copy(alpha = 0.96f), shape = RoundedCornerShape(22.dp)) {
                Text("فصل ۱۴۰۵–۱۴۰۶  •  لیگ برتر", color = Color(0xFF102018),
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp), fontSize = 9.sp, fontWeight = FontWeight.Black)
            }
            Text("فوتبال ایران،\nبا تمام جزئیات", color = Color.White, fontSize = 27.sp,
                lineHeight = 34.sp, fontWeight = FontWeight.Black)
            Text("مسابقه‌ها، باشگاه‌ها، جدول و خبرها", color = Color(0xFFD8E8EC), fontSize = 11.sp, fontWeight = FontWeight.Medium)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                Icon(Icons.Default.EmojiEvents, null, tint = Gold, modifier = Modifier.size(17.dp))
                Text("۱۸ باشگاه حاضر در لیگ", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
        Box(
            Modifier.align(Alignment.BottomEnd).padding(17.dp).size(52.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Lime.copy(alpha = 0.9f), Aqua.copy(alpha = 0.9f))))
                .border(1.dp, Color.White.copy(alpha = 0.45f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.SportsSoccer, null, tint = Color(0xFF0B241E), modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
private fun MatchPreviewCard(panel: Color, raised: Color, ink: Color, muted: Color, primary: Color) {
    val home = IranLeagueClubs.first { it.name == "پرسپولیس تهران" }
    val away = IranLeagueClubs.first { it.name == "استقلال تهران" }
    Card(Modifier.fillMaxWidth().shadow(10.dp, RoundedCornerShape(23.dp)),
        shape = RoundedCornerShape(23.dp), colors = CardDefaults.cardColors(containerColor = panel)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(32.dp).clip(RoundedCornerShape(10.dp)).background(raised), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.EmojiEvents, null, tint = Gold, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text("لیگ برتر خلیج فارس", color = ink, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("مسابقه منتخب", color = muted, fontSize = 9.sp)
                }
                Surface(color = primary.copy(alpha = 0.15f), shape = RoundedCornerShape(18.dp)) {
                    Text("پیش‌نمایش", color = primary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
            }
            Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    ClubLogo(home, 66)
                    Text(home.name, color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("— : —", color = ink, fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("VS", color = muted, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
                }
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    ClubLogo(away, 66)
                    Text(away.name, color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
            HorizontalDivider(color = muted.copy(alpha = 0.15f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CalendarMonth, null, tint = muted, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(6.dp))
                Text("زمان و نتیجه پس از اتصال سرویس مسابقات نمایش داده می‌شود", color = muted, fontSize = 9.sp, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ChevronLeft, null, tint = primary, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun ClubLogo(club: Club, size: Int) {
    Box(
        Modifier.size(size.dp).shadow(7.dp, RoundedCornerShape((size * 0.28f).dp))
            .clip(RoundedCornerShape((size * 0.28f).dp))
            .background(Brush.linearGradient(listOf(Color.White, Color(0xFFF0F4F6))))
            .border(1.dp, club.accent.copy(alpha = 0.19f), RoundedCornerShape((size * 0.28f).dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Shield, null, tint = club.accent.copy(alpha = 0.3f), modifier = Modifier.size((size * 0.45f).dp))
        AsyncImage(
            model = club.logoUrl,
            contentDescription = "نشان باشگاه " + club.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize().padding((size * 0.07f).dp)
        )
    }
}

@Composable
private fun StandingsPreview(panel: Color, raised: Color, ink: Color, muted: Color, primary: Color) {
    val preview = listOf("تراکتور تبریز", "پرسپولیس تهران", "استقلال تهران", "سپاهان اصفهان")
        .map { name -> IranLeagueClubs.first { it.name == name } }
    Card(Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(22.dp)),
        shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = panel)) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("باشگاه", color = muted, fontSize = 9.sp, modifier = Modifier.weight(1f))
                Text("بازی", color = muted, fontSize = 9.sp, textAlign = TextAlign.Center, modifier = Modifier.width(45.dp))
                Text("تفاضل", color = muted, fontSize = 9.sp, textAlign = TextAlign.Center, modifier = Modifier.width(48.dp))
                Text("امتیاز", color = muted, fontSize = 9.sp, textAlign = TextAlign.Center, modifier = Modifier.width(48.dp))
            }
            Spacer(Modifier.height(7.dp))
            preview.forEachIndexed { index, club ->
                Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(22.dp).clip(RoundedCornerShape(7.dp)).background(raised), contentAlignment = Alignment.Center) {
                        Text((index + 1).toString().toPersianDigits(), color = primary, fontSize = 10.sp, fontWeight = FontWeight.Black)
                    }
                    Spacer(Modifier.width(8.dp))
                    ClubLogo(club, 31)
                    Spacer(Modifier.width(8.dp))
                    Text(club.name, color = ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Text("—", color = muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.width(45.dp))
                    Text("—", color = muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.width(48.dp))
                    Text("—", color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.width(48.dp))
                }
                if (index != preview.lastIndex) HorizontalDivider(color = muted.copy(alpha = 0.12f))
            }
            Spacer(Modifier.height(6.dp))
            Surface(color = raised, shape = RoundedCornerShape(10.dp)) {
                Row(Modifier.padding(horizontal = 10.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, null, tint = muted, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("جدول و آمار بعد از اتصال منبع داده فعال می‌شوند.", color = muted, fontSize = 9.sp)
                }
            }
        }
    }
}

@Composable
private fun ClubTile(club: Club, ink: Color, muted: Color, panel: Color) {
    Column(Modifier.width(78.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Box(
            Modifier.size(72.dp).clip(RoundedCornerShape(21.dp)).background(panel)
                .border(1.dp, club.accent.copy(alpha = 0.18f), RoundedCornerShape(21.dp)).padding(5.dp),
            contentAlignment = Alignment.Center
        ) {
            ClubLogo(club, 58)
        }
        Text(club.name, color = ink, fontSize = 9.sp, fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center, maxLines = 2, lineHeight = 13.sp)
        Text("لیگ برتر", color = muted, fontSize = 8.sp)
    }
}

@Composable
private fun NewsTile(title: String, subtitle: String, imageUrl: String, panel: Color, ink: Color, muted: Color, modifier: Modifier) {
    Card(modifier.shadow(8.dp, RoundedCornerShape(19.dp)),
        shape = RoundedCornerShape(19.dp), colors = CardDefaults.cardColors(containerColor = panel)) {
        Column {
            Box(Modifier.fillMaxWidth().height(112.dp)) {
                AsyncImage(model = imageUrl, contentDescription = "تصویر فوتبال",
                    contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xCC06131F)))))
                Surface(Modifier.align(Alignment.BottomStart).padding(9.dp),
                    color = Color(0xCC0D2830), shape = RoundedCornerShape(20.dp)) {
                    Text("تصویر نمونه", color = Lime, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                }
            }
            Column(Modifier.padding(11.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(title, color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 2, lineHeight = 15.sp)
                Text(subtitle, color = muted, fontSize = 9.sp, maxLines = 2, lineHeight = 13.sp)
            }
        }
    }
}

@Composable
private fun StatsBanner(ink: Color, muted: Color) {
    Box(
        Modifier.fillMaxWidth().shadow(12.dp, RoundedCornerShape(22.dp)).clip(RoundedCornerShape(22.dp))
            .background(Brush.horizontalGradient(listOf(Color(0xFF0C594B), Color(0xFF102B3D), Color(0xFF17253B))))
            .padding(17.dp)
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(Aqua.copy(alpha = 0.12f), size.height * 0.9f, Offset(size.width * 0.93f, size.height * 0.1f))
            drawCircle(Lime.copy(alpha = 0.08f), size.height * 0.55f, Offset(size.width * 0.05f, size.height * 0.95f))
        }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("یک خانه برای تمام فوتبال ایران", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Black)
                    Text("۱۸ باشگاه • فصل ۱۴۰۵–۱۴۰۶", color = Color(0xFFC5D9E1), fontSize = 10.sp)
                }
                Icon(Icons.Default.Star, null, tint = Gold, modifier = Modifier.size(33.dp))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatPill("۱۸", "باشگاه")
                StatPill("۱", "لیگ")
                StatPill("۱۴۰۶", "سال فصل")
            }
        }
    }
}

@Composable
private fun StatPill(value: String, label: String) {
    Surface(color = Color.White.copy(alpha = 0.10f), shape = RoundedCornerShape(13.dp)) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(value, color = Lime, fontSize = 14.sp, fontWeight = FontWeight.Black)
            Spacer(Modifier.width(6.dp))
            Text(label, color = Color(0xFFD9E5E9), fontSize = 9.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun SectionHeader(title: String, action: String, ink: Color, muted: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(4.dp).height(22.dp).clip(CircleShape)
            .background(Brush.verticalGradient(listOf(Lime, Aqua))))
        Spacer(Modifier.width(8.dp))
        Text(title, color = ink, fontSize = 16.sp, fontWeight = FontWeight.Black, modifier = Modifier.weight(1f))
        Text(action, color = muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
        Icon(Icons.Default.ChevronLeft, null, tint = muted, modifier = Modifier.size(16.dp))
    }
}

private fun String.toPersianDigits(): String {
    val western = "0123456789"
    val persian = "۰۱۲۳۴۵۶۷۸۹"
    return map { ch ->
        val index = western.indexOf(ch)
        if (index >= 0) persian[index] else ch
    }.joinToString("")
}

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
    val background = if (darkMode) Color(0xFF080D19) else Color(0xFFF2F4F8)
    val panel = if (darkMode) Color(0xFF141D30) else Color.White
    val raised = if (darkMode) Color(0xFF202C43) else Color(0xFFE7ECF3)
    val ink = if (darkMode) Color(0xFFF5F7FC) else Color(0xFF172238)
    val muted = if (darkMode) Color(0xFF98A6BE) else Color(0xFF718096)
    val primary = if (darkMode) Color(0xFF35E66B) else Color(0xFFE65332)
    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme(primary = primary, secondary = Color(0xFF70D6FF), background = background, surface = panel)
        else lightColorScheme(primary = primary, secondary = Color(0xFF168DB7), background = background, surface = panel)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Scaffold(
                containerColor = background,
                bottomBar = {
                    NavigationBar(
                        containerColor = if (darkMode) Color(0xFF10182A) else Color.White,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        val labels = listOf("خانه", "لیگ‌ها", "نتایج", "اخبار", "بیشتر")
                        val icons = listOf(Icons.Default.Home, Icons.Default.EmojiEvents, Icons.Default.SportsSoccer, Icons.Default.Article, Icons.Default.Menu)
                        labels.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = {
                                    Box(
                                        Modifier.clip(RoundedCornerShape(13.dp))
                                            .background(if (selectedTab == index) primary.copy(alpha = 0.17f) else Color.Transparent)
                                            .padding(horizontal = 13.dp, vertical = 6.dp),
                                        contentAlignment = Alignment.Center
                                    ) { Icon(icons[index], contentDescription = label, modifier = Modifier.size(21.dp)) }
                                },
                                label = { Text(label, fontSize = 10.sp, fontWeight = if (selectedTab == index) FontWeight.Black else FontWeight.Medium) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = primary, selectedTextColor = primary,
                                    indicatorColor = Color.Transparent,
                                    unselectedIconColor = muted, unselectedTextColor = muted
                                )
                            )
                        }
                    }
                }
            ) { safeArea ->
                Box(Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(background, if (darkMode) Color(0xFF10192B) else Color(0xFFE9EFF6), background))
                ).padding(safeArea)) {
                    Canvas(Modifier.fillMaxSize()) {
                        drawCircle(Color(0xFF3159A8).copy(alpha = if (darkMode) .13f else .05f), size.width * .55f, Offset(size.width * .98f, size.height * .08f))
                        drawCircle(Color(0xFF35E66B).copy(alpha = if (darkMode) .08f else .035f), size.width * .42f, Offset(size.width * .02f, size.height * .38f))
                        for (i in 0..11) {
                            val y = size.height * (i / 11f)
                            drawLine(Color.White.copy(alpha = if (darkMode) .018f else .035f), Offset(0f, y), Offset(size.width, y), 1f)
                        }
                    }
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 17.dp, end = 17.dp, top = 13.dp, bottom = 30.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        item { TopBar(ink, muted, darkMode) { darkMode = !darkMode } }
                        item { HeroCard() }
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
                                SectionHeader("مسابقات", "تقویم مسابقات", ink, muted)
                                val filters = listOf("همه", "لیگ برتر", "جام حذفی", "آسیا", "تیم ملی")
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(filters.size) { index ->
                                        val selected = selectedFilter == index
                                        Surface(
                                            onClick = { selectedFilter = index },
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (selected) primary else panel,
                                            border = if (selected) null else androidx.compose.foundation.BorderStroke(1.dp, muted.copy(alpha = .14f))
                                        ) {
                                            Text(filters[index], modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),
                                                color = if (selected) Color.White else muted, fontSize = 11.sp,
                                                fontWeight = if (selected) FontWeight.Black else FontWeight.SemiBold)
                                        }
                                    }
                                }
                                MatchPreviewCard(panel, raised, ink, muted, primary)
                            }
                        }
                        item { Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("جدول لیگ برتر", "جدول کامل", ink, muted)
                            StandingsPreview(panel, raised, ink, muted, primary)
                        } }
                        item { Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
                            SectionHeader("باشگاه‌های لیگ برتر", "۱۸ تیم", ink, muted)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(13.dp)) {
                                items(IranLeagueClubs) { ClubTile(it, ink, muted, panel) }
                            }
                        } }
                        item { Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
                            SectionHeader("تصاویر و گزارش‌ها", "همه خبرها", ink, muted)
                            Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                                NewsTile("از سکو تا مستطیل سبز", "گزارش تصویری فوتبال",
                                    "https://images.pexels.com/photos/31543197/pexels-photo-31543197.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-31543197.jpg&fm=jpg",
                                    panel, ink, muted, Modifier.weight(1f))
                                NewsTile("شور فوتبال", "لحظه‌های تماشایی بازی",
                                    "https://images.pexels.com/photos/32190734/pexels-photo-32190734.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-32190734.jpg&fm=jpg",
                                    panel, ink, muted, Modifier.weight(1f))
                            }
                        } }
                        item { StatsBanner(ink, muted) }
                        item { Text("فوتبالیگا  •  خانه فوتبال ایران", color = muted, fontSize = 10.sp,
                            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 2.dp)) }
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
            Modifier.size(48.dp).shadow(16.dp, RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF39F078), Color(0xFF087D49))))
                .border(1.dp, Color.White.copy(alpha = .28f), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.SportsSoccer, null, tint = Color(0xFF062417), modifier = Modifier.size(29.dp))
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
            Text("فوتبالیگا", color = ink, fontSize = 23.sp, fontWeight = FontWeight.Black, letterSpacing = (-.8).sp)
            Text("F U T B O L I G A   •   نبض فوتبال ایران", color = Color(0xFF42E77B), fontSize = 8.sp, fontWeight = FontWeight.ExtraBold)
        }
        listOf(Icons.Default.Notifications to "اعلان‌ها", Icons.Default.Search to "جستجو", Icons.Default.Settings to "تنظیمات").forEach { (icon, label) ->
            Box(
                Modifier.padding(start = 5.dp).size(38.dp).shadow(7.dp, CircleShape)
                    .clip(CircleShape).background(Color(0xCC17263A))
                    .border(1.dp, Color.White.copy(alpha = .13f), CircleShape),
                contentAlignment = Alignment.Center
            ) { Icon(icon, label, tint = Color.White, modifier = Modifier.size(19.dp)) }
        }
    }
}

@Composable
private fun HeroCard() {
    Box(
        Modifier.fillMaxWidth().height(270.dp).shadow(22.dp, RoundedCornerShape(30.dp))
            .clip(RoundedCornerShape(30.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF153D32), Color(0xFF071B20), Color(0xFF142A3D))))
    ) {
        AsyncImage(
            model = "https://a0.pickpik.com/images/155/58/wide-view-of-san-siro-stadium-during-a-football-match-at-dusk.jpg",
            contentDescription = "ورزشگاه فوتبال در شب",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(
            listOf(Color(0xA5061714), Color(0x6608211B), Color(0x220C1628))
        )))
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 1.4.dp.toPx()
            val line = Color.White.copy(alpha = .17f)
            drawCircle(Color(0xFF35E66B).copy(alpha = .15f), size.height * .55f, Offset(size.width * .92f, size.height * .12f))
            drawCircle(line, size.height * .27f, Offset(size.width * .82f, size.height * .53f), style = Stroke(stroke))
            drawLine(line, Offset(size.width * .68f, 0f), Offset(size.width * .68f, size.height), strokeWidth = stroke)
            for (i in 0..5) {
                val x = size.width * (.08f + i * .12f)
                drawLine(Color.White.copy(alpha = .035f), Offset(x, 0f), Offset(x, size.height), 1f)
            }
        }
        Column(
            Modifier.align(Alignment.CenterStart).padding(start = 21.dp, end = 21.dp, top = 19.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                Box(Modifier.size(7.dp).clip(CircleShape).background(Color(0xFF35E66B)))
                Text("فصل ۱۴۰۵–۱۴۰۶  /  لیگ برتر", color = Color(0xFFB8FFD0), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Text("فوتبال، فقط\nیک بازی نیست.", color = Color.White, fontSize = 30.sp,
                lineHeight = 38.sp, fontWeight = FontWeight.Black, letterSpacing = (-.6).sp)
            Text("تمام اتفاقات فوتبال ایران را دنبال کن", color = Color(0xFFD8E2F3), fontSize = 11.sp, fontWeight = FontWeight.Medium)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = Color(0xFF35E66B), shape = RoundedCornerShape(10.dp)) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("کشف دنیای فوتبال", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.width(5.dp))
                        Icon(Icons.Default.ArrowBack, null, tint = Color.White, modifier = Modifier.size(13.dp))
                    }
                }
                Text("۱۸ باشگاه لیگ برتر", color = Color.White.copy(alpha = .85f), fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Box(
            Modifier.align(Alignment.BottomEnd).padding(18.dp).size(55.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFFFF8B61), Color(0xFFFFC16C))))
                .border(1.dp, Color.White.copy(alpha = .45f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.SportsSoccer, null, tint = Color(0xFF211523), modifier = Modifier.size(31.dp))
        }
    }
}

@Composable
private fun MatchPreviewCard(panel: Color, raised: Color, ink: Color, muted: Color, primary: Color) {
    val home = IranLeagueClubs.first { it.name == "پرسپولیس تهران" }
    val away = IranLeagueClubs.first { it.name == "استقلال تهران" }
    Box(
        Modifier.fillMaxWidth().shadow(18.dp, RoundedCornerShape(26.dp))
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF173B32), Color(0xFF0B1B25), Color(0xFF17283B))))
            .border(1.dp, Color.White.copy(alpha = .09f), RoundedCornerShape(26.dp))
    ) {
        AsyncImage(
            model = "https://images.pexels.com/photos/32190734/pexels-photo-32190734.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-32190734.jpg&fm=jpg",
            contentDescription = "بازیکنان در جریان مسابقه فوتبال",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            Modifier.fillMaxSize().background(
                Brush.linearGradient(
                    listOf(Color(0xA807181A), Color(0x96101C29), Color(0xB70C1628))
                )
            )
        )
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(Color(0xFF35E66B).copy(alpha = .11f), size.height * .8f, Offset(size.width * .98f, size.height * .12f))
            drawCircle(Color(0xFF70D6FF).copy(alpha = .08f), size.height * .65f, Offset(size.width * .02f, size.height * .92f))
        }
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(17.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("بازی ویژه", color = Color(0xFF8CFFAE), fontSize = 10.sp, fontWeight = FontWeight.Black)
                    Text("لیگ برتر خلیج فارس", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                }
                Surface(color = Color(0xFF35E66B).copy(alpha = .16f), shape = RoundedCornerShape(10.dp)) {
                    Text("دربی تهران", color = Color(0xFF8CFFAE), modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                        fontSize = 9.sp, fontWeight = FontWeight.Black)
                }
            }
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                .background(Color.White.copy(alpha = .055f)).padding(horizontal = 9.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ClubLogo(home, 68)
                    Text("پرسپولیس", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("— : —", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                    Text("VS", color = Color(0xFFFFC85A), fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                }
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ClubLogo(away, 68)
                    Text("استقلال", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, null, tint = Color(0xFF70D6FF), modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(7.dp))
                Text("زمان و نتیجه پس از اتصال سرویس مسابقات نمایش داده می‌شود",
                    color = Color(0xFFB4C0D4), fontSize = 9.sp, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ChevronLeft, null, tint = Color(0xFF35E66B), modifier = Modifier.size(19.dp))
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
                    Text("گزارش تصویری", color = Lime, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp), fontSize = 8.sp, fontWeight = FontWeight.Bold)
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
            .background(Brush.horizontalGradient(listOf(Color(0xFF08764A), Color(0xFF102B2D), Color(0xFF17253B))))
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

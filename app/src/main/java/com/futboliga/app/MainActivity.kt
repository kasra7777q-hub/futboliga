package com.futboliga.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import coil.compose.AsyncImage

private val Ink = Color(0xFF07111D)
private val Panel = Color(0xFF111F2D)
private val Accent = Color(0xFFB7F36B)
private val TextMain = Color(0xFFF7F8F5)
private val TextMuted = Color(0xFF9BAAB5)

private data class Club(val name: String, val logo: String)
private val clubs = listOf(
    Club("پرسپولیس", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%BE%D8%B1%D8%B3%D9%BE%D9%88%D9%84%DB%8C%D8%B3%20%D8%AA%D9%87%D8%B1%D8%A7%D9%86.png"),
    Club("استقلال", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%A7%D8%B3%D8%AA%D9%82%D9%84%D8%A7%D9%84%20%D8%AA%D9%87%D8%B1%D8%A7%D9%86.png"),
    Club("سپاهان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%B3%D9%BE%D8%A7%D9%87%D8%A7%D9%86%20%D8%A7%D8%B5%D9%81%D9%87%D8%A7%D9%86.png"),
    Club("تراکتور", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D8%AA%D8%B1%D8%A7%DA%A9%D8%AA%D9%88%D8%B1%20%D8%AA%D8%A8%D8%B1%DB%8C%D8%B2.png"),
    Club("فولاد", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%81%D9%88%D9%84%D8%A7%D8%AF%20%D8%AE%D9%88%D8%B2%D8%B3%D8%AA%D8%A7%D9%86.png"),
    Club("ملوان", "https://cdn.jsdelivr.net/gh/LordArma/Iran-Football-Leagues@master/Persian%20Gulf%20Pro%20League/%D9%85%D9%84%D9%88%D8%A7%D9%86%20%D8%A8%D9%86%D8%AF%D8%B1%D8%A7%D9%86%D8%B2%D9%84%DB%8C.png")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FutboligaHome() }
    }
}

@Composable
private fun FutboligaHome() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedLeague by remember { mutableIntStateOf(0) }
    val leagues = listOf("لیگ برتر ایران", "جام حذفی", "لیگ قهرمانان آسیا", "تیم ملی")
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = Ink, surface = Panel)) {
            Scaffold(
                containerColor = Ink,
                bottomBar = {
                    Row(
                        Modifier.fillMaxWidth().background(Color(0xFF0B1722))
                            .navigationBarsPadding().padding(horizontal = 8.dp, vertical = 9.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val nav = listOf(
                            Icons.Default.Home to "خانه",
                            Icons.Default.EmojiEvents to "لیگ‌ها",
                            Icons.Default.SportsSoccer to "نتایج",
                            Icons.Default.Article to "اخبار",
                            Icons.Default.Menu to "بیشتر"
                        )
                        nav.forEachIndexed { index, pair ->
                            Column(
                                Modifier.clip(RoundedCornerShape(15.dp))
                                    .background(if (selectedTab == index) Accent.copy(alpha = .13f) else Color.Transparent)
                                    .clickable { selectedTab = index }
                                    .padding(horizontal = 13.dp, vertical = 7.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(pair.first, null, tint = if (selectedTab == index) Accent else TextMuted, modifier = Modifier.size(21.dp))
                                Text(pair.second, color = if (selectedTab == index) Accent else TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            ) { inset ->
                LazyColumn(
                    Modifier.fillMaxSize().padding(bottom = inset.calculateBottomPadding()),
                    contentPadding = PaddingValues(bottom = 26.dp),
                    verticalArrangement = Arrangement.spacedBy(23.dp)
                ) {
                    item { CinematicHero() }
                    item {
                        Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text("رقابت‌ها", color = TextMain, fontSize = 21.sp, fontWeight = FontWeight.Black)
                                    Text("دنیای فوتبال ایران در یک نگاه", color = TextMuted, fontSize = 10.sp)
                                }
                                Icon(Icons.Default.Tune, null, tint = Accent, modifier = Modifier.size(21.dp))
                            }
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(leagues.size) { i ->
                                    Surface(
                                        onClick = { selectedLeague = i },
                                        shape = RoundedCornerShape(50),
                                        color = if (selectedLeague == i) Accent else Color(0xFF172635),
                                        border = if (selectedLeague == i) null else BorderStroke(1.dp, Color.White.copy(alpha = .08f))
                                    ) {
                                        Text(leagues[i], modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                            color = if (selectedLeague == i) Ink else TextMuted, fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold)
                                    }
                                }
                            }
                        }
                    }
                    item { FeaturedFixture() }
                    item {
                        Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                            SectionTitle("باشگاه‌های برتر", "مشاهده همه")
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                items(clubs) { club ->
                                    Column(
                                        Modifier.width(88.dp).clip(RoundedCornerShape(18.dp))
                                            .background(Color(0xFF142332)).padding(vertical = 13.dp, horizontal = 8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        AsyncImage(club.logo, club.name, Modifier.size(48.dp), contentScale = ContentScale.Fit)
                                        Text(club.name, color = TextMain, fontSize = 10.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                                    }
                                }
                            }
                        }
                    }
                    item { EditorialNews() }
                    item {
                        Row(Modifier.padding(horizontal = 18.dp).fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                            .background(Brush.horizontalGradient(listOf(Color(0xFF253F32), Color(0xFF152A27))))
                            .padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                Text("فوتبال را عمیق‌تر دنبال کن", color = TextMain, fontWeight = FontWeight.Black, fontSize = 15.sp)
                                Text("آمار، جدول و مسیر تیم محبوبت", color = Color(0xFFB5C9B9), fontSize = 10.sp)
                            }
                            Icon(Icons.Default.QueryStats, null, tint = Accent, modifier = Modifier.size(35.dp))
                        }
                    }
                    item {
                        Text("فوتبالیگا  •  خانه فوتبال ایران", color = Color(0xFF627381), fontSize = 10.sp,
                            modifier = Modifier.fillMaxWidth().padding(top = 2.dp), textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}

@Composable
private fun CinematicHero() {
    Box(Modifier.fillMaxWidth().height(430.dp)) {
        AsyncImage(
            model = "https://a0.pickpik.com/images/155/58/wide-view-of-san-siro-stadium-during-a-football-match-at-dusk.jpg",
            contentDescription = "نمای واقعی ورزشگاه فوتبال در شب",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(
                0f to Color(0x18030A10),
                .38f to Color(0x18030A10),
                .68f to Color(0xCC07111D),
                1f to Ink
            )
        ))
        Row(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().statusBarsPadding()
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text("FUTBOLIGA", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                Text("فوتبالیگا", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
            }
            listOf(Icons.Default.Search, Icons.Default.NotificationsNone).forEach { icon ->
                Box(Modifier.padding(start = 8.dp).size(42.dp).clip(CircleShape)
                    .background(Color(0x77091620)).border(1.dp, Color.White.copy(alpha = .25f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }
        }
        Column(
            Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(horizontal = 22.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                Box(Modifier.size(7.dp).clip(CircleShape).background(Accent))
                Text("نبض فوتبال ایران", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            }
            Text("هر مسابقه،\nیک داستان تازه", color = Color.White, fontSize = 35.sp,
                lineHeight = 43.sp, fontWeight = FontWeight.Black)
            Text("نتایج، رقابت‌ها و خبرهای فوتبال را یک‌جا دنبال کن.", color = Color(0xFFDCE4E9), fontSize = 12.sp)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = Accent, shape = RoundedCornerShape(12.dp)) {
                    Row(Modifier.padding(horizontal = 15.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("ورود به دنیای فوتبال", color = Ink, fontSize = 11.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowBack, null, tint = Ink, modifier = Modifier.size(15.dp))
                    }
                }
                Text("فصل ۱۴۰۵–۱۴۰۶", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, action: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = TextMain, fontSize = 18.sp, fontWeight = FontWeight.Black, modifier = Modifier.weight(1f))
        Text(action, color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun FeaturedFixture() {
    Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("بازی شاخص", "برنامه مسابقات")
        Box(Modifier.fillMaxWidth().height(245.dp).clip(RoundedCornerShape(25.dp))) {
            AsyncImage(
                model = "https://images.pexels.com/photos/31543197/pexels-photo-31543197.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-31543197.jpg&fm=jpg",
                contentDescription = "لحظه‌ای از مسابقه فوتبال",
                modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop
            )
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0x22000000), Color(0xEE07111D)))))
            Column(Modifier.fillMaxSize().padding(17.dp), verticalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xCC101D29), shape = RoundedCornerShape(8.dp)) {
                        Text("لیگ برتر ایران", color = Color.White, fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp), fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.weight(1f))
                    Text("اطلاعات مسابقه", color = Color.White, fontSize = 9.sp)
                }
                Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceEvenly) {
                        TeamMark(clubs[0])
                        Text("VS", color = Accent, fontSize = 20.sp, fontWeight = FontWeight.Black)
                        TeamMark(clubs[1])
                    }
                    Text("پرسپولیس  •  استقلال", color = Color.White, fontSize = 16.sp,
                        fontWeight = FontWeight.Black, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                    Text("زمان و نتیجه پس از اتصال منبع معتبر مسابقات نمایش داده می‌شود",
                        color = Color(0xFFD4DDE4), fontSize = 9.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
private fun TeamMark(club: Club) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(Modifier.size(68.dp).shadow(12.dp, CircleShape).clip(CircleShape)
            .background(Color(0xDDF4F6F4)).padding(8.dp), contentAlignment = Alignment.Center) {
            AsyncImage(club.logo, club.name, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
        }
        Text(club.name, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditorialNews() {
    Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        SectionTitle("از دنیای فوتبال", "همه خبرها")
        Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
            EditorialCard(
                "هیجان روی چمن",
                "گزارش تصویری مسابقات",
                "https://images.pexels.com/photos/32190734/pexels-photo-32190734.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-32190734.jpg&fm=jpg",
                Modifier.weight(1f)
            )
            EditorialCard(
                "شور سکوها",
                "لحظه‌های فراموش‌نشدنی",
                "https://images.pexels.com/photos/31543197/pexels-photo-31543197.jpeg?cs=srgb&dl=pexels-franco-monsalvo-252430633-31543197.jpg&fm=jpg",
                Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun EditorialCard(title: String, subtitle: String, photo: String, modifier: Modifier) {
    Column(modifier.clip(RoundedCornerShape(18.dp)).background(Panel)) {
        AsyncImage(photo, title, Modifier.fillMaxWidth().height(112.dp), contentScale = ContentScale.Crop)
        Column(Modifier.padding(11.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = TextMain, fontSize = 12.sp, fontWeight = FontWeight.Black)
            Text(subtitle, color = TextMuted, fontSize = 9.sp)
        }
    }
}

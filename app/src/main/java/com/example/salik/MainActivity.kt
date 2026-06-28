package com.example.salik

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.salik.ui.theme.SalikTheme
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.concurrent.TimeUnit



data class Verse(
    val arabic: String,
    val translation: String,
    val reference: String,
)

val NavyDark = Color(0xFF001B5B)
val NavyCard  = Color(0xFF00246B)
val Gold      = Color(0xFFD4A437)
val OffWhite  = Color(0xFFFFFFFF)
val WhiteSoft = Color(0xFFEAEAEA)

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val manager = android.appwidget.AppWidgetManager.getInstance(this)
        
        val workRequest =
            PeriodicWorkRequestBuilder<DailyVerseWorker>(
                30,
                TimeUnit.MINUTES
            ).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_verse",
            ExistingPeriodicWorkPolicy.UPDATE,
            workRequest
        )
        enableEdgeToEdge()


        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)

        setContent {
            SalikTheme {

                fun saveFavorites(list: List<Verse>) {
                    val cleanList = list.distinctBy { it.translation + it.reference }
                    prefs.edit().putString(
                        "favorites",
                        cleanList.joinToString("||") { "${it.translation}##${it.reference}" }
                    ).apply()
                }

                val verses = listOf(
                    Verse(
                        arabic = "وَمَن يَتَوَكَّلْ عَلَى اللَّهِ فَهُوَ حَسْبُهُ",
                        translation = "And whoever relies upon Allah – then He is sufficient for him.",
                        reference = "Surah At-Talaq (65:3)"
                    ),
                    Verse(
                        arabic = "إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
                        translation = "Indeed, Allah is with the patient.",
                        reference = "Surah Al-Baqarah (2:153)"
                    ),
                    Verse(
                        arabic = "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا",
                        translation = "For indeed, with hardship will be ease.",
                        reference = "Surah Ash-Sharh (94:5)"
                    ),
                    Verse(
                        arabic = "وَلَا تَيْأَسُوا مِن رَّوْحِ اللَّهِ",
                        translation = "And do not despair of relief from Allah.",
                        reference = "Surah Yusuf (12:87)"
                    ),
                    Verse(
                        arabic = "حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ",
                        translation = "Sufficient for us is Allah, and He is the best Disposer of affairs.",
                        reference = "Surah Ali 'Imran (3:173)"
                    ),
                    Verse(
                        arabic = "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
                        translation = "Allah does not charge a soul except [with that within] its capacity.",
                        reference = "Surah Al-Baqarah (2:286)"
                    ),
                    Verse(
                        arabic = "وَوَجَدَكَ ضَالًّا فَهَدَىٰ",
                        translation = "And He found you lost and guided [you].",
                        reference = "Surah Ad-Duha (93:7)"
                    ),
                    Verse(
                        arabic = "فَإِذَا عَزَمْتَ فَتَوَكَّلْ عَلَى اللَّهِ",
                        translation = "And when you have decided, then rely upon Allah.",
                        reference = "Surah Al-Imran (3:159)"
                    ),
                    Verse(
                        arabic = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
                        translation = "Unquestionably, by the remembrance of Allah hearts are assured.",
                        reference = "Surah Ar-Ra'd (13:28)"
                    ),
                    Verse(
                        arabic = "لَّا إِلَٰهَ إِلَّا أَنتَ سُبْحَانَكَ إِنِّي كُنتُ مِنَ الظَّالِمِينَ",
                        translation = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
                        reference = "Surah Al-Anbiya (21:87)"
                    ),
                    Verse(
                        arabic = "رَبِّ اشْرَحْ لِي صَدْرِي وَيَسِّرْ لِي أَمْرِي",
                        translation = "My Lord, expand for me my breast [with assurance] and ease for me my task.",
                        reference = "Surah Taha (20:25-26)"
                    ),
                    Verse(
                        arabic = "وَإِذَا سَأَلَكَ عِبَادِي عَنِّي فَإِنِّي قَرِيبٌ",
                        translation = "And when My servants ask you concerning Me - indeed I am near.",
                        reference = "Surah Al-Baqarah (2:186)"
                    ),
                    Verse(
                        arabic = "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ",
                        translation = "Guide us to the straight path.",
                        reference = "Surah Al-Fatihah (1:6)"
                    ),
                    Verse(
                        arabic = "إِنَّ رَبِّي قَرِيبٌ مُّجِيبٌ",
                        translation = "Indeed, my Lord is near and responsive.",
                        reference = "Surah Hud (11:61)"
                    ),
                    Verse(
                        arabic = "قُلْ يَا عِبَادِيَ الَّذِينَ أَسْرَفُوا عَلَىٰ أَنفُسِهِمْ لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ",
                        translation = "Say, \"O My servants who have transgressed against themselves, do not despair of the mercy of Allah.\"",
                        reference = "Surah Az-Zumar (39:53)"
                    ),
                    Verse(
                        arabic = "فَاذْكُرُونِي أَذْكُرْكُمْ",
                        translation = "So remember Me; I will remember you.",
                        reference = "Surah Al-Baqarah (2:152)"
                    ),
                    Verse(
                        arabic = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ",
                        translation = "If you are grateful, I will surely increase you [in favor].",
                        reference = "Surah Ibrahim (14:7)"
                    )
                )

                val intervals = (System.currentTimeMillis() / (1000 * 60 * 30)).toInt()
                val currentIndex = intervals % verses.size
                var currentVerse by remember { mutableStateOf(verses[currentIndex]) }

                var showFavorites by remember { mutableStateOf(false) }

                val snackbarHostState = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                // Load favorites safely — guard against blank/malformed data
                val savedString = prefs.getString("favorites", "") ?: ""

                var favorites by remember {
                    mutableStateOf(
                        if (savedString.isBlank()) emptyList()
                        else savedString.split("||").mapNotNull { entry ->
                            val parts = entry.split("##")
                            if (parts.size == 2 && parts[0].isNotBlank())
                                Verse(arabic = "", translation = parts[0], reference = parts[1])
                            else null
                        }.distinctBy { it.translation + it.reference }
                    )
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    containerColor = NavyDark,
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    "SALIK",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 22.sp,
                                    color = Gold,
                                    letterSpacing = 3.sp
                                )
                            },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = NavyDark
                            )
                        )
                    },
                    floatingActionButton = {
                        if (!showFavorites) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .border(1.5.dp, Gold, RoundedCornerShape(16.dp))
                                    .background(NavyDark, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                IconButton(
                                    onClick = {
                                        var newVerse = verses.random()
                                        while (newVerse == currentVerse) newVerse = verses.random()
                                        currentVerse = newVerse
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Refresh,
                                        contentDescription = "New Verse",
                                        tint = Gold,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->

                    if (!showFavorites) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(NavyDark)
                                .padding(innerPadding)
                                .padding(horizontal = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Spacer(modifier = Modifier.height(24.dp))

                            Text(
                                "Daily Verse",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = OffWhite,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                "Saved verses: ${favorites.size}",
                                fontSize = 14.sp,
                                color = WhiteSoft,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            OutlinedButton(
                                onClick = { showFavorites = true },
                                shape = RoundedCornerShape(50),
                                border = androidx.compose.foundation.BorderStroke(1.5.dp, Gold),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Gold,
                                    containerColor = Color.Transparent
                                ),
                                modifier = Modifier.height(44.dp)
                            ) {
                                Text(
                                    "View Favorites",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Gold
                                )
                            }

                            Spacer(modifier = Modifier.height(28.dp))

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.5.dp, Gold, RoundedCornerShape(20.dp)),
                                shape = RoundedCornerShape(20.dp),
                                elevation = CardDefaults.cardElevation(10.dp),
                                colors = CardDefaults.cardColors(containerColor = NavyCard)
                            ) {
                                Crossfade(
                                    targetState = currentVerse,
                                    animationSpec = tween(600),
                                    label = "verse_crossfade"
                                ) { verse ->

                                    val isSaved = favorites.any {
                                        it.translation == verse.translation &&
                                                it.reference == verse.reference
                                    }

                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(24.dp),
                                        horizontalAlignment = Alignment.Start
                                    ) {
                                        Text(
                                            "VERSE OF THE DAY",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Gold,
                                            letterSpacing = 1.5.sp
                                        )

                                        Spacer(modifier = Modifier.height(16.dp))

                                        Text(
                                            verse.arabic,
                                            fontSize = 32.sp,
                                            color = OffWhite,
                                            lineHeight = 50.sp,
                                            textAlign = TextAlign.End,
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Text(
                                            "TRANSLATION",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Gold,
                                            letterSpacing = 1.5.sp
                                        )

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text(
                                            verse.translation,
                                            color = OffWhite,
                                            fontSize = 18.sp,
                                            lineHeight = 28.sp,
                                            fontWeight = FontWeight.Normal
                                        )

                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            verse.reference,
                                            color = Gold,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            OutlinedButton(
                                                onClick = {
                                                    if (!isSaved) {
                                                        val updated = favorites + verse
                                                        favorites = updated
                                                        saveFavorites(updated)
                                                    }
                                                },
                                                shape = RoundedCornerShape(50),
                                                border = androidx.compose.foundation.BorderStroke(
                                                    1.5.dp, Gold
                                                ),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    contentColor = Gold,
                                                    containerColor = Color.Transparent
                                                ),
                                                modifier = Modifier.height(44.dp)
                                            ) {
                                                Icon(
                                                    Icons.Default.Favorite,
                                                    contentDescription = null,
                                                    tint = Gold,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    if (isSaved) "Saved  ✓" else "Save",
                                                    fontSize = 15.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = Gold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                    } else {

                        FavoritesScreen(
                            favorites = favorites,
                            onRemove = { verse ->
                                val updated = favorites.filter {
                                    !(it.translation == verse.translation &&
                                            it.reference == verse.reference)
                                }
                                favorites = updated
                                saveFavorites(updated)

                                scope.launch {
                                    snackbarHostState.currentSnackbarData?.dismiss()
                                    launch {
                                        val result = snackbarHostState.showSnackbar(
                                            message = "Removed",
                                            actionLabel = "Undo",
                                            duration = SnackbarDuration.Short
                                        )
                                        if (result == SnackbarResult.ActionPerformed) {
                                            val undo = favorites + verse
                                            favorites = undo
                                            saveFavorites(undo)
                                        }
                                    }
                                    kotlinx.coroutines.delay(1200)
                                    snackbarHostState.currentSnackbarData?.dismiss()
                                }
                            },
                            onBack = { showFavorites = false },
                            innerPadding = innerPadding
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(
    favorites: List<Verse>,
    onRemove: (Verse) -> Unit,
    onBack: () -> Unit,
    innerPadding: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDark)
            .padding(innerPadding)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Saved Verses",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = OffWhite
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text("No favorites yet", color = Gold, fontSize = 16.sp)
            }
        } else {
            // Use itemsIndexed with composite key to avoid duplicate key crashes
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(
                    items = favorites,
                    key = { index, verse -> "$index-${verse.translation}-${verse.reference}" }
                ) { _, verse ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Gold, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = NavyCard)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "\"${verse.translation}\"",
                                color = OffWhite,
                                fontSize = 16.sp,
                                lineHeight = 24.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "— ${verse.reference}",
                                color = Gold,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedButton(
                                onClick = { onRemove(verse) },
                                shape = RoundedCornerShape(50),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Gold),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Gold,
                                    containerColor = Color.Transparent
                                )
                            ) {
                                Text("Remove", color = Gold, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(50),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Gold),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Gold,
                containerColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("Back", color = Gold, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
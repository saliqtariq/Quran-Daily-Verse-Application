package com.example.salik

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.os.Build
import android.widget.RemoteViews
import androidx.annotation.RequiresApi
import java.time.LocalDate

class VerseWidget : AppWidgetProvider() {

    @RequiresApi(Build.VERSION_CODES.O)
    companion object {

        fun updateWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {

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

            // Calculate index based on 30-minute intervals from the current time
            val intervals = (System.currentTimeMillis() / (1000 * 60 * 30)).toInt()
            val verseIndex = intervals % verses.size
            val verse = verses[verseIndex]

            val views = RemoteViews(
                context.packageName,
                R.layout.widget_layout
            )

            views.setTextViewText(R.id.widgetVerse, verse.arabic)
            views.setTextViewText(R.id.widgetTranslation, verse.translation)
            views.setTextViewText(R.id.widgetReference, verse.reference)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {

        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }
    }
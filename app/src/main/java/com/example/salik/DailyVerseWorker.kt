package com.example.salik

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.widget.RemoteViews
import androidx.annotation.RequiresApi
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.time.LocalDate

class DailyVerseWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun doWork(): Result {

        val manager = AppWidgetManager.getInstance(applicationContext)

        val ids = manager.getAppWidgetIds(
            ComponentName(applicationContext, VerseWidget::class.java)
        )

        for (id in ids) {

            VerseWidget.updateWidget(
                applicationContext,
                manager,
                id
            )
        }

        return Result.success()
    }
}
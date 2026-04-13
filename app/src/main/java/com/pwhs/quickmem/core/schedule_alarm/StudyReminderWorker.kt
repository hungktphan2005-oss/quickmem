package com.pwhs.quickmem.core.schedule_alarm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.pwhs.quickmem.MainActivity
import com.pwhs.quickmem.R
import com.pwhs.quickmem.data.local.dao.FlashcardDao
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import java.util.Calendar
import java.util.concurrent.TimeUnit

class StudyReminderWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface DatabaseEntryPoint {
        fun flashcardDao(): FlashcardDao
    }

    override suspend fun doWork(): Result {
        try {
            val hiltEntryPoint = EntryPointAccessors.fromApplication(
                context.applicationContext,
                DatabaseEntryPoint::class.java
            )
            val flashcardDao = hiltEntryPoint.flashcardDao()
            val currentTime = System.currentTimeMillis()

            // Tìm các thẻ đến hạn ôn tập
            val dueCards = flashcardDao.getDueFlashcards(currentTime)

            // Lúc test, chúng ta sẽ luôn bắn thông báo kể cả khi không có thẻ nào để dễ nhìn thấy kết quả
            showNotification(dueCards.size)

            return Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            return Result.retry()
        }
    }

    private fun showNotification(dueCardCount: Int) {
        val channelId = "study_reminder_channel"
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Nhắc nhở ôn tập",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher_round)
            .setContentTitle("Đến giờ ôn tập rồi!")
            .setContentText("Bạn có $dueCardCount thẻ từ vựng cần ôn tập. Vào học ngay để không quên nhé!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1001, notification)
    }

    companion object {
        fun scheduleDailyReminder(context: Context) {
            // RÚT NGẮN THỜI GIAN TEST: Gửi thông báo lại sau mỗi 15 PHÚT (Mức tối thiểu của WorkManager),
            // nhưng có delay ban đầu 5 giây để bạn thấy ngay lúc mở app
            val workRequest = PeriodicWorkRequestBuilder<StudyReminderWorker>(15, TimeUnit.MINUTES)
                .setInitialDelay(5, TimeUnit.SECONDS) // Đợi 5 giây sau khi mở app sẽ thông báo
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "DailyStudyReminder",
                ExistingPeriodicWorkPolicy.REPLACE, // Thay thế lịch cũ
                workRequest
            )
        }
    }
}
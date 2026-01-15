package com.between.archiveapp.archive

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.between.archiveapp.data.AppDatabase
import com.between.archiveapp.data.ArchiveRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class BetweenNotificationListener : NotificationListenerService() {
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val notification = sbn?.notification ?: return
        val packageName = sbn.packageName ?: return

        if (packageName != BETWEEN_PACKAGE_NAME) {
            return
        }

        val extras = notification.extras
        val title = extras.getString(Notification.EXTRA_TITLE).orEmpty()
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString().orEmpty()
        val bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString().orEmpty()
        val messageText = if (bigText.isNotBlank()) bigText else text

        if (messageText.isBlank()) {
            return
        }

        val repository = ArchiveRepository(AppDatabase.getInstance(this).archivedMessageDao())
        serviceScope.launch {
            repository.addMessage(
                sender = if (title.isNotBlank()) title else "Between",
                content = messageText,
                receivedAt = sbn.postTime,
            )
        }
    }

    override fun onDestroy() {
        serviceScope.coroutineContext.cancel()
        super.onDestroy()
    }

    companion object {
        const val BETWEEN_PACKAGE_NAME = "kr.co.vcnc.android.couple"
    }
}

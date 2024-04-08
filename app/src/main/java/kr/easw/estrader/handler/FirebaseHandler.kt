package kr.easw.estrader.handler

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kr.easw.estrader.R

class FirebaseHandler : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        println("Message received")
        val notification = NotificationCompat.Builder(this, "estrader")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(message.data["title"])
            .setContentText(message.data["body"]).build()
        val manager = (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
            manager.createNotificationChannel(NotificationChannel(
                "estrader", "Estrader", NotificationManager.IMPORTANCE_HIGH
            ))
        }
        manager.notify(0, notification)
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("New Token provided")
    }
}
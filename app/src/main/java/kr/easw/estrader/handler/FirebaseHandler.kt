package kr.easw.estrader.handler

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.runBlocking
import kr.easw.estrader.R
import kr.easw.estrader.data.DealerData

class FirebaseHandler : FirebaseMessagingService() {
    val dealerData = DealerData()

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        println("Message received")
        if ("_notification" in message.data) {
            val notification = NotificationCompat.Builder(this, "estrader")
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(message.data["_notification_title"])
                .setContentText(message.data["_notification_body"]).build()
            val manager = (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
                manager.createNotificationChannel(
                    NotificationChannel(
                        "estrader", "Estrader", NotificationManager.IMPORTANCE_HIGH
                    )
                )
            }
            manager.notify(0, notification)
        }
        if ("type" in message.data) {
            when (message.data["type"]) {
                "recruitment" -> {
                    runBlocking {
                        dealerData.update(
                            this@FirebaseHandler, DealerData.EstateData(
                                message.data["recruitment_id"]!!.toLong(),
                                message.data["item_id"]!!.toLong(),
                                message.data["case_id"]!!,
                                message.data["image_url"]!!,
                                message.data["offering_price"]!!.toLong()
                            )
                        )
                    }
                }
                "join" -> {
                    runBlocking {

                    }
                }
            }
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("New Token provided")
    }
}
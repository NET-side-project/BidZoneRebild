package kr.easw.estrader.handler

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.runBlocking
import kr.easw.estrader.R
import kr.easw.estrader.data.ContractStorage
import kr.easw.estrader.data.DealerData
import kr.easw.estrader.data.RecruitmentStorage

class FirebaseHandler : FirebaseMessagingService() {
    private val dealerData = DealerData()

    private val recruitmentStorage = RecruitmentStorage()

    private val contractStorage = ContractStorage()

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
                            this@FirebaseHandler, DealerData.RecruitmentData(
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
                        recruitmentStorage.update(
                            this@FirebaseHandler, RecruitmentStorage.RecruitmentData(
                                message.data["recruitment_id"]!!.toLong(),
                                message.data["case_id"]!!,
                                message.data["applicant_name"]!!,
                                message.data["offering_price"]!!.toLong()
                            )
                        )
                    }
                    println("Incoming join request")
                }

                "contract" -> {
                    runBlocking {
                        contractStorage.update(
                            this@FirebaseHandler, ContractStorage.ContractData(
                                message.data["contract_id"]!!.toLong(),
                            )
                        )
                    }
                    println("Incoming contract request")
                }
            }
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("New Token provided")
    }
}
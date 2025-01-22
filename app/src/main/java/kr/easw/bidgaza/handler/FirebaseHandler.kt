package kr.easw.bidgaza.handler

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.net.toUri
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import io.sentry.Sentry
import kotlinx.coroutines.runBlocking
import kr.easw.bidgaza.R
import kr.easw.bidgaza.data.ContractStorage
import kr.easw.bidgaza.data.DealerData
import kr.easw.bidgaza.data.RecruitmentStorage


class FirebaseHandler : FirebaseMessagingService(), LifecycleEventObserver {
    private val dealerData = DealerData()

    private val recruitmentStorage = RecruitmentStorage()

    private val contractStorage = ContractStorage()


    private var isAppInForeground = false

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        when (event) {
            Lifecycle.Event.ON_START -> {
                isAppInForeground = true
            }

            Lifecycle.Event.ON_STOP -> {
                isAppInForeground = false
            }

            Lifecycle.Event.ON_CREATE -> {
                isAppInForeground = false
            }

            Lifecycle.Event.ON_RESUME -> {
                isAppInForeground = true
            }

            Lifecycle.Event.ON_PAUSE -> {
                isAppInForeground = false
            }

            Lifecycle.Event.ON_DESTROY -> {
                isAppInForeground = false
            }

            else -> {}
        }
    }


    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        runCatching {
            handleMessage(message)
        }.onFailure {
            Sentry.captureException(it)
            it.printStackTrace()
        }
    }

    private fun handleMessage(message: RemoteMessage) {
        println("Message received : ${message.data["type"]}")
        val intent: PendingIntent? = if ("type" in message.data) {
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
                    null
                }

                "recruitment_await" -> {
                    if (isAppInForeground) {
                        println("App is in foreground, skipping notification")
                        return
                    }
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
                    with (TaskStackBuilder.create(this)) {
                        addNextIntentWithParentStack(Intent().apply {
                            action = Intent.ACTION_VIEW
                            data =
                                "estrader://realtor_main".toUri()
                        })
                        getPendingIntent(0, getPendingIntentFlags())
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
                    with (TaskStackBuilder.create(this)) {
                        addNextIntentWithParentStack(Intent().apply {
                            action = Intent.ACTION_VIEW
                            data =
                                "estrader://user_select/${message.data["recruitment_id"]}".toUri()
                        })
                        getPendingIntent(0, getPendingIntentFlags())
                    }
                }

                "contract" -> {
                    runBlocking {
                        contractStorage.update(
                            this@FirebaseHandler, ContractStorage.ContractData(
                                message.data["contract_id"]!!.toLong(),
                                message.data["contract_succeed"]!!.toBoolean()
                            )
                        )
                    }
                    // Recently, the PDF viewing feature has been temporarily removed as it was not implemented.
//                    if (message.data["contract_succeed"].toBoolean()) {
//                        PendingIntent.getActivity(this, 0, Intent().apply {
//                            action = Intent.ACTION_VIEW
//                            data =
//                                "estrader://dealer_pdf".toUri()
//                        }, getPendingIntentFlags())
//                    } else {
                        null
//                    }
                }

                else -> null
            }
        } else null

        if ("_notification" in message.data) {
            println("Notification received")
            val notification = NotificationCompat.Builder(this, "estrader")
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(message.data["_notification_title"])
                .setContentText(message.data["_notification_body"]).apply {
                    if (intent != null) setContentIntent(intent)
                }.build()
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
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("New Token provided")
    }

    private fun getPendingIntentFlags(): Int {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE // or FLAG_IMMUTABLE if suitable
        else
            PendingIntent.FLAG_UPDATE_CURRENT
    }
}
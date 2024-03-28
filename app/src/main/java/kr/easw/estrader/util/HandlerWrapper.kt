package kr.easw.estrader.util

import android.app.Activity
import android.os.Handler
import android.os.Looper

interface HandlerWrapper {
    companion object {
        fun create(looper: Looper = Looper.getMainLooper()): HandlerWrapper {
            return HandlerWrapperImpl(Handler(looper))
        }

        fun empty(): HandlerWrapper {
            return EmptyHandlerWrapperImpl()
        }
    }

    fun cleanup()

    fun post(unit: () -> Unit)

    fun postDelayed(delay: Long, unit: () -> Unit)

    fun postAtUI(activity: Activity, action: () -> Unit)

    fun postDelayedAtUI(activity: Activity, delay: Long, action: () -> Unit)
}


class HandlerWrapperImpl(private val handler: Handler) : HandlerWrapper {

    override fun cleanup() {
        handler.removeCallbacksAndMessages(null)
    }

    override fun post(unit: () -> Unit) {
        handler.post(unit)
    }

    override fun postDelayed(delay: Long, unit: () -> Unit) {
        handler.postDelayed(unit, delay)
    }

    override fun postAtUI(activity: Activity, action: () -> Unit) {
        post {
            activity.runOnUiThread(action)
        }
    }

    override fun postDelayedAtUI(activity: Activity, delay: Long, action: () -> Unit) {
        postDelayed(delay) {
            activity.runOnUiThread(action)
        }
    }
}

class EmptyHandlerWrapperImpl : HandlerWrapper {
    override fun cleanup() {
        // Do nothing
    }

    override fun post(unit: () -> Unit) {
        // Do nothing
    }

    override fun postDelayed(delay: Long, unit: () -> Unit) {
        // Do nothing
    }

    override fun postAtUI(activity: Activity, action: () -> Unit) {
        // Do nothing
    }

    override fun postDelayedAtUI(activity: Activity, delay: Long, action: () -> Unit) {
        // Do nothing
    }

}
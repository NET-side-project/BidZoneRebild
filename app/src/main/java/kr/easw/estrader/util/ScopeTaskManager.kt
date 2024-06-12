package kr.easw.estrader.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class ScopeTaskManager(private val parentScope: CoroutineScope) {

    private val mainScope = MainScope()

    fun runAtIo(block: suspend () -> Unit) {
        parentScope.launch(Dispatchers.IO) {
            block()
        }
    }

    fun runAtMain(block: suspend () -> Unit) {
        parentScope.launch(Dispatchers.Main) {
            block()
        }
    }

    fun runAtUI(block: suspend () -> Unit) {
        mainScope.launch {
            block()
        }
    }

}
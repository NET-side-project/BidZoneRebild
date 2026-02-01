package kr.easw.bidgaza.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ScopeTaskManager(private val parentScope: CoroutineScope) {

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
        parentScope.launch(Dispatchers.Main) {
            block()
        }
    }

}
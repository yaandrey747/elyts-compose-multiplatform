package extensions

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * Запуск корутины из VM с обязательной обработкой исключения.
 */
inline fun CoroutineScope.launchSafe(
    crossinline errorHandler: suspend (exception: Exception) -> Unit,
    crossinline block: suspend CoroutineScope.() -> Unit,
): Job {
    return this.launch {
        try {
            block()
        } catch (exception: Exception) {
            errorHandler(exception)
        }
    }
}
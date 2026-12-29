package drodobyte.android.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope

interface Event<T> : State<T> {
    @Composable
    fun LaunchOnFire(block: suspend CoroutineScope.(T) -> Unit)
}

private class LaunchEvent<T>(val content: (() -> T)?) : Event<T> {
    override val value get() = content!!()

    @Composable
    override fun LaunchOnFire(block: suspend CoroutineScope.(T) -> Unit) {
        if (content != null) {
            var done by remember(this) { mutableStateOf(false) }
            if (!done)
                LaunchedEffect(Unit) {
                    block(content())
                    done = true
                }
        }
    }
}

fun <T> event(value: () -> T): Event<T> = LaunchEvent(value)
fun <T> event(): Event<T> = LaunchEvent(null)

package elyts.ru

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.composegears.tiamat.Route

class AppActivity : ComponentActivity() {

    private var deeplinkIntent by mutableStateOf<Intent?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            ElytsApp(false) { navController ->
                LaunchedEffect(deeplinkIntent) {
                    val data = deeplinkIntent?.data
                    if (data != null) {
                        // process deeplink, eg: parse and use Route Api -> navController.route(...)
                        // for now it will reopen HomeScreen on any intent
                        navController.route(
                            Route.build(
                                // TODO FIX ME DEEPLINK HANDLER
                            )
                        )
                    }
                    deeplinkIntent = null
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deeplinkIntent = intent
    }
}

@Preview
@Composable
fun AppPreview() {
    ElytsApp(false)
}

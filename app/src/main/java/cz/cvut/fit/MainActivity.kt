package cz.cvut.fit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import cz.cvut.fit.ui.theme.MyApplicationTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val backstack = rememberNavBackStack(Screen.MainScreen)

                NavDisplay(
                    backstack,
                    onBack = { backstack.removeLastOrNull() },
                    entryProvider = entryProvider {
                        entry<Screen.MainScreen> {
                            MainScreen({id ->
                                backstack.add(
                                    Screen.DetailScreen(id)
                                )
                            })
                        }

                        entry<Screen.DetailScreen> {
                            DetailScreen(it.id)
                        }
                    }
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
    }

    override fun onResume(){
        super.onResume()
    }

    override fun onPause(){
        super.onPause()
    }

    override fun onStop(){
        super.onStop()
    }

    override fun onDestroy(){
        super.onDestroy()
    }
}

@Serializable
sealed interface Screen: NavKey {
    @Serializable
    data object MainScreen : Screen

    @Serializable
    data class DetailScreen(
        val id: String
    ) : Screen
}
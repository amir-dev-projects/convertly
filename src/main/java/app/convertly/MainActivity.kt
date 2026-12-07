
package app.convertly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.convertly.presentation.calculator.CalculatorScreen
import app.convertly.ui.theme.ConvertlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ConvertlyTheme {
                CalculatorScreen()
            }
        }
    }
}

package com.nadianh.emptycompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.nadianh.emptycompose.ui.theme.EmptyComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            EmptyComposeTheme {
                App()
            }
        }
    }

}

@Composable
private fun App() {
        Text("Hello")
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    App()
}
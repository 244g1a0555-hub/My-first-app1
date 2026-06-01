                                                            package com.example.myfirstapp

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
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
                                                            @Composable
                                                            fun Greeting(name: String, modifier: Modifier = Modifier) {
                                                                var display by remember { mutableStateOf("0") }

                                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                                    Text(text = display, fontSize = 48.sp)

                                                                    Row {
                                                                        Button(onClick = { display += "1" }) { Text("1") }
                                                                        Button(onClick = { display += "2" }) { Text("2") }
                                                                        Button(onClick = { display += "3" }) { Text("3") }
                                                                    }
                                                                    Row {
                                                                        Button(onClick = { display += "4" }) { Text("4") }
                                                                        Button(onClick = { display += "5" }) { Text("5") }
                                                                        Button(onClick = { display += "6" }) { Text("6") }
                                                                    }
                                                                    Row {
                                                                        Button(onClick = { display += "7" }) { Text("7") }
                                                                        Button(onClick = { display += "8" }) { Text("8") }
                                                                        Button(onClick = { display += "9" }) { Text("9") }
                                                                    }
                                                                    Row {
                                                                        Button(onClick = { display = "0" }) { Text("C") }
                                                                        Button(onClick = { display += "0" }) { Text("0") }
                                                                    }
                                                                }
                                                            }



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstAppTheme {
        Greeting("Android")
    }
}
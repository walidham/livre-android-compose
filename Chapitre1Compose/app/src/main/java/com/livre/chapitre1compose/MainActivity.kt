package com.livre.chapitre1compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livre.chapitre1compose.ui.theme.Chapitre1ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Chapitre1ComposeTheme {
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
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Chapitre1ComposeTheme {
        Greeting("Android")
    }
}

@Composable
fun CounterScreen() {
    // L'état "source de vérité" (observable par l'UI)
    var counter by remember { mutableStateOf(0) }
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Le Text affiche directement l'état
        Text(
            text = counter.toString(),
            fontSize = 32.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Le bouton modifie l'état -> l'UI se recompose automatiquement
        Button(
            onClick = { counter++ },
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Text("Incrémenter")
        }

        // Lecture/écriture "déclarative" : le TextField est lié à 'text'
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Saisissez un texte ici") } ,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
package com.example.mojaklasa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MojaKlasaScreen()
                }
            }
        }
    }
}

@Composable
fun MojaKlasaScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Zespół Szkół Technicznych",
            fontSize = 26.sp
        )

        Text(
            text = "Klasa: 2A",
            fontSize = 20.sp
        )

        InfoText(text = "Kierunek: Technik programista")

        Text(
            text = "Uczymy się tworzyć aplikacje, poznajemy języki programowania " +
                "i rozwijamy umiejętności pracy zespołowej.",
            fontSize = 16.sp
        )
    }
}

@Composable
fun InfoText(text: String) {
    Text(
        text = text,
        fontSize = 18.sp
    )
}

@Preview(showBackground = true)
@Composable
fun MojaKlasaPreview() {
    MaterialTheme {
        MojaKlasaScreen()
    }
}

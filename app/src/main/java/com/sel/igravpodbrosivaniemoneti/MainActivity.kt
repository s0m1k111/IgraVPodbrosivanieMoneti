package com.sel.igravpodbrosivaniemoneti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sel.igravpodbrosivaniemoneti.ui.theme.IgraVPodbrosivanieMonetiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IgraVPodbrosivanieMonetiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IgraVPodbrosivanieMoneti(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun IgraVPodbrosivanieMoneti(modifier: Modifier = Modifier) {
    var resultatMoneti by remember { mutableStateOf("oryol") }
    var vrashenie by remember { mutableStateOf(0f) }
    var schyot by remember { mutableStateOf(0) }
    var resultatIgri by remember { mutableStateOf("") }

    val animirovannoeVrashenie by animateFloatAsState(
        targetValue = vrashenie,
        animationSpec = tween(durationMillis = 800),
        label = "vrashenie_moneti"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Игра в Подбрасывание Монеты",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Счёт: $schyot",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .size(200.dp)
                .shadow(8.dp, CircleShape)
        ) {
            Image(
                painter = painterResource(
                    if (resultatMoneti == "oryol") R.drawable.coin_heads else R.drawable.coin_tails
                ),
                contentDescription = "Moneta",
                modifier = Modifier
                    .fillMaxSize()
                    .rotate(animirovannoeVrashenie)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = when (resultatIgri) {
                "pobeda" -> "🎉 Победа! +1 очко"
                "proigrysh" -> "😞 Проигрыш"
                else -> "Выберите сторону"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = when (resultatIgri) {
                "pobeda" -> Color.Green
                "proigrysh" -> Color.Red
                else -> Color.Gray
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Выберите сторону:",
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    podbrositMonetu("oryol") { resultat, ishod ->
                        resultatMoneti = resultat
                        resultatIgri = ishod
                        if (ishod == "pobeda") schyot++
                        vrashenie += 720f
                    }
                },
                modifier = Modifier.size(120.dp, 50.dp)
            ) {
                Text("ОРЁЛ")
            }

            Button(
                onClick = {
                    podbrositMonetu("reshka") { resultat, ishod ->
                        resultatMoneti = resultat
                        resultatIgri = ishod
                        if (ishod == "pobeda") schyot++
                        vrashenie += 720f
                    }
                },
                modifier = Modifier.size(120.dp, 50.dp)
            ) {
                Text("РЕШКА")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                schyot = 0
                resultatIgri = ""
                resultatMoneti = "oryol"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Сбросить игру")
        }
    }
}

private fun podbrositMonetu(vyborPolzovatelya: String, priRezultate: (String, String) -> Unit) {
    val storonyMoneti = listOf("oryol", "reshka")
    val resultatBroska = storonyMoneti.random()

    val ishodIgri = if (vyborPolzovatelya == resultatBroska) "pobeda" else "proigrysh"

    priRezultate(resultatBroska, ishodIgri)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    IgraVPodbrosivanieMonetiTheme {
        IgraVPodbrosivanieMoneti()
    }
}
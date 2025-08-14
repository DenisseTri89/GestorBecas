/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.becas.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.MaterialTheme

import androidx.wear.compose.material.Text
import com.example.becas.presentation.theme.BecasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BecasTheme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    MensajeDeEspera()
                }
            }
        }
    }
}

@Composable
fun MensajeDeEspera() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Becas UTH",
            style = MaterialTheme.typography.title3 // cambio aquí
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Esperando notificaciones sobre tu beca ...",
            style = MaterialTheme.typography.body1  // cambio aquí
        )
    }
}

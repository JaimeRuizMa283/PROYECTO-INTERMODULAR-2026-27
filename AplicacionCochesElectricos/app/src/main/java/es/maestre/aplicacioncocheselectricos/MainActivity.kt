package es.maestre.aplicacioncocheselectricos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.maestre.aplicacioncocheselectricos.data.database.AppDatabase
import es.maestre.aplicacioncocheselectricos.ui.PantallaCoches
import es.maestre.aplicacioncocheselectricos.ui.PantallaPrincipal
import es.maestre.aplicacioncocheselectricos.ui.theme.AplicacionCochesElectricosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database= AppDatabase.obtenerInstancia(this)
        setContent {
            AplicacionCochesElectricosTheme {
                Scaffold(
                    modifier=Modifier.fillMaxSize()
                ) {
                    innerPadding ->
                    PantallaPrincipal(
                        database=database,
                        modifier=Modifier.padding(innerPadding)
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
    AplicacionCochesElectricosTheme {
        Greeting("Android")
    }
}
package es.maestre.aplicacioncocheselectricos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeightIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.maestre.aplicacioncocheselectricos.data.database.AppDatabase

@Composable
fun PantallaPrincipal (
    database: AppDatabase,
    modifier: Modifier = Modifier
) {
    var pantalla by remember { mutableStateOf("principal") }
    when (pantalla) {
        "principal" -> {
            Column(
                modifier=modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text="Coches eléctricos",
                    style=MaterialTheme.typography.headlineLarge
                )
                Text(
                    text="Menú principal",
                    style=MaterialTheme.typography.titleMedium
                )
                Spacer(modifier=Modifier.height(16.dp))

                Button(
                    onClick={pantalla="coches"},
                    modifier=Modifier.fillMaxWidth()
                ) {
                    Text("Mis vehículos")
                }
            }
        }
        "coches" -> {
            Column(
                modifier=modifier.fillMaxSize()
            ) {
                Button(
                    onClick={pantalla="principal"},
                    modifier=Modifier.fillMaxWidth()
                ) {
                    Text("Volver")
                }
               PantallaCoches(
                   dao=database.cocheElectricoDao(),
                   modifier=Modifier.weight(1f)
               )
            }
        }
    }
}
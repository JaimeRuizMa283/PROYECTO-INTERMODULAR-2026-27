package es.maestre.aplicacioncocheselectricos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.maestre.aplicacioncocheselectricos.data.dao.CocheElectricoDao
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import androidx.compose.material3.*
@Composable
fun PantallaDatosCoches(
    dao: CocheElectricoDao,
    onVolver: () -> Unit,
    onSeleccionar: (CocheElectrico) -> Unit,
    modifier: Modifier = Modifier
) {
    val coches by dao.listarTodos()
        .collectAsState(initial=emptyList())
    Column(
        modifier=modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text="Coches registrados",
            style=MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier=Modifier.height(16.dp))

        Button(
            onClick=onVolver,
            modifier=Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }

        Spacer(modifier=Modifier.height(16.dp))

        Spacer(modifier=Modifier.height(16.dp))

        if (coches.isEmpty()) {
            Text("No hay coches registrados")
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement= Arrangement.spacedBy(8.dp)
        ) {
            items(coches) { coche ->
                Card(
                    modifier=Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier=Modifier.padding(16.dp)
                    ) {
                        Text(
                            text="${coche.marca} ${coche.modelo}",
                            style=MaterialTheme.typography.titleLarge
                        )
                        Text("Matrícula: ${coche.matricula}")
                        Text("Motor: ${coche.motor}")
                        Text("Batería: ${coche.kwhNetos} kWh")
                        Text("Email: ${coche.email}")

                        Spacer(modifier=Modifier.height(8.dp))

                        Button(
                            onClick={
                                onSeleccionar(coche)
                            },
                            modifier=Modifier.fillMaxWidth()
                        ) {
                            Text("Seleccionar coche")
                        }
                    }
                }
            }
        }
    }
}
package es.maestre.aplicacioncocheselectricos.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.maestre.aplicacioncocheselectricos.data.dao.CocheElectricoDao
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.ui.CocheItem

@Composable
fun PantallaCoches (
    dao: CocheElectricoDao,
    modifier: Modifier = Modifier
) {
    val coches by dao.listarTodos()
        .collectAsState(initial = emptyList())

    Column(modifier = modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(
            text = "Coches eléctricos",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier= Modifier.height(16.dp))
        LazyColumn(
            verticalArrangement= Arrangement.spacedBy(8.dp)
        ) {
            items(coches) { coche ->

                CocheItem(coche)
            }
        }
    }
}

@Composable
fun CocheItem(coche: CocheElectrico) {
   Card(
       modifier=Modifier.fillMaxWidth()
   ) {
       Row(
           modifier= Modifier
               .fillMaxWidth()
               .padding(16.dp),
       ) {
           Column {
               Text(
                   text="${coche.marca} ${coche.modelo}",
                   style=MaterialTheme.typography.titleLarge
               )
               Text("Matrícula: ${coche.matricula}")
               Text("Motor: ${coche.motor}")
               Text("Batería: ${coche.kwhNetos} kWh")
               Text("Email: ${coche.email}")
           }
       }
   }
}

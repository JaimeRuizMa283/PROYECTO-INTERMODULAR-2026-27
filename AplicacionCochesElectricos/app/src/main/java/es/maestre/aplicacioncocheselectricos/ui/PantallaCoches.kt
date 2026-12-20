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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.ui.CocheItem
import kotlinx.coroutines.launch

@Composable
fun PantallaCoches (
    dao: CocheElectricoDao,
    modifier: Modifier = Modifier
) {
    val coches by dao.listarTodos()
        .collectAsState(initial = emptyList())

    var marca by remember { mutableStateOf("")}
    var modelo by remember { mutableStateOf("")}
    var matricula by remember { mutableStateOf("")}
    var motor by remember { mutableStateOf("")}
    var kwhNetos by remember { mutableStateOf("")}
    var email by remember { mutableStateOf("")}
    var error by remember { mutableStateOf("")}
    var cocheSeleccionado by remember {
        mutableStateOf<CocheElectrico?>(null)
    }
    var mostrarConfirmacion by remember {
        mutableStateOf(false)
    }
    val scope = rememberCoroutineScope()
    Column(modifier = modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(
            text = "Coches eléctricos",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = marca,
            onValueChange = { marca = it },
            label = { Text("Marca") },
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = modelo,
            onValueChange = { modelo = it },
            label = { Text("Modelo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = matricula,
            onValueChange = { matricula = it },
            label = { Text("Matrícula") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = motor,
            onValueChange = { motor = it },
            label = { Text("Motor") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = kwhNetos,
            onValueChange = { kwhNetos = it },
            label = { Text("Batería (kWh)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(16.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val kwh = kwhNetos.toDoubleOrNull()
                if (marca.isBlank() || modelo.isBlank() || matricula.isBlank() || motor.isBlank() || email.isBlank()) {
                    error = "Debes rellenar todos los campos"
                } else if (kwh == null || !kwh.isFinite() || kwh <= 0) {
                    error = "La capacidad debe ser mayor que 0"
                } else {
                    val coche = CocheElectrico(
                        marca = marca,
                        modelo = modelo,
                        matricula = matricula,
                        motor = motor,
                        kwhNetos = kwh,
                        email = email
                    )
                    scope.launch {
                        dao.insertar(coche)
                        marca = ""
                        modelo = ""
                        matricula = ""
                        motor = ""
                        kwhNetos = ""
                        email = ""
                        error = ""
                    }
                }
            },
            modifier=Modifier.fillMaxWidth()
        ) {
            Text("Añadir")
        }
        if (error.isNotEmpty()) {
            Text(
                text=error,
                color=MaterialTheme.colorScheme.error
            )
        }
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

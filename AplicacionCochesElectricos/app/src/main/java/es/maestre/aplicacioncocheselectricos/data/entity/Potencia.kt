package es.maestre.aplicacioncocheselectricos.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "POTENCIA")
data class Potencia(
    @PrimaryKey(autoGenerate = true)
    val idPotencia: Int = 0,

    val precio: Double,
    val autonomia: Double,
    val distancia: Double,
    val consumo_recorrido: Double
)

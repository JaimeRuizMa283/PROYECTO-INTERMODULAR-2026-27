package es.maestre.aplicacioncocheselectricos.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="COCHE_ELECTRICO")
data class CocheElectrico(
    @PrimaryKey(true)
    val idCocheElectrico: Int = 0,
    val modelo: String,
    val marca: String,
    val matricula: String,
    val motor: String,
    val kwhNetos: Double,
    val email: String
)

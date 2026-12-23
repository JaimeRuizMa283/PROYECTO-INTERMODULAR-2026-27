package es.maestre.aplicacioncocheselectricos.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="MAPA_PUNTO_CARGA")
data class MapaPuntoCarga(
    @PrimaryKey(autoGenerate = true)
    val idMapaPuntoCarga: Int = 0,

    val puntoCarga: String,
    val ubicacion: String,
    val tipoconector: String,
    val gratuito: Boolean,
    val dePago: Boolean,
    val comentario: String? = null,
    val potenciaCarga: Double,
    val tipoPuntoCarga: String,
    val tiempoCarga: Double
)

package es.maestre.aplicacioncocheselectricos.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "CALCULADORA",
    foreignKeys = [
        ForeignKey(
            entity = MapaPuntoCarga::class,
            parentColumns = ["idMapaPuntoCarga"],
            childColumns = ["idMapaPuntoCarga"]
        ),
        ForeignKey(
            entity = Bateria::class,
            parentColumns = ["idBateria"],
            childColumns = ["idBateria"]
        ),
        ForeignKey(
            entity = CocheElectrico::class,
            parentColumns = ["idCocheElectrico"],
            childColumns = ["idCocheElectrico"]
        ),
    ],
    indices = [
        Index(value=["idMapaPuntoCarga"]),
        Index(value=["idBateria"]),
        Index(value=["idCocheElectrico"]),
    ]
)
data class Calculadora(
    @PrimaryKey(autoGenerate = true)
    val idCalculadora: Int=0,


    val carga: Double,
    val tiempoCarga: Double,

    val precioRecarga: Double,
    val autonomiaRecuperada: Double,
    val idMapaPuntoCarga: Int,
    val idBateria: Int,
    val idCocheElectrico: Int
)

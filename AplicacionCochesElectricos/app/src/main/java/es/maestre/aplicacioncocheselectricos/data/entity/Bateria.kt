package es.maestre.aplicacioncocheselectricos.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName="BATERIA",
    foreignKeys=[
        ForeignKey(
            entity= Potencia::class,
            parentColumns=["idPotencia"],
            childColumns=["idPotencia"]
        )
    ],
    indices=[
        Index(value=["idPotencia"])
    ]
)
data class Bateria()

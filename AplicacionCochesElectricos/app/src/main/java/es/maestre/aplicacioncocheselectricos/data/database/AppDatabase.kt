package es.maestre.aplicacioncocheselectricos.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico

import es.maestre.aplicacioncocheselectricos.data.entity.*
import es.maestre.aplicacioncocheselectricos.data.dao.*
import androidx.room.RoomDatabase

@Database(
    entities = [
        CocheElectrico::class,
        Potencia::class,
        MapaPuntoCarga::class,
        Bateria::class,
        Calculadora::class
    ],
    version=2,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun cocheElectricoDao(): CocheElectricoDao

    abstract fun potenciaDao(): PotenciaDao

    abstract fun mapaPuntoCargaDao(): MapaPuntoCargaDao

    abstract fun bateriaDao(): BateriaDao

    abstract fun calculadoraDao(): CalculadoraDao

    companion object {
        @Volatile
        private var instancia: AppDatabase? = null

        fun obtenerInstancia(context: Context): AppDatabase {
            return instancia ?: synchronized(this) {
                val nuevaInstancia= Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "coche_electrico.db"
                ).fallbackToDestructiveMigration(true).build()

                instancia=nuevaInstancia

                nuevaInstancia
            }
        }
    }
}
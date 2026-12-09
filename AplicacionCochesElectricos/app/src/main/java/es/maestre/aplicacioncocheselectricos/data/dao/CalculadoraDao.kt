package es.maestre.aplicacioncocheselectricos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.maestre.aplicacioncocheselectricos.data.entity.Bateria
import es.maestre.aplicacioncocheselectricos.data.entity.Calculadora
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.data.entity.MapaPuntoCarga
import kotlinx.coroutines.flow.Flow

@Dao
interface CalculadoraDao {
    @Insert
    suspend fun insertar(calculadora: Calculadora): Long

    @Update
    suspend fun modificar(calculadora: Calculadora)

    @Delete
    suspend fun eliminar(calculadora: Calculadora)

    @Query("SELECT * FROM CALCULADORA")
    fun listarTodos(): Flow<List<Calculadora>>

    @Query("SELECT * FROM CALCULADORA WHERE idCalculadora=:id")
    suspend fun buscarPorId(id: Int): Calculadora?
}
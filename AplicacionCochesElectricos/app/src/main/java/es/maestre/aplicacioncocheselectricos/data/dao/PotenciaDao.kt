package es.maestre.aplicacioncocheselectricos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.data.entity.Potencia
import kotlinx.coroutines.flow.Flow

@Dao
interface PotenciaDao {
    @Insert
    suspend fun insertar(potencia: Potencia): Long

    @Update
    suspend fun modificar(potencia: Potencia)

    @Delete
    suspend fun eliminar(potencia: Potencia)

    @Query("SELECT * FROM POTENCIA")
    fun listarTodos(): Flow<List<Potencia>>

    @Query("SELECT * FROM POTENCIA WHERE idPotencia=:id")
    suspend fun buscarPorId(id: Int): Potencia?
}
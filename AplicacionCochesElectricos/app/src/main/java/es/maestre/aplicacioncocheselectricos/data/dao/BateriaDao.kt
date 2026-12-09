package es.maestre.aplicacioncocheselectricos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.maestre.aplicacioncocheselectricos.data.entity.Bateria
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.data.entity.MapaPuntoCarga
import kotlinx.coroutines.flow.Flow

@Dao
interface BateriaDao {
    @Insert
    suspend fun insertar(bateria: Bateria): Long

    @Update
    suspend fun modificar(bateria: Bateria)

    @Delete
    suspend fun eliminar(bateria: Bateria)

    @Query("SELECT * FROM BATERIA")
    fun listarTodos(): Flow<List<Bateria>>

    @Query("SELECT * FROM BATERIA WHERE idBateria=:id")
    suspend fun buscarPorId(id: Int): Bateria?
}
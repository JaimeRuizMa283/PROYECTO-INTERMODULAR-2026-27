package es.maestre.aplicacioncocheselectricos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import es.maestre.aplicacioncocheselectricos.data.entity.MapaPuntoCarga
import kotlinx.coroutines.flow.Flow

@Dao
interface MapaPuntoCargaDao {
    @Insert
    suspend fun insertar(puntoCarga: MapaPuntoCarga): Long

    @Update
    suspend fun modificar(puntoCarga: MapaPuntoCarga)

    @Delete
    suspend fun eliminar(puntoCarga: MapaPuntoCarga)

    @Query("SELECT * FROM MAPA_PUNTO_CARGA")
    fun listarTodos(): Flow<List<MapaPuntoCarga>>

    @Query("SELECT * FROM MAPA_PUNTO_CARGA WHERE idMapaPuntoCarga=:id")
    suspend fun buscarPorId(id: Int): MapaPuntoCarga?
}
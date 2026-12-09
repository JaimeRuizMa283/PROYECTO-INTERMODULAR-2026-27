package es.maestre.aplicacioncocheselectricos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico
import kotlinx.coroutines.flow.Flow

@Dao
interface CocheElectricoDao {
    @Insert
    suspend fun insertar(coche: CocheElectrico): Long

    @Update
    suspend fun modificar(coche: CocheElectrico)

    @Delete
    suspend fun eliminar(coche: CocheElectrico)

    @Query("SELECT * FROM COCHE_ELECTRICO")
    fun listarTodos(): Flow<List<CocheElectrico>>

    @Query("SELECT * FROM COCHE_ELECTRICO WHERE idCocheElectrico=:id")
    suspend fun buscarPorId(id: Int): CocheElectrico?
}
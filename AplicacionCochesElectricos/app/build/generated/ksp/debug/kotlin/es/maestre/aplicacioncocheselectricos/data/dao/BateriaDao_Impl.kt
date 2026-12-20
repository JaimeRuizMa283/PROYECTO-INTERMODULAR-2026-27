package es.maestre.aplicacioncocheselectricos.`data`.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import es.maestre.aplicacioncocheselectricos.`data`.entity.Bateria
import javax.`annotation`.processing.Generated
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class BateriaDao_Impl(
  __db: RoomDatabase,
) : BateriaDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfBateria: EntityInsertAdapter<Bateria>

  private val __deleteAdapterOfBateria: EntityDeleteOrUpdateAdapter<Bateria>

  private val __updateAdapterOfBateria: EntityDeleteOrUpdateAdapter<Bateria>
  init {
    this.__db = __db
    this.__insertAdapterOfBateria = object : EntityInsertAdapter<Bateria>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `BATERIA` (`idBateria`,`capacidad`,`consumo`,`porcentajeInicial`,`porcentajeFinal`,`idPotencia`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Bateria) {
        statement.bindLong(1, entity.idBateria.toLong())
        statement.bindDouble(2, entity.capacidad)
        statement.bindDouble(3, entity.consumo)
        statement.bindDouble(4, entity.porcentajeInicial)
        statement.bindDouble(5, entity.porcentajeFinal)
        statement.bindLong(6, entity.idPotencia.toLong())
      }
    }
    this.__deleteAdapterOfBateria = object : EntityDeleteOrUpdateAdapter<Bateria>() {
      protected override fun createQuery(): String = "DELETE FROM `BATERIA` WHERE `idBateria` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Bateria) {
        statement.bindLong(1, entity.idBateria.toLong())
      }
    }
    this.__updateAdapterOfBateria = object : EntityDeleteOrUpdateAdapter<Bateria>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `BATERIA` SET `idBateria` = ?,`capacidad` = ?,`consumo` = ?,`porcentajeInicial` = ?,`porcentajeFinal` = ?,`idPotencia` = ? WHERE `idBateria` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Bateria) {
        statement.bindLong(1, entity.idBateria.toLong())
        statement.bindDouble(2, entity.capacidad)
        statement.bindDouble(3, entity.consumo)
        statement.bindDouble(4, entity.porcentajeInicial)
        statement.bindDouble(5, entity.porcentajeFinal)
        statement.bindLong(6, entity.idPotencia.toLong())
        statement.bindLong(7, entity.idBateria.toLong())
      }
    }
  }

  public override suspend fun insertar(bateria: Bateria): Long = performSuspending(__db, false,
      true) { _connection ->
    val _result: Long = __insertAdapterOfBateria.insertAndReturnId(_connection, bateria)
    _result
  }

  public override suspend fun eliminar(bateria: Bateria): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfBateria.handle(_connection, bateria)
  }

  public override suspend fun modificar(bateria: Bateria): Unit = performSuspending(__db, false,
      true) { _connection ->
    __updateAdapterOfBateria.handle(_connection, bateria)
  }

  public override fun listarTodos(): Flow<List<Bateria>> {
    val _sql: String = "SELECT * FROM BATERIA"
    return createFlow(__db, false, arrayOf("BATERIA")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfIdBateria: Int = getColumnIndexOrThrow(_stmt, "idBateria")
        val _columnIndexOfCapacidad: Int = getColumnIndexOrThrow(_stmt, "capacidad")
        val _columnIndexOfConsumo: Int = getColumnIndexOrThrow(_stmt, "consumo")
        val _columnIndexOfPorcentajeInicial: Int = getColumnIndexOrThrow(_stmt, "porcentajeInicial")
        val _columnIndexOfPorcentajeFinal: Int = getColumnIndexOrThrow(_stmt, "porcentajeFinal")
        val _columnIndexOfIdPotencia: Int = getColumnIndexOrThrow(_stmt, "idPotencia")
        val _result: MutableList<Bateria> = mutableListOf()
        while (_stmt.step()) {
          val _item: Bateria
          val _tmpIdBateria: Int
          _tmpIdBateria = _stmt.getLong(_columnIndexOfIdBateria).toInt()
          val _tmpCapacidad: Double
          _tmpCapacidad = _stmt.getDouble(_columnIndexOfCapacidad)
          val _tmpConsumo: Double
          _tmpConsumo = _stmt.getDouble(_columnIndexOfConsumo)
          val _tmpPorcentajeInicial: Double
          _tmpPorcentajeInicial = _stmt.getDouble(_columnIndexOfPorcentajeInicial)
          val _tmpPorcentajeFinal: Double
          _tmpPorcentajeFinal = _stmt.getDouble(_columnIndexOfPorcentajeFinal)
          val _tmpIdPotencia: Int
          _tmpIdPotencia = _stmt.getLong(_columnIndexOfIdPotencia).toInt()
          _item =
              Bateria(_tmpIdBateria,_tmpCapacidad,_tmpConsumo,_tmpPorcentajeInicial,_tmpPorcentajeFinal,_tmpIdPotencia)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun buscarPorId(id: Int): Bateria? {
    val _sql: String = "SELECT * FROM BATERIA WHERE idBateria=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfIdBateria: Int = getColumnIndexOrThrow(_stmt, "idBateria")
        val _columnIndexOfCapacidad: Int = getColumnIndexOrThrow(_stmt, "capacidad")
        val _columnIndexOfConsumo: Int = getColumnIndexOrThrow(_stmt, "consumo")
        val _columnIndexOfPorcentajeInicial: Int = getColumnIndexOrThrow(_stmt, "porcentajeInicial")
        val _columnIndexOfPorcentajeFinal: Int = getColumnIndexOrThrow(_stmt, "porcentajeFinal")
        val _columnIndexOfIdPotencia: Int = getColumnIndexOrThrow(_stmt, "idPotencia")
        val _result: Bateria?
        if (_stmt.step()) {
          val _tmpIdBateria: Int
          _tmpIdBateria = _stmt.getLong(_columnIndexOfIdBateria).toInt()
          val _tmpCapacidad: Double
          _tmpCapacidad = _stmt.getDouble(_columnIndexOfCapacidad)
          val _tmpConsumo: Double
          _tmpConsumo = _stmt.getDouble(_columnIndexOfConsumo)
          val _tmpPorcentajeInicial: Double
          _tmpPorcentajeInicial = _stmt.getDouble(_columnIndexOfPorcentajeInicial)
          val _tmpPorcentajeFinal: Double
          _tmpPorcentajeFinal = _stmt.getDouble(_columnIndexOfPorcentajeFinal)
          val _tmpIdPotencia: Int
          _tmpIdPotencia = _stmt.getLong(_columnIndexOfIdPotencia).toInt()
          _result =
              Bateria(_tmpIdBateria,_tmpCapacidad,_tmpConsumo,_tmpPorcentajeInicial,_tmpPorcentajeFinal,_tmpIdPotencia)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

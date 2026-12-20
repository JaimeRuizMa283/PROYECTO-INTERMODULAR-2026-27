package es.maestre.aplicacioncocheselectricos.`data`.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import es.maestre.aplicacioncocheselectricos.`data`.entity.Calculadora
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
public class CalculadoraDao_Impl(
  __db: RoomDatabase,
) : CalculadoraDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfCalculadora: EntityInsertAdapter<Calculadora>

  private val __deleteAdapterOfCalculadora: EntityDeleteOrUpdateAdapter<Calculadora>

  private val __updateAdapterOfCalculadora: EntityDeleteOrUpdateAdapter<Calculadora>
  init {
    this.__db = __db
    this.__insertAdapterOfCalculadora = object : EntityInsertAdapter<Calculadora>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `CALCULADORA` (`idCalculadora`,`carga`,`tiempoCarga`,`idMapaPuntoCarga`,`idBateria`,`idCocheElectrico`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Calculadora) {
        statement.bindLong(1, entity.idCalculadora.toLong())
        statement.bindDouble(2, entity.carga)
        statement.bindDouble(3, entity.tiempoCarga)
        statement.bindLong(4, entity.idMapaPuntoCarga.toLong())
        statement.bindLong(5, entity.idBateria.toLong())
        statement.bindLong(6, entity.idCocheElectrico.toLong())
      }
    }
    this.__deleteAdapterOfCalculadora = object : EntityDeleteOrUpdateAdapter<Calculadora>() {
      protected override fun createQuery(): String =
          "DELETE FROM `CALCULADORA` WHERE `idCalculadora` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Calculadora) {
        statement.bindLong(1, entity.idCalculadora.toLong())
      }
    }
    this.__updateAdapterOfCalculadora = object : EntityDeleteOrUpdateAdapter<Calculadora>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `CALCULADORA` SET `idCalculadora` = ?,`carga` = ?,`tiempoCarga` = ?,`idMapaPuntoCarga` = ?,`idBateria` = ?,`idCocheElectrico` = ? WHERE `idCalculadora` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Calculadora) {
        statement.bindLong(1, entity.idCalculadora.toLong())
        statement.bindDouble(2, entity.carga)
        statement.bindDouble(3, entity.tiempoCarga)
        statement.bindLong(4, entity.idMapaPuntoCarga.toLong())
        statement.bindLong(5, entity.idBateria.toLong())
        statement.bindLong(6, entity.idCocheElectrico.toLong())
        statement.bindLong(7, entity.idCalculadora.toLong())
      }
    }
  }

  public override suspend fun insertar(calculadora: Calculadora): Long = performSuspending(__db,
      false, true) { _connection ->
    val _result: Long = __insertAdapterOfCalculadora.insertAndReturnId(_connection, calculadora)
    _result
  }

  public override suspend fun eliminar(calculadora: Calculadora): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfCalculadora.handle(_connection, calculadora)
  }

  public override suspend fun modificar(calculadora: Calculadora): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfCalculadora.handle(_connection, calculadora)
  }

  public override fun listarTodos(): Flow<List<Calculadora>> {
    val _sql: String = "SELECT * FROM CALCULADORA"
    return createFlow(__db, false, arrayOf("CALCULADORA")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfIdCalculadora: Int = getColumnIndexOrThrow(_stmt, "idCalculadora")
        val _columnIndexOfCarga: Int = getColumnIndexOrThrow(_stmt, "carga")
        val _columnIndexOfTiempoCarga: Int = getColumnIndexOrThrow(_stmt, "tiempoCarga")
        val _columnIndexOfIdMapaPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "idMapaPuntoCarga")
        val _columnIndexOfIdBateria: Int = getColumnIndexOrThrow(_stmt, "idBateria")
        val _columnIndexOfIdCocheElectrico: Int = getColumnIndexOrThrow(_stmt, "idCocheElectrico")
        val _result: MutableList<Calculadora> = mutableListOf()
        while (_stmt.step()) {
          val _item: Calculadora
          val _tmpIdCalculadora: Int
          _tmpIdCalculadora = _stmt.getLong(_columnIndexOfIdCalculadora).toInt()
          val _tmpCarga: Double
          _tmpCarga = _stmt.getDouble(_columnIndexOfCarga)
          val _tmpTiempoCarga: Double
          _tmpTiempoCarga = _stmt.getDouble(_columnIndexOfTiempoCarga)
          val _tmpIdMapaPuntoCarga: Int
          _tmpIdMapaPuntoCarga = _stmt.getLong(_columnIndexOfIdMapaPuntoCarga).toInt()
          val _tmpIdBateria: Int
          _tmpIdBateria = _stmt.getLong(_columnIndexOfIdBateria).toInt()
          val _tmpIdCocheElectrico: Int
          _tmpIdCocheElectrico = _stmt.getLong(_columnIndexOfIdCocheElectrico).toInt()
          _item =
              Calculadora(_tmpIdCalculadora,_tmpCarga,_tmpTiempoCarga,_tmpIdMapaPuntoCarga,_tmpIdBateria,_tmpIdCocheElectrico)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun buscarPorId(id: Int): Calculadora? {
    val _sql: String = "SELECT * FROM CALCULADORA WHERE idCalculadora=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfIdCalculadora: Int = getColumnIndexOrThrow(_stmt, "idCalculadora")
        val _columnIndexOfCarga: Int = getColumnIndexOrThrow(_stmt, "carga")
        val _columnIndexOfTiempoCarga: Int = getColumnIndexOrThrow(_stmt, "tiempoCarga")
        val _columnIndexOfIdMapaPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "idMapaPuntoCarga")
        val _columnIndexOfIdBateria: Int = getColumnIndexOrThrow(_stmt, "idBateria")
        val _columnIndexOfIdCocheElectrico: Int = getColumnIndexOrThrow(_stmt, "idCocheElectrico")
        val _result: Calculadora?
        if (_stmt.step()) {
          val _tmpIdCalculadora: Int
          _tmpIdCalculadora = _stmt.getLong(_columnIndexOfIdCalculadora).toInt()
          val _tmpCarga: Double
          _tmpCarga = _stmt.getDouble(_columnIndexOfCarga)
          val _tmpTiempoCarga: Double
          _tmpTiempoCarga = _stmt.getDouble(_columnIndexOfTiempoCarga)
          val _tmpIdMapaPuntoCarga: Int
          _tmpIdMapaPuntoCarga = _stmt.getLong(_columnIndexOfIdMapaPuntoCarga).toInt()
          val _tmpIdBateria: Int
          _tmpIdBateria = _stmt.getLong(_columnIndexOfIdBateria).toInt()
          val _tmpIdCocheElectrico: Int
          _tmpIdCocheElectrico = _stmt.getLong(_columnIndexOfIdCocheElectrico).toInt()
          _result =
              Calculadora(_tmpIdCalculadora,_tmpCarga,_tmpTiempoCarga,_tmpIdMapaPuntoCarga,_tmpIdBateria,_tmpIdCocheElectrico)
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

package es.maestre.aplicacioncocheselectricos.`data`.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import es.maestre.aplicacioncocheselectricos.`data`.entity.CocheElectrico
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
public class CocheElectricoDao_Impl(
  __db: RoomDatabase,
) : CocheElectricoDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfCocheElectrico: EntityInsertAdapter<CocheElectrico>

  private val __deleteAdapterOfCocheElectrico: EntityDeleteOrUpdateAdapter<CocheElectrico>

  private val __updateAdapterOfCocheElectrico: EntityDeleteOrUpdateAdapter<CocheElectrico>
  init {
    this.__db = __db
    this.__insertAdapterOfCocheElectrico = object : EntityInsertAdapter<CocheElectrico>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `COCHE_ELECTRICO` (`idCocheElectrico`,`modelo`,`marca`,`matricula`,`motor`,`kwhNetos`,`email`) VALUES (nullif(?, 0),?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: CocheElectrico) {
        statement.bindLong(1, entity.idCocheElectrico.toLong())
        statement.bindText(2, entity.modelo)
        statement.bindText(3, entity.marca)
        statement.bindText(4, entity.matricula)
        statement.bindText(5, entity.motor)
        statement.bindDouble(6, entity.kwhNetos)
        statement.bindText(7, entity.email)
      }
    }
    this.__deleteAdapterOfCocheElectrico = object : EntityDeleteOrUpdateAdapter<CocheElectrico>() {
      protected override fun createQuery(): String =
          "DELETE FROM `COCHE_ELECTRICO` WHERE `idCocheElectrico` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CocheElectrico) {
        statement.bindLong(1, entity.idCocheElectrico.toLong())
      }
    }
    this.__updateAdapterOfCocheElectrico = object : EntityDeleteOrUpdateAdapter<CocheElectrico>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `COCHE_ELECTRICO` SET `idCocheElectrico` = ?,`modelo` = ?,`marca` = ?,`matricula` = ?,`motor` = ?,`kwhNetos` = ?,`email` = ? WHERE `idCocheElectrico` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CocheElectrico) {
        statement.bindLong(1, entity.idCocheElectrico.toLong())
        statement.bindText(2, entity.modelo)
        statement.bindText(3, entity.marca)
        statement.bindText(4, entity.matricula)
        statement.bindText(5, entity.motor)
        statement.bindDouble(6, entity.kwhNetos)
        statement.bindText(7, entity.email)
        statement.bindLong(8, entity.idCocheElectrico.toLong())
      }
    }
  }

  public override suspend fun insertar(coche: CocheElectrico): Long = performSuspending(__db, false,
      true) { _connection ->
    val _result: Long = __insertAdapterOfCocheElectrico.insertAndReturnId(_connection, coche)
    _result
  }

  public override suspend fun eliminar(coche: CocheElectrico): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfCocheElectrico.handle(_connection, coche)
  }

  public override suspend fun modificar(coche: CocheElectrico): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfCocheElectrico.handle(_connection, coche)
  }

  public override fun listarTodos(): Flow<List<CocheElectrico>> {
    val _sql: String = "SELECT * FROM COCHE_ELECTRICO"
    return createFlow(__db, false, arrayOf("COCHE_ELECTRICO")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfIdCocheElectrico: Int = getColumnIndexOrThrow(_stmt, "idCocheElectrico")
        val _columnIndexOfModelo: Int = getColumnIndexOrThrow(_stmt, "modelo")
        val _columnIndexOfMarca: Int = getColumnIndexOrThrow(_stmt, "marca")
        val _columnIndexOfMatricula: Int = getColumnIndexOrThrow(_stmt, "matricula")
        val _columnIndexOfMotor: Int = getColumnIndexOrThrow(_stmt, "motor")
        val _columnIndexOfKwhNetos: Int = getColumnIndexOrThrow(_stmt, "kwhNetos")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _result: MutableList<CocheElectrico> = mutableListOf()
        while (_stmt.step()) {
          val _item: CocheElectrico
          val _tmpIdCocheElectrico: Int
          _tmpIdCocheElectrico = _stmt.getLong(_columnIndexOfIdCocheElectrico).toInt()
          val _tmpModelo: String
          _tmpModelo = _stmt.getText(_columnIndexOfModelo)
          val _tmpMarca: String
          _tmpMarca = _stmt.getText(_columnIndexOfMarca)
          val _tmpMatricula: String
          _tmpMatricula = _stmt.getText(_columnIndexOfMatricula)
          val _tmpMotor: String
          _tmpMotor = _stmt.getText(_columnIndexOfMotor)
          val _tmpKwhNetos: Double
          _tmpKwhNetos = _stmt.getDouble(_columnIndexOfKwhNetos)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          _item =
              CocheElectrico(_tmpIdCocheElectrico,_tmpModelo,_tmpMarca,_tmpMatricula,_tmpMotor,_tmpKwhNetos,_tmpEmail)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun buscarPorId(id: Int): CocheElectrico? {
    val _sql: String = "SELECT * FROM COCHE_ELECTRICO WHERE idCocheElectrico=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfIdCocheElectrico: Int = getColumnIndexOrThrow(_stmt, "idCocheElectrico")
        val _columnIndexOfModelo: Int = getColumnIndexOrThrow(_stmt, "modelo")
        val _columnIndexOfMarca: Int = getColumnIndexOrThrow(_stmt, "marca")
        val _columnIndexOfMatricula: Int = getColumnIndexOrThrow(_stmt, "matricula")
        val _columnIndexOfMotor: Int = getColumnIndexOrThrow(_stmt, "motor")
        val _columnIndexOfKwhNetos: Int = getColumnIndexOrThrow(_stmt, "kwhNetos")
        val _columnIndexOfEmail: Int = getColumnIndexOrThrow(_stmt, "email")
        val _result: CocheElectrico?
        if (_stmt.step()) {
          val _tmpIdCocheElectrico: Int
          _tmpIdCocheElectrico = _stmt.getLong(_columnIndexOfIdCocheElectrico).toInt()
          val _tmpModelo: String
          _tmpModelo = _stmt.getText(_columnIndexOfModelo)
          val _tmpMarca: String
          _tmpMarca = _stmt.getText(_columnIndexOfMarca)
          val _tmpMatricula: String
          _tmpMatricula = _stmt.getText(_columnIndexOfMatricula)
          val _tmpMotor: String
          _tmpMotor = _stmt.getText(_columnIndexOfMotor)
          val _tmpKwhNetos: Double
          _tmpKwhNetos = _stmt.getDouble(_columnIndexOfKwhNetos)
          val _tmpEmail: String
          _tmpEmail = _stmt.getText(_columnIndexOfEmail)
          _result =
              CocheElectrico(_tmpIdCocheElectrico,_tmpModelo,_tmpMarca,_tmpMatricula,_tmpMotor,_tmpKwhNetos,_tmpEmail)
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

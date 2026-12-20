package es.maestre.aplicacioncocheselectricos.`data`.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import es.maestre.aplicacioncocheselectricos.`data`.entity.MapaPuntoCarga
import javax.`annotation`.processing.Generated
import kotlin.Boolean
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
public class MapaPuntoCargaDao_Impl(
  __db: RoomDatabase,
) : MapaPuntoCargaDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfMapaPuntoCarga: EntityInsertAdapter<MapaPuntoCarga>

  private val __deleteAdapterOfMapaPuntoCarga: EntityDeleteOrUpdateAdapter<MapaPuntoCarga>

  private val __updateAdapterOfMapaPuntoCarga: EntityDeleteOrUpdateAdapter<MapaPuntoCarga>
  init {
    this.__db = __db
    this.__insertAdapterOfMapaPuntoCarga = object : EntityInsertAdapter<MapaPuntoCarga>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `MAPA_PUNTO_CARGA` (`idMapaPuntoCarga`,`puntoCarga`,`ubicacion`,`tipoconector`,`gratuito`,`dePago`,`comentario`,`potenciaCarga`,`tipoPuntoCarga`,`tiempoCarga`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: MapaPuntoCarga) {
        statement.bindLong(1, entity.idMapaPuntoCarga.toLong())
        statement.bindText(2, entity.puntoCarga)
        statement.bindText(3, entity.ubicacion)
        statement.bindText(4, entity.tipoconector)
        val _tmp: Int = if (entity.gratuito) 1 else 0
        statement.bindLong(5, _tmp.toLong())
        val _tmp_1: Int = if (entity.dePago) 1 else 0
        statement.bindLong(6, _tmp_1.toLong())
        statement.bindText(7, entity.comentario)
        statement.bindDouble(8, entity.potenciaCarga)
        statement.bindText(9, entity.tipoPuntoCarga)
        statement.bindDouble(10, entity.tiempoCarga)
      }
    }
    this.__deleteAdapterOfMapaPuntoCarga = object : EntityDeleteOrUpdateAdapter<MapaPuntoCarga>() {
      protected override fun createQuery(): String =
          "DELETE FROM `MAPA_PUNTO_CARGA` WHERE `idMapaPuntoCarga` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MapaPuntoCarga) {
        statement.bindLong(1, entity.idMapaPuntoCarga.toLong())
      }
    }
    this.__updateAdapterOfMapaPuntoCarga = object : EntityDeleteOrUpdateAdapter<MapaPuntoCarga>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `MAPA_PUNTO_CARGA` SET `idMapaPuntoCarga` = ?,`puntoCarga` = ?,`ubicacion` = ?,`tipoconector` = ?,`gratuito` = ?,`dePago` = ?,`comentario` = ?,`potenciaCarga` = ?,`tipoPuntoCarga` = ?,`tiempoCarga` = ? WHERE `idMapaPuntoCarga` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MapaPuntoCarga) {
        statement.bindLong(1, entity.idMapaPuntoCarga.toLong())
        statement.bindText(2, entity.puntoCarga)
        statement.bindText(3, entity.ubicacion)
        statement.bindText(4, entity.tipoconector)
        val _tmp: Int = if (entity.gratuito) 1 else 0
        statement.bindLong(5, _tmp.toLong())
        val _tmp_1: Int = if (entity.dePago) 1 else 0
        statement.bindLong(6, _tmp_1.toLong())
        statement.bindText(7, entity.comentario)
        statement.bindDouble(8, entity.potenciaCarga)
        statement.bindText(9, entity.tipoPuntoCarga)
        statement.bindDouble(10, entity.tiempoCarga)
        statement.bindLong(11, entity.idMapaPuntoCarga.toLong())
      }
    }
  }

  public override suspend fun insertar(puntoCarga: MapaPuntoCarga): Long = performSuspending(__db,
      false, true) { _connection ->
    val _result: Long = __insertAdapterOfMapaPuntoCarga.insertAndReturnId(_connection, puntoCarga)
    _result
  }

  public override suspend fun eliminar(puntoCarga: MapaPuntoCarga): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfMapaPuntoCarga.handle(_connection, puntoCarga)
  }

  public override suspend fun modificar(puntoCarga: MapaPuntoCarga): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfMapaPuntoCarga.handle(_connection, puntoCarga)
  }

  public override fun listarTodos(): Flow<List<MapaPuntoCarga>> {
    val _sql: String = "SELECT * FROM MAPA_PUNTO_CARGA"
    return createFlow(__db, false, arrayOf("MAPA_PUNTO_CARGA")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfIdMapaPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "idMapaPuntoCarga")
        val _columnIndexOfPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "puntoCarga")
        val _columnIndexOfUbicacion: Int = getColumnIndexOrThrow(_stmt, "ubicacion")
        val _columnIndexOfTipoconector: Int = getColumnIndexOrThrow(_stmt, "tipoconector")
        val _columnIndexOfGratuito: Int = getColumnIndexOrThrow(_stmt, "gratuito")
        val _columnIndexOfDePago: Int = getColumnIndexOrThrow(_stmt, "dePago")
        val _columnIndexOfComentario: Int = getColumnIndexOrThrow(_stmt, "comentario")
        val _columnIndexOfPotenciaCarga: Int = getColumnIndexOrThrow(_stmt, "potenciaCarga")
        val _columnIndexOfTipoPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "tipoPuntoCarga")
        val _columnIndexOfTiempoCarga: Int = getColumnIndexOrThrow(_stmt, "tiempoCarga")
        val _result: MutableList<MapaPuntoCarga> = mutableListOf()
        while (_stmt.step()) {
          val _item: MapaPuntoCarga
          val _tmpIdMapaPuntoCarga: Int
          _tmpIdMapaPuntoCarga = _stmt.getLong(_columnIndexOfIdMapaPuntoCarga).toInt()
          val _tmpPuntoCarga: String
          _tmpPuntoCarga = _stmt.getText(_columnIndexOfPuntoCarga)
          val _tmpUbicacion: String
          _tmpUbicacion = _stmt.getText(_columnIndexOfUbicacion)
          val _tmpTipoconector: String
          _tmpTipoconector = _stmt.getText(_columnIndexOfTipoconector)
          val _tmpGratuito: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfGratuito).toInt()
          _tmpGratuito = _tmp != 0
          val _tmpDePago: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfDePago).toInt()
          _tmpDePago = _tmp_1 != 0
          val _tmpComentario: String
          _tmpComentario = _stmt.getText(_columnIndexOfComentario)
          val _tmpPotenciaCarga: Double
          _tmpPotenciaCarga = _stmt.getDouble(_columnIndexOfPotenciaCarga)
          val _tmpTipoPuntoCarga: String
          _tmpTipoPuntoCarga = _stmt.getText(_columnIndexOfTipoPuntoCarga)
          val _tmpTiempoCarga: Double
          _tmpTiempoCarga = _stmt.getDouble(_columnIndexOfTiempoCarga)
          _item =
              MapaPuntoCarga(_tmpIdMapaPuntoCarga,_tmpPuntoCarga,_tmpUbicacion,_tmpTipoconector,_tmpGratuito,_tmpDePago,_tmpComentario,_tmpPotenciaCarga,_tmpTipoPuntoCarga,_tmpTiempoCarga)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun buscarPorId(id: Int): MapaPuntoCarga? {
    val _sql: String = "SELECT * FROM MAPA_PUNTO_CARGA WHERE idMapaPuntoCarga=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfIdMapaPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "idMapaPuntoCarga")
        val _columnIndexOfPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "puntoCarga")
        val _columnIndexOfUbicacion: Int = getColumnIndexOrThrow(_stmt, "ubicacion")
        val _columnIndexOfTipoconector: Int = getColumnIndexOrThrow(_stmt, "tipoconector")
        val _columnIndexOfGratuito: Int = getColumnIndexOrThrow(_stmt, "gratuito")
        val _columnIndexOfDePago: Int = getColumnIndexOrThrow(_stmt, "dePago")
        val _columnIndexOfComentario: Int = getColumnIndexOrThrow(_stmt, "comentario")
        val _columnIndexOfPotenciaCarga: Int = getColumnIndexOrThrow(_stmt, "potenciaCarga")
        val _columnIndexOfTipoPuntoCarga: Int = getColumnIndexOrThrow(_stmt, "tipoPuntoCarga")
        val _columnIndexOfTiempoCarga: Int = getColumnIndexOrThrow(_stmt, "tiempoCarga")
        val _result: MapaPuntoCarga?
        if (_stmt.step()) {
          val _tmpIdMapaPuntoCarga: Int
          _tmpIdMapaPuntoCarga = _stmt.getLong(_columnIndexOfIdMapaPuntoCarga).toInt()
          val _tmpPuntoCarga: String
          _tmpPuntoCarga = _stmt.getText(_columnIndexOfPuntoCarga)
          val _tmpUbicacion: String
          _tmpUbicacion = _stmt.getText(_columnIndexOfUbicacion)
          val _tmpTipoconector: String
          _tmpTipoconector = _stmt.getText(_columnIndexOfTipoconector)
          val _tmpGratuito: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfGratuito).toInt()
          _tmpGratuito = _tmp != 0
          val _tmpDePago: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfDePago).toInt()
          _tmpDePago = _tmp_1 != 0
          val _tmpComentario: String
          _tmpComentario = _stmt.getText(_columnIndexOfComentario)
          val _tmpPotenciaCarga: Double
          _tmpPotenciaCarga = _stmt.getDouble(_columnIndexOfPotenciaCarga)
          val _tmpTipoPuntoCarga: String
          _tmpTipoPuntoCarga = _stmt.getText(_columnIndexOfTipoPuntoCarga)
          val _tmpTiempoCarga: Double
          _tmpTiempoCarga = _stmt.getDouble(_columnIndexOfTiempoCarga)
          _result =
              MapaPuntoCarga(_tmpIdMapaPuntoCarga,_tmpPuntoCarga,_tmpUbicacion,_tmpTipoconector,_tmpGratuito,_tmpDePago,_tmpComentario,_tmpPotenciaCarga,_tmpTipoPuntoCarga,_tmpTiempoCarga)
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

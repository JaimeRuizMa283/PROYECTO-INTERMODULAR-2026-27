package es.maestre.aplicacioncocheselectricos.`data`.database

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import es.maestre.aplicacioncocheselectricos.`data`.dao.BateriaDao
import es.maestre.aplicacioncocheselectricos.`data`.dao.BateriaDao_Impl
import es.maestre.aplicacioncocheselectricos.`data`.dao.CalculadoraDao
import es.maestre.aplicacioncocheselectricos.`data`.dao.CalculadoraDao_Impl
import es.maestre.aplicacioncocheselectricos.`data`.dao.CocheElectricoDao
import es.maestre.aplicacioncocheselectricos.`data`.dao.CocheElectricoDao_Impl
import es.maestre.aplicacioncocheselectricos.`data`.dao.MapaPuntoCargaDao
import es.maestre.aplicacioncocheselectricos.`data`.dao.MapaPuntoCargaDao_Impl
import es.maestre.aplicacioncocheselectricos.`data`.dao.PotenciaDao
import es.maestre.aplicacioncocheselectricos.`data`.dao.PotenciaDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _cocheElectricoDao: Lazy<CocheElectricoDao> = lazy {
    CocheElectricoDao_Impl(this)
  }

  private val _potenciaDao: Lazy<PotenciaDao> = lazy {
    PotenciaDao_Impl(this)
  }

  private val _mapaPuntoCargaDao: Lazy<MapaPuntoCargaDao> = lazy {
    MapaPuntoCargaDao_Impl(this)
  }

  private val _bateriaDao: Lazy<BateriaDao> = lazy {
    BateriaDao_Impl(this)
  }

  private val _calculadoraDao: Lazy<CalculadoraDao> = lazy {
    CalculadoraDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "5b295b98b86b38258d1037286ecd56f7", "9735f8ceb07dc7c340544d57aa00fa97") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `COCHE_ELECTRICO` (`idCocheElectrico` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `modelo` TEXT NOT NULL, `marca` TEXT NOT NULL, `matricula` TEXT NOT NULL, `motor` TEXT NOT NULL, `kwhNetos` REAL NOT NULL, `email` TEXT NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `POTENCIA` (`idPotencia` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `precio` REAL NOT NULL, `autonomia` REAL NOT NULL, `distancia` REAL NOT NULL, `consumo_recorrido` REAL NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `MAPA_PUNTO_CARGA` (`idMapaPuntoCarga` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `puntoCarga` TEXT NOT NULL, `ubicacion` TEXT NOT NULL, `tipoconector` TEXT NOT NULL, `gratuito` INTEGER NOT NULL, `dePago` INTEGER NOT NULL, `comentario` TEXT NOT NULL, `potenciaCarga` REAL NOT NULL, `tipoPuntoCarga` TEXT NOT NULL, `tiempoCarga` REAL NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `BATERIA` (`idBateria` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `capacidad` REAL NOT NULL, `consumo` REAL NOT NULL, `porcentajeInicial` REAL NOT NULL, `porcentajeFinal` REAL NOT NULL, `idPotencia` INTEGER NOT NULL, FOREIGN KEY(`idPotencia`) REFERENCES `POTENCIA`(`idPotencia`) ON UPDATE NO ACTION ON DELETE NO ACTION )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_BATERIA_idPotencia` ON `BATERIA` (`idPotencia`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `CALCULADORA` (`idCalculadora` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `carga` REAL NOT NULL, `tiempoCarga` REAL NOT NULL, `idMapaPuntoCarga` INTEGER NOT NULL, `idBateria` INTEGER NOT NULL, `idCocheElectrico` INTEGER NOT NULL, FOREIGN KEY(`idMapaPuntoCarga`) REFERENCES `MAPA_PUNTO_CARGA`(`idMapaPuntoCarga`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`idBateria`) REFERENCES `BATERIA`(`idBateria`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`idCocheElectrico`) REFERENCES `COCHE_ELECTRICO`(`idCocheElectrico`) ON UPDATE NO ACTION ON DELETE NO ACTION )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_CALCULADORA_idMapaPuntoCarga` ON `CALCULADORA` (`idMapaPuntoCarga`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_CALCULADORA_idBateria` ON `CALCULADORA` (`idBateria`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_CALCULADORA_idCocheElectrico` ON `CALCULADORA` (`idCocheElectrico`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5b295b98b86b38258d1037286ecd56f7')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `COCHE_ELECTRICO`")
        connection.execSQL("DROP TABLE IF EXISTS `POTENCIA`")
        connection.execSQL("DROP TABLE IF EXISTS `MAPA_PUNTO_CARGA`")
        connection.execSQL("DROP TABLE IF EXISTS `BATERIA`")
        connection.execSQL("DROP TABLE IF EXISTS `CALCULADORA`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsCOCHEELECTRICO: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCOCHEELECTRICO.put("idCocheElectrico", TableInfo.Column("idCocheElectrico",
            "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("modelo", TableInfo.Column("modelo", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("marca", TableInfo.Column("marca", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("matricula", TableInfo.Column("matricula", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("motor", TableInfo.Column("motor", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("kwhNetos", TableInfo.Column("kwhNetos", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCOCHEELECTRICO.put("email", TableInfo.Column("email", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCOCHEELECTRICO: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesCOCHEELECTRICO: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoCOCHEELECTRICO: TableInfo = TableInfo("COCHE_ELECTRICO", _columnsCOCHEELECTRICO,
            _foreignKeysCOCHEELECTRICO, _indicesCOCHEELECTRICO)
        val _existingCOCHEELECTRICO: TableInfo = read(connection, "COCHE_ELECTRICO")
        if (!_infoCOCHEELECTRICO.equals(_existingCOCHEELECTRICO)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |COCHE_ELECTRICO(es.maestre.aplicacioncocheselectricos.data.entity.CocheElectrico).
              | Expected:
              |""".trimMargin() + _infoCOCHEELECTRICO + """
              |
              | Found:
              |""".trimMargin() + _existingCOCHEELECTRICO)
        }
        val _columnsPOTENCIA: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPOTENCIA.put("idPotencia", TableInfo.Column("idPotencia", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPOTENCIA.put("precio", TableInfo.Column("precio", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPOTENCIA.put("autonomia", TableInfo.Column("autonomia", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPOTENCIA.put("distancia", TableInfo.Column("distancia", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsPOTENCIA.put("consumo_recorrido", TableInfo.Column("consumo_recorrido", "REAL",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPOTENCIA: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPOTENCIA: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPOTENCIA: TableInfo = TableInfo("POTENCIA", _columnsPOTENCIA, _foreignKeysPOTENCIA,
            _indicesPOTENCIA)
        val _existingPOTENCIA: TableInfo = read(connection, "POTENCIA")
        if (!_infoPOTENCIA.equals(_existingPOTENCIA)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |POTENCIA(es.maestre.aplicacioncocheselectricos.data.entity.Potencia).
              | Expected:
              |""".trimMargin() + _infoPOTENCIA + """
              |
              | Found:
              |""".trimMargin() + _existingPOTENCIA)
        }
        val _columnsMAPAPUNTOCARGA: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsMAPAPUNTOCARGA.put("idMapaPuntoCarga", TableInfo.Column("idMapaPuntoCarga",
            "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("puntoCarga", TableInfo.Column("puntoCarga", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("ubicacion", TableInfo.Column("ubicacion", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("tipoconector", TableInfo.Column("tipoconector", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("gratuito", TableInfo.Column("gratuito", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("dePago", TableInfo.Column("dePago", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("comentario", TableInfo.Column("comentario", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("potenciaCarga", TableInfo.Column("potenciaCarga", "REAL", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("tipoPuntoCarga", TableInfo.Column("tipoPuntoCarga", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMAPAPUNTOCARGA.put("tiempoCarga", TableInfo.Column("tiempoCarga", "REAL", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysMAPAPUNTOCARGA: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesMAPAPUNTOCARGA: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoMAPAPUNTOCARGA: TableInfo = TableInfo("MAPA_PUNTO_CARGA", _columnsMAPAPUNTOCARGA,
            _foreignKeysMAPAPUNTOCARGA, _indicesMAPAPUNTOCARGA)
        val _existingMAPAPUNTOCARGA: TableInfo = read(connection, "MAPA_PUNTO_CARGA")
        if (!_infoMAPAPUNTOCARGA.equals(_existingMAPAPUNTOCARGA)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |MAPA_PUNTO_CARGA(es.maestre.aplicacioncocheselectricos.data.entity.MapaPuntoCarga).
              | Expected:
              |""".trimMargin() + _infoMAPAPUNTOCARGA + """
              |
              | Found:
              |""".trimMargin() + _existingMAPAPUNTOCARGA)
        }
        val _columnsBATERIA: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsBATERIA.put("idBateria", TableInfo.Column("idBateria", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBATERIA.put("capacidad", TableInfo.Column("capacidad", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBATERIA.put("consumo", TableInfo.Column("consumo", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBATERIA.put("porcentajeInicial", TableInfo.Column("porcentajeInicial", "REAL", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBATERIA.put("porcentajeFinal", TableInfo.Column("porcentajeFinal", "REAL", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBATERIA.put("idPotencia", TableInfo.Column("idPotencia", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysBATERIA: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysBATERIA.add(TableInfo.ForeignKey("POTENCIA", "NO ACTION", "NO ACTION",
            listOf("idPotencia"), listOf("idPotencia")))
        val _indicesBATERIA: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesBATERIA.add(TableInfo.Index("index_BATERIA_idPotencia", false, listOf("idPotencia"),
            listOf("ASC")))
        val _infoBATERIA: TableInfo = TableInfo("BATERIA", _columnsBATERIA, _foreignKeysBATERIA,
            _indicesBATERIA)
        val _existingBATERIA: TableInfo = read(connection, "BATERIA")
        if (!_infoBATERIA.equals(_existingBATERIA)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |BATERIA(es.maestre.aplicacioncocheselectricos.data.entity.Bateria).
              | Expected:
              |""".trimMargin() + _infoBATERIA + """
              |
              | Found:
              |""".trimMargin() + _existingBATERIA)
        }
        val _columnsCALCULADORA: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCALCULADORA.put("idCalculadora", TableInfo.Column("idCalculadora", "INTEGER", true,
            1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCALCULADORA.put("carga", TableInfo.Column("carga", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCALCULADORA.put("tiempoCarga", TableInfo.Column("tiempoCarga", "REAL", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCALCULADORA.put("idMapaPuntoCarga", TableInfo.Column("idMapaPuntoCarga", "INTEGER",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCALCULADORA.put("idBateria", TableInfo.Column("idBateria", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCALCULADORA.put("idCocheElectrico", TableInfo.Column("idCocheElectrico", "INTEGER",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCALCULADORA: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysCALCULADORA.add(TableInfo.ForeignKey("MAPA_PUNTO_CARGA", "NO ACTION",
            "NO ACTION", listOf("idMapaPuntoCarga"), listOf("idMapaPuntoCarga")))
        _foreignKeysCALCULADORA.add(TableInfo.ForeignKey("BATERIA", "NO ACTION", "NO ACTION",
            listOf("idBateria"), listOf("idBateria")))
        _foreignKeysCALCULADORA.add(TableInfo.ForeignKey("COCHE_ELECTRICO", "NO ACTION",
            "NO ACTION", listOf("idCocheElectrico"), listOf("idCocheElectrico")))
        val _indicesCALCULADORA: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesCALCULADORA.add(TableInfo.Index("index_CALCULADORA_idMapaPuntoCarga", false,
            listOf("idMapaPuntoCarga"), listOf("ASC")))
        _indicesCALCULADORA.add(TableInfo.Index("index_CALCULADORA_idBateria", false,
            listOf("idBateria"), listOf("ASC")))
        _indicesCALCULADORA.add(TableInfo.Index("index_CALCULADORA_idCocheElectrico", false,
            listOf("idCocheElectrico"), listOf("ASC")))
        val _infoCALCULADORA: TableInfo = TableInfo("CALCULADORA", _columnsCALCULADORA,
            _foreignKeysCALCULADORA, _indicesCALCULADORA)
        val _existingCALCULADORA: TableInfo = read(connection, "CALCULADORA")
        if (!_infoCALCULADORA.equals(_existingCALCULADORA)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |CALCULADORA(es.maestre.aplicacioncocheselectricos.data.entity.Calculadora).
              | Expected:
              |""".trimMargin() + _infoCALCULADORA + """
              |
              | Found:
              |""".trimMargin() + _existingCALCULADORA)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "COCHE_ELECTRICO", "POTENCIA",
        "MAPA_PUNTO_CARGA", "BATERIA", "CALCULADORA")
  }

  public override fun clearAllTables() {
    super.performClear(true, "COCHE_ELECTRICO", "POTENCIA", "CALCULADORA", "MAPA_PUNTO_CARGA",
        "BATERIA")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(CocheElectricoDao::class, CocheElectricoDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(PotenciaDao::class, PotenciaDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(MapaPuntoCargaDao::class, MapaPuntoCargaDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(BateriaDao::class, BateriaDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(CalculadoraDao::class, CalculadoraDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun cocheElectricoDao(): CocheElectricoDao = _cocheElectricoDao.value

  public override fun potenciaDao(): PotenciaDao = _potenciaDao.value

  public override fun mapaPuntoCargaDao(): MapaPuntoCargaDao = _mapaPuntoCargaDao.value

  public override fun bateriaDao(): BateriaDao = _bateriaDao.value

  public override fun calculadoraDao(): CalculadoraDao = _calculadoraDao.value
}

package com.eji1406.ftpserver.data

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import kotlinx.coroutines.flow.Flow

enum class FtpLogType {
    SESSION,     // connect / disconnect
    AUTH,        // login success / fail
    UPLOAD,      // STOR, STOU
    DOWNLOAD,    // RETR (includes "open file")
    APPEND,      // APPE — file modified in place
    DELETE,      // DELE
    RENAME,      // RNFR+RNTO, same directory
    MOVE,        // RNFR+RNTO, different directory
    MKDIR,       // MKD
    RMDIR,       // RMD
    CHANGE_DIR,  // CWD, CDUP
    ERROR
}

@Entity(tableName = "ftp_log")
data class FtpLogEvent(
    val type: FtpLogType,
    val message: String,
    val clientIp: String? = null,
    val isBegin: Boolean? = null,
    val fileName: String? = null,
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampMs: Long = System.currentTimeMillis(),
)

@Dao
interface FtpLogDao {
    @Query("SELECT * FROM ftp_log ORDER BY timestampMs DESC")
    fun getAllPaged(): PagingSource<Int, FtpLogEvent>

    @Insert
    suspend fun insert(event: FtpLogEvent)

    @Query("DELETE FROM ftp_log WHERE timestampMs < :beforeMs")
    suspend fun deleteBefore(beforeMs: Long)
}

@Database(entities = [FtpLogEvent::class], version = 1)
@TypeConverters(FtpConverters::class)
abstract class FtpDatabase : RoomDatabase() {
    abstract fun logDao(): FtpLogDao
}

class FtpConverters {
    @TypeConverter
    fun fromLogType(value: FtpLogType): String = value.name

    @TypeConverter
    fun toLogType(value: String): FtpLogType = FtpLogType.valueOf(value)
}
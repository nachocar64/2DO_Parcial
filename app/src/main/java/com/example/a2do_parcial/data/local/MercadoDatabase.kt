package com.example.a2do_parcial.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ProductoEntity::class, TipoCambioEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class MercadoDatabase : RoomDatabase() {
    abstract fun productoDao(): ProductoDao
    abstract fun tipoCambioDao(): TipoCambioDao

    companion object {
        @Volatile
        private var instancia: MercadoDatabase? = null

        fun obtener(context: Context): MercadoDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext,
                MercadoDatabase::class.java,
                "mercado.db",
            ).build().also { instancia = it }
        }
    }
}

package com.example.a2do_parcial.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TipoCambioDao {
    @Query("SELECT * FROM tipos_cambio ORDER BY monedaDestino ASC")
    fun observarTodos(): Flow<List<TipoCambioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(tiposCambio: List<TipoCambioEntity>): Unit

    @Query("DELETE FROM tipos_cambio")
    suspend fun eliminarTodos(): Unit

    @Transaction
    suspend fun reemplazarTodos(tiposCambio: List<TipoCambioEntity>): Unit {
        eliminarTodos()
        insertarTodos(tiposCambio)
    }
}

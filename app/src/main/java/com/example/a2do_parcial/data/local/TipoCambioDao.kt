package com.example.a2do_parcial.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TipoCambioDao {
    @Query("SELECT * FROM TIPOS_CAMBIO")
    fun observarTodos(): Flow<List<TipoCambioEntity>>

    @Insert
    suspend fun insertarTodos(tiposCambio: List<TipoCambioEntity>): Unit

    @Query("DELETE FROM TIPOS_CAMBIO")
    suspend fun eliminarTodos(): Unit

    @Transaction
    suspend fun reemplazarTodos(tiposCambio: List<TipoCambioEntity>): Unit {
        eliminarTodos()
        insertarTodos(tiposCambio)
    }
}

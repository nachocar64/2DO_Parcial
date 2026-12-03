package com.example.a2do_parcial.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {
    @Query("SELECT * FROM productos ORDER BY id ASC")
    fun observarTodos(): Flow<List<ProductoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(productos: List<ProductoEntity>): Unit

    @Query("DELETE FROM productos")
    suspend fun eliminarTodos(): Unit

    @Transaction
    suspend fun reemplazarTodos(productos: List<ProductoEntity>): Unit {
        eliminarTodos()
        insertarTodos(productos)
    }
}

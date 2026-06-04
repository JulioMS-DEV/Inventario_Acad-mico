package ni.edu.uam.inventarioacademico.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PrestamoDao {
    @Transaction
    @Query("SELECT * FROM prestamos ORDER BY fechaPrestamo DESC")
    fun getHistorialPrestamos(): Flow<List<EquipoConPrestamo>>

    @Transaction
    @Query("SELECT * FROM prestamos WHERE fechaDevolucion IS NULL ORDER BY fechaPrestamo DESC")
    fun getPrestamosActivos(): Flow<List<EquipoConPrestamo>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(prestamo: Prestamo)

    @Update
    fun update(prestamo: Prestamo)

    @Query("SELECT * FROM prestamos WHERE id = :id")
    fun getPrestamoById(id: Int): Prestamo?
}

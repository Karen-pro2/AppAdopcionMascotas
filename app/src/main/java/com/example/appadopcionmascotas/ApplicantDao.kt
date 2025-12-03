package com.example.appadopcionmascotas

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
// metodos que se pueden realizar en la tabla de solicitud
@Dao
interface ApplicantDao {

    // Usamos Flow para que la UI se actualice automaticamente cuando cambien los datos
    @Query("SELECT * FROM applicants_table ORDER BY applicantId DESC")
    fun getAllApplicants(): Flow<List<AdoptionApplicant>>

    // agregar
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplicant(applicant: AdoptionApplicant)

    // eliminar
    @Delete
    suspend fun deleteApplicant(applicant: AdoptionApplicant)

    // modificar, actualiza a un solicitante
    @Update
    suspend fun updateApplicant(applicant: AdoptionApplicant)

    // obtener informacion por id
    @Query("SELECT * FROM applicants_table WHERE applicantId = :applicantId")
    fun getApplicantById(applicantId: Int): Flow<AdoptionApplicant>
}
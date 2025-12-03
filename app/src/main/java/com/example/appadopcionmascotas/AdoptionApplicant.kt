package com.example.appadopcionmascotas
import androidx.room.Entity
import androidx.room.PrimaryKey
//  estructura de la base de datos y las propiedades de los datos que se guardaran
@Entity(tableName = "applicants_table")
data class AdoptionApplicant(

    @PrimaryKey(autoGenerate = true)
    val applicantId: Int? = null,

    // campos del formulario
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val motivation: String
)
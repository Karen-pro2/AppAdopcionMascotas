package com.example.appadopcionmascotas

import androidx.room.Database
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Room
//para crear y gestionar la BD
@Database(entities = [AdoptionApplicant::class], version = 1, exportSchema = false)
abstract class ApplicantDatabase : RoomDatabase() {

    // definir la funcion para acceder al DAO
    abstract fun applicantDao(): ApplicantDao

    companion object {
        @Volatile
        private var INSTANCE: ApplicantDatabase? = null

        // asegura que solo exista una instancia de la BD
        fun getDatabase(context: Context): ApplicantDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ApplicantDatabase::class.java,
                    "applicant_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
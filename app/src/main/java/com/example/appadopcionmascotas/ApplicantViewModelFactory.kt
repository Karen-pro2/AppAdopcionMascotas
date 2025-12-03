package com.example.appadopcionmascotas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import java.lang.IllegalArgumentException
// esta clase garantiza que el view model siempre tenga conexion con la BD
class ApplicantViewModelFactory(private val dao: ApplicantDao) : ViewModelProvider.Factory {

    // se sobreescribe la función para crear una instancia del ViewModel
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ApplicantViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ApplicantViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
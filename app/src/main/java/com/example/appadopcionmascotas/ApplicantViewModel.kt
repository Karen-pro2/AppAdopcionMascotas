package com.example.appadopcionmascotas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
//la conexion de la UI con la BD
// El ViewModel necesita acceso al DAO para interactuar con la BD
class ApplicantViewModel(private val dao: ApplicantDao) : ViewModel() {

    val allApplicants: Flow<List<AdoptionApplicant>> = dao.getAllApplicants()

    fun insertApplicant(applicant: AdoptionApplicant) {
        viewModelScope.launch {
            dao.insertApplicant(applicant)
        }
    }

    fun deleteApplicant(applicant: AdoptionApplicant) {
        viewModelScope.launch {
            dao.deleteApplicant(applicant)
        }
    }

    fun updateApplicant(applicant: AdoptionApplicant) {
        viewModelScope.launch {
            dao.updateApplicant(applicant)
        }
    }

    fun getApplicant(applicantId: Int): Flow<AdoptionApplicant> {
        return dao.getApplicantById(applicantId)
    }
}
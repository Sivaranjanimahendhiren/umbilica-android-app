package com.example.umbilica.data.repository

object RepositoryProvider {
    val repository: UmbilicaRepository by lazy {
        UmbilicaRepositoryImpl()
    }
}

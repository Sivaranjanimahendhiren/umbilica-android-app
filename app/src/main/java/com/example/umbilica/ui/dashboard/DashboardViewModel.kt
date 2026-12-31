package com.example.umbilica.ui.dashboard

import androidx.lifecycle.ViewModel
import com.example.umbilica.data.model.BabyProfile
import com.example.umbilica.data.model.DashboardStory
import com.example.umbilica.data.model.MaternalProfile
import com.example.umbilica.data.model.MotherBabyDigitalTwin
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.data.repository.UmbilicaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DashboardViewModel(
    private val repository: UmbilicaRepository = RepositoryProvider.repository
) : ViewModel() {

    val maternalProfile: StateFlow<MaternalProfile> = repository.maternalProfile
    val babyProfile: StateFlow<BabyProfile> = repository.babyProfile
    val digitalTwin: StateFlow<MotherBabyDigitalTwin> = repository.digitalTwin
    val dashboardStories: StateFlow<List<DashboardStory>> = repository.dashboardStories

    private val _selectedStory = MutableStateFlow<DashboardStory?>(null)
    val selectedStory: StateFlow<DashboardStory?> = _selectedStory.asStateFlow()

    private val _isBabyModalVisible = MutableStateFlow(false)
    val isBabyModalVisible: StateFlow<Boolean> = _isBabyModalVisible.asStateFlow()

    fun adjustGestationalDays(deltaDays: Int) {
        repository.adjustGestationalDays(deltaDays)
    }

    fun selectStory(story: DashboardStory?) {
        _selectedStory.value = story
    }

    fun setBabyModalVisible(visible: Boolean) {
        _isBabyModalVisible.value = visible
    }
}

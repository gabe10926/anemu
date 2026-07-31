// ISU - Integrated System UI
// ControllersViewModel.kt: Exposes controller state and slot mapping mutations to settings UI
// Depends on: ControllerManager

package com.isu.isu.viewmodel

import androidx.lifecycle.ViewModel
import com.isu.controller.ControllerInfo
import com.isu.controller.ControllerManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ControllersViewModel @Inject constructor(
    private val controllerManager: ControllerManager
) : ViewModel() {

    val connectedControllers: StateFlow<List<ControllerInfo>> = controllerManager.connectedControllers

    fun setSlotMapping(controllerId: Int, slot: Int) {
        controllerManager.setSlotMapping(controllerId, slot)
    }
}

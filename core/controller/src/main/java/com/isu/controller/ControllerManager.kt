// ISU - Integrated System UI
// ControllerManager.kt: Listens for input device changes, identifies gamepads/joysticks, and exposes them as StateFlow
// Depends on: ControllerInfo, ConnectionType, Android InputManager

package com.isu.controller

import android.content.Context
import android.hardware.input.InputDeviceCompat
import android.hardware.input.InputManager
import android.view.InputDevice
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ControllerManager @Inject constructor(
    @ApplicationContext private val context: Context
) : InputManager.InputDeviceListener {

    private val inputManager = context.getSystemService(Context.INPUT_SERVICE) as InputManager
    private val _connectedControllers = MutableStateFlow<List<ControllerInfo>>(emptyList())
    val connectedControllers: StateFlow<List<ControllerInfo>> = _connectedControllers.asStateFlow()

    private val _controllerMappings = MutableStateFlow<List<ControllerMapping>>(emptyList())
    val controllerMappings: StateFlow<List<ControllerMapping>> = _controllerMappings.asStateFlow()

    init {
        inputManager.registerInputDeviceListener(this, null)
        refreshControllers()
    }

    override fun onInputDeviceAdded(deviceId: Int) {
        refreshControllers()
    }

    override fun onInputDeviceRemoved(deviceId: Int) {
        refreshControllers()
    }

    override fun onInputDeviceChanged(deviceId: Int) {
        refreshControllers()
    }

    // Enumerates all input devices and keeps only gamepad/joystick/dpad sources
    fun refreshControllers() {
        val deviceIds = inputManager.inputDeviceIds
        val controllers = deviceIds.mapNotNull { deviceId ->
            val device = inputManager.getInputDevice(deviceId) ?: return@mapNotNull null
            if (isController(device)) {
                ControllerInfo(
                    id = deviceId,
                    name = device.name,
                    slot = deviceId % 4,
                    isConnected = true,
                    vendorId = device.vendorId,
                    productId = device.productId,
                    deviceId = device.descriptor,
                    connectionType = detectConnectionType(device)
                )
            } else null
        }
        _connectedControllers.value = controllers
    }

    fun getControllerForSlot(slot: Int): ControllerInfo? {
        return _connectedControllers.value.find { it.slot == slot }
    }

    fun setSlotMapping(controllerId: Int, slot: Int) {
        val current = _controllerMappings.value.toMutableList()
        current.removeAll { it.controllerId == controllerId }
        current.add(ControllerMapping(controllerId = controllerId, gameSlot = slot))
        _controllerMappings.value = current
    }

    fun getControllerCount(): Int = _connectedControllers.value.size

    // Checks if the device has gamepad, joystick, or D-pad input sources
    private fun isController(device: InputDevice): Boolean {
        return device.sources and InputDevice.SOURCE_GAMEPAD == InputDevice.SOURCE_GAMEPAD ||
                device.sources and InputDevice.SOURCE_JOYSTICK == InputDevice.SOURCE_JOYSTICK ||
                device.sources and InputDevice.SOURCE_DPAD == InputDevice.SOURCE_DPAD
    }

    // Heuristic: virtual devices are emulated, Bluetooth if name contains "bluetooth", otherwise USB
    private fun detectConnectionType(device: InputDevice): ConnectionType {
        return when {
            device.isVirtual -> ConnectionType.VIRTUAL
            device.name?.contains("bluetooth", ignoreCase = true) == true -> ConnectionType.BLUETOOTH
            else -> ConnectionType.USB
        }
    }

    fun destroy() {
        inputManager.unregisterInputDeviceListener(this)
    }
}

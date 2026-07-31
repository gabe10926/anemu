// ISU - Integrated System UI
// ControllerInfo.kt: Data classes for physical/virtual controller representation and slot mapping
// Depends on: (standalone model)

package com.isu.controller

data class ControllerInfo(
    val id: Int,
    val name: String,
    val slot: Int = 0,
    val isConnected: Boolean = false,
    val vendorId: Int = 0,
    val productId: Int = 0,
    val deviceId: String = "",
    val connectionType: ConnectionType = ConnectionType.UNKNOWN
)

enum class ConnectionType {
    BLUETOOTH,
    USB,
    VIRTUAL,
    UNKNOWN
}

data class ControllerMapping(
    val controllerId: Int,
    val gameSlot: Int,
    val buttonMappings: Map<String, String> = emptyMap()
)

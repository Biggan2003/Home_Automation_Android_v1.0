package com.example.homeautomation

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.appcompat.widget.SwitchCompat
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference

    // Living Room Devices
    private lateinit var switchLight: SwitchCompat
    private lateinit var switchTV: SwitchCompat
    private lateinit var switchFan: SwitchCompat
    private lateinit var switchAC: SwitchCompat

    // Kitchen Devices
    private lateinit var switchFridge: SwitchCompat
    private lateinit var switchCooker: SwitchCompat
    private lateinit var switchHeater: SwitchCompat

    // Outdoor Devices
    private lateinit var switchBalcony: SwitchCompat
    private lateinit var switchTube: SwitchCompat
    private lateinit var switchDoor: SwitchCompat

    // Status and Power
    private lateinit var tvStatus: TextView
    private lateinit var tvPower: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("HomeAutomation", "Enhanced app started")

        // Initialize all views
        initializeViews()

        // Initialize Firebase
        database = FirebaseDatabase.getInstance().reference

        // Setup click listeners for all devices
        setupAllListeners()

        // Listen for real-time updates from Firebase
        setupFirebaseListeners()

        tvStatus.text = "🟢 Smart Home Connected"
        updatePowerConsumption()
    }

    private fun initializeViews() {
        // Living Room
        switchLight = findViewById(R.id.switch_light)
        switchTV = findViewById(R.id.switch_tv)
        switchFan = findViewById(R.id.switch_fan)
        switchAC = findViewById(R.id.switch_ac)

        // Kitchen
        switchFridge = findViewById(R.id.switch_fridge)
        switchCooker = findViewById(R.id.switch_cooker)
        switchHeater = findViewById(R.id.switch_heater)

        // Outdoor
        switchBalcony = findViewById(R.id.switch_balcony)
        switchTube = findViewById(R.id.switch_tube)
        switchDoor = findViewById(R.id.switch_door)

        // Status
        tvStatus = findViewById(R.id.tv_status)
        tvPower = findViewById(R.id.tv_power)
    }

    private fun setupAllListeners() {
        // Living Room
        switchLight.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("living_room_light", isChecked)
        }
        switchTV.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("living_room_tv", isChecked)
        }
        switchFan.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("living_room_fan", isChecked)
        }
        switchAC.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("living_room_ac", isChecked)
        }

        // Kitchen
        switchFridge.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("kitchen_fridge", isChecked)
        }
        switchCooker.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("kitchen_cooker", isChecked)
        }
        switchHeater.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("kitchen_heater", isChecked)
        }

        // Outdoor
        switchBalcony.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("outdoor_balcony", isChecked)
        }
        switchTube.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("outdoor_tube", isChecked)
        }
        switchDoor.setOnCheckedChangeListener { _, isChecked ->
            updateDeviceStatus("outdoor_door", isChecked)
        }
    }

    private fun updateDeviceStatus(deviceName: String, isOn: Boolean) {
        database.child("devices").child(deviceName).setValue(isOn)
            .addOnSuccessListener {
                val status = if (isOn) "ON" else "OFF"
                val friendlyName = deviceName.replace("_", " ").replaceFirstChar { it.uppercase() }
                tvStatus.text = "✅ $friendlyName: $status"
                updatePowerConsumption()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to update $deviceName", Toast.LENGTH_SHORT).show()
            }
    }

    private fun setupFirebaseListeners() {
        val devices = listOf(
            "living_room_light", "living_room_tv", "living_room_fan", "living_room_ac",
            "kitchen_fridge", "kitchen_cooker", "kitchen_heater",
            "outdoor_balcony", "outdoor_tube", "outdoor_door"
        )

        devices.forEach { deviceName ->
            database.child("devices").child(deviceName)
                .addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val isOn = snapshot.getValue(Boolean::class.java) ?: false
                        updateSwitchState(deviceName, isOn)
                        updatePowerConsumption()
                    }

                    override fun onCancelled(error: DatabaseError) {
                        tvStatus.text = "🔴 Connection error"
                    }
                })
        }
    }

    private fun updateSwitchState(deviceName: String, isOn: Boolean) {
        // Remove listener temporarily to avoid loop
        when (deviceName) {
            "living_room_light" -> {
                switchLight.setOnCheckedChangeListener(null)
                switchLight.isChecked = isOn
                switchLight.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("living_room_light", isChecked)
                }
            }
            "living_room_tv" -> {
                switchTV.setOnCheckedChangeListener(null)
                switchTV.isChecked = isOn
                switchTV.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("living_room_tv", isChecked)
                }
            }
            "living_room_fan" -> {
                switchFan.setOnCheckedChangeListener(null)
                switchFan.isChecked = isOn
                switchFan.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("living_room_fan", isChecked)
                }
            }
            "living_room_ac" -> {
                switchAC.setOnCheckedChangeListener(null)
                switchAC.isChecked = isOn
                switchAC.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("living_room_ac", isChecked)
                }
            }
            "kitchen_fridge" -> {
                switchFridge.setOnCheckedChangeListener(null)
                switchFridge.isChecked = isOn
                switchFridge.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("kitchen_fridge", isChecked)
                }
            }
            "kitchen_cooker" -> {
                switchCooker.setOnCheckedChangeListener(null)
                switchCooker.isChecked = isOn
                switchCooker.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("kitchen_cooker", isChecked)
                }
            }
            "kitchen_heater" -> {
                switchHeater.setOnCheckedChangeListener(null)
                switchHeater.isChecked = isOn
                switchHeater.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("kitchen_heater", isChecked)
                }
            }
            "outdoor_balcony" -> {
                switchBalcony.setOnCheckedChangeListener(null)
                switchBalcony.isChecked = isOn
                switchBalcony.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("outdoor_balcony", isChecked)
                }
            }
            "outdoor_tube" -> {
                switchTube.setOnCheckedChangeListener(null)
                switchTube.isChecked = isOn
                switchTube.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("outdoor_tube", isChecked)
                }
            }
            "outdoor_door" -> {
                switchDoor.setOnCheckedChangeListener(null)
                switchDoor.isChecked = isOn
                switchDoor.setOnCheckedChangeListener { _, isChecked ->
                    updateDeviceStatus("outdoor_door", isChecked)
                }
            }
        }
    }

    private fun updatePowerConsumption() {
        val powerMap = mapOf(
            "living_room_light" to 50,
            "living_room_tv" to 150,
            "living_room_fan" to 75,
            "living_room_ac" to 1500,
            "kitchen_fridge" to 200,
            "kitchen_cooker" to 1200,
            "kitchen_heater" to 800,
            "outdoor_balcony" to 40,
            "outdoor_tube" to 60,
            "outdoor_door" to 25
        )

        var totalPower = 0

        // Check each device and add power if ON
        powerMap.forEach { (deviceName, power) ->
            when (deviceName) {
                "living_room_light" -> if (switchLight.isChecked) totalPower += power
                "living_room_tv" -> if (switchTV.isChecked) totalPower += power
                "living_room_fan" -> if (switchFan.isChecked) totalPower += power
                "living_room_ac" -> if (switchAC.isChecked) totalPower += power
                "kitchen_fridge" -> if (switchFridge.isChecked) totalPower += power
                "kitchen_cooker" -> if (switchCooker.isChecked) totalPower += power
                "kitchen_heater" -> if (switchHeater.isChecked) totalPower += power
                "outdoor_balcony" -> if (switchBalcony.isChecked) totalPower += power
                "outdoor_tube" -> if (switchTube.isChecked) totalPower += power
                "outdoor_door" -> if (switchDoor.isChecked) totalPower += power
            }
        }

        tvPower.text = "Current Usage: ${totalPower}W"

        // Change color based on power consumption
        when {
            totalPower > 2000 -> tvPower.setTextColor(getColor(android.R.color.holo_red_dark))
            totalPower > 1000 -> tvPower.setTextColor(getColor(android.R.color.holo_orange_dark))
            else -> tvPower.setTextColor(getColor(android.R.color.holo_green_dark))
        }
    }
}

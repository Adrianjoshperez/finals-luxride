package com.example.finals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

enum class CabinClass {
    ECONOMY, BUSINESS, FIRST
}

data class BaseFare(
    val airline: String,
    val flightCode: String,
    val price: Int
)

data class DestinationData(
    val id: Int,
    val name: String,
    val country: String,
    val rating: Double,
    val reviewCount: String,
    val tagline: String,
    val description: String,
    val baseFare: BaseFare
)

class DestinationViewModel : ViewModel() {
    private val _selectedDest = MutableLiveData<DestinationData?>()
    val selectedDest: LiveData<DestinationData?> = _selectedDest

    private var currentCabinClass = CabinClass.ECONOMY

    private val destinations = listOf(
        DestinationData(
            1, "Santorini", "Greece", 4.9, "12.4k",
            "Where the Aegean meets the sky",
            "Perched on volcanic cliffs above a caldera, Santorini dazzles with iconic white-washed villages, blood-red sunsets over Oia, and sapphire-domed churches that seem painted by the gods.",
            BaseFare("Emirates", "EK 412", 820)
        )
    )

    fun selectDestination(id: Int) {
        _selectedDest.value = destinations.find { it.id == id }
    }

    fun setCabinClass(cabin: CabinClass) {
        currentCabinClass = cabin
    }

    fun displayDuration(dest: DestinationData): String {
        return "9h 30m"
    }

    fun displayFare(dest: DestinationData): String {
        val multiplier = when (currentCabinClass) {
            CabinClass.ECONOMY -> 1.0
            CabinClass.BUSINESS -> 2.5
            CabinClass.FIRST -> 5.0
        }
        val price = (dest.baseFare.price * multiplier).toInt()
        return "USD $price"
    }
}

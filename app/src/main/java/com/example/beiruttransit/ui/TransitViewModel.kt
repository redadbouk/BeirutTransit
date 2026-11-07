package com.example.beiruttransit.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.beiruttransit.data.Line
import com.example.beiruttransit.data.RetrofitClient
import com.example.beiruttransit.data.SavedTrip
import com.example.beiruttransit.data.TripStorage
import kotlinx.coroutines.launch

class TransitViewModel(app: Application) : AndroidViewModel(app) {
    private val storage = TripStorage(app)

    var lines by mutableStateOf(listOf<Line>())
    var loading by mutableStateOf(true)
    var error by mutableStateOf("")

    var from by mutableStateOf("")
    var to by mutableStateOf("")
    var results by mutableStateOf(listOf<Line>())
    var searched by mutableStateOf(false)

    var savedTrips by mutableStateOf(storage.load())

    init {
        loadLines()
    }

    fun loadLines() {
        loading = true
        error = ""
        viewModelScope.launch {
            try {
                lines = RetrofitClient.api.getLines()
            } catch (e: Exception) {
                error = e.message ?: "Something went wrong"
            }
            loading = false
        }
    }

    fun allStops(): List<String> {
        return lines.flatMap { it.stops }.distinct().sorted()
    }

    fun search() {
        results = lines.filter { line ->
            val start = line.stops.indexOf(from)
            val end = line.stops.indexOf(to)
            start >= 0 && end > start
        }
        searched = true
    }

    fun isSaved(line: Line): Boolean {
        return savedTrips.contains(SavedTrip(from, to, line.name))
    }

    fun saveTrip(line: Line) {
        savedTrips = savedTrips + SavedTrip(from, to, line.name)
        storage.save(savedTrips)
    }

    fun deleteTrip(trip: SavedTrip) {
        savedTrips = savedTrips - trip
        storage.save(savedTrips)
    }

    fun findLine(id: String): Line? {
        return lines.find { it.id == id }
    }
}

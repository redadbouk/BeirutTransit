package com.example.beiruttransit.data

import android.content.Context

class TripStorage(context: Context) {
    private val prefs = context.getSharedPreferences("trips", Context.MODE_PRIVATE)

    fun load(): List<SavedTrip> {
        val text = prefs.getString("saved", "") ?: ""
        if (text.isEmpty()) return emptyList()
        return text.split("\n").map { row ->
            val parts = row.split("|")
            SavedTrip(parts[0], parts[1], parts[2])
        }
    }

    fun save(trips: List<SavedTrip>) {
        val text = trips.joinToString("\n") { "${it.from}|${it.to}|${it.lineName}" }
        prefs.edit().putString("saved", text).apply()
    }
}

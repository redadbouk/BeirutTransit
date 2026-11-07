package com.example.beiruttransit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlannerScreen(viewModel: TransitViewModel, modifier: Modifier = Modifier) {
    if (viewModel.loading) {
        LoadingView()
        return
    }
    if (viewModel.error.isNotEmpty()) {
        ErrorView(viewModel.error) { viewModel.loadLines() }
        return
    }

    Column(modifier = modifier.padding(16.dp)) {
        Text("Route planner", style = MaterialTheme.typography.headlineSmall)

        StopPicker(
            label = "From",
            selected = viewModel.from,
            stops = viewModel.allStops(),
            onSelect = { viewModel.from = it }
        )
        StopPicker(
            label = "To",
            selected = viewModel.to,
            stops = viewModel.allStops(),
            onSelect = { viewModel.to = it }
        )

        Button(
            onClick = { viewModel.search() },
            enabled = viewModel.from.isNotEmpty() && viewModel.to.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Search")
        }

        if (viewModel.searched && viewModel.results.isEmpty()) {
            Text("No line goes from ${viewModel.from} to ${viewModel.to}.")
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.results) { line ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(line.name, style = MaterialTheme.typography.titleMedium)
                            Text(line.times.joinToString("  "))
                        }
                        val saved = viewModel.isSaved(line)
                        Button(
                            onClick = { viewModel.saveTrip(line) },
                            enabled = !saved
                        ) {
                            Text(if (saved) "Saved" else "Save")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StopPicker(
    label: String,
    selected: String,
    stops: List<String>,
    onSelect: (String) -> Unit
) {
    var open by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(top = 12.dp)) {
        Text(label)
        OutlinedButton(
            onClick = { open = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (selected.isEmpty()) "Choose a stop" else selected)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            stops.forEach { stop ->
                DropdownMenuItem(
                    text = { Text(stop) },
                    onClick = {
                        onSelect(stop)
                        open = false
                    }
                )
            }
        }
    }
}

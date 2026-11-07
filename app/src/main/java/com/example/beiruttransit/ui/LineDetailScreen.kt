package com.example.beiruttransit.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LineDetailScreen(
    viewModel: TransitViewModel,
    lineIndex: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val line = viewModel.findLine(lineIndex)

    Column(modifier = modifier.padding(16.dp)) {
        TextButton(onClick = onBack) {
            Text("Back")
        }
        if (line == null) {
            Text("Line not found")
            return
        }
        Text(line.name, style = MaterialTheme.typography.headlineSmall)

        Text(
            "Stops",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 16.dp)
        )
        line.stops.forEachIndexed { index, stop ->
            Text("${index + 1}. $stop", modifier = Modifier.padding(top = 4.dp))
        }

        Text(
            "Departure times",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(line.times.joinToString("   "), modifier = Modifier.padding(top = 4.dp))
    }
}

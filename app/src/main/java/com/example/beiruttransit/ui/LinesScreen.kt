package com.example.beiruttransit.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LinesScreen(
    viewModel: TransitViewModel,
    onOpenLine: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (viewModel.loading) {
        LoadingView()
        return
    }
    if (viewModel.error.isNotEmpty()) {
        ErrorView(viewModel.error) { viewModel.loadLines() }
        return
    }

    Column(modifier = modifier.padding(16.dp)) {
        Text("Lines", style = MaterialTheme.typography.headlineSmall)

        LazyColumn(
            modifier = Modifier.padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(viewModel.lines) { index, line ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenLine(index) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(line.name, style = MaterialTheme.typography.titleMedium)
                        Text("${line.stops.first()} to ${line.stops.last()}")
                    }
                }
            }
        }
    }
}

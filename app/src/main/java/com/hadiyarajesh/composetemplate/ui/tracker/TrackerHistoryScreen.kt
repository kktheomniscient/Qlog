package com.hadiyarajesh.composetemplate.ui.tracker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.hadiyarajesh.composetemplate.R
import com.hadiyarajesh.composetemplate.data.database.entity.PaymentMode
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerEntity
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerType
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TrackerHistoryScreenRoute(
    navController: NavController,
    viewModel: TrackerViewModel = hiltViewModel()
) {
    val groupedLogs by remember { viewModel.groupedLogs }.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.history)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.go_back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.clearHistory() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_delete),
                            contentDescription = stringResource(R.string.delete_history)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        TrackerHistoryScreen(
            groupedLogs = groupedLogs,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun TrackerHistoryScreen(
    groupedLogs: LinkedHashMap<LocalDate, List<TrackerEntity>>,
    modifier: Modifier = Modifier
) {
    val entries = groupedLogs.entries.toList()

    if (entries.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = stringResource(R.string.history_empty))
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(entries, key = { it.key.toString() }) { entry ->
            DaySection(date = entry.key, logs = entry.value)
        }
    }
}

@Composable
private fun DaySection(
    date: LocalDate,
    logs: List<TrackerEntity>
) {
    val formatter = remember { DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.getDefault()) }
    val moneyLogs = logs.filter { it.type == TrackerType.MONEY }
    val timeLogs = logs.filter { it.type == TrackerType.TIME }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = formatter.format(date),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            SectionHeader(title = stringResource(R.string.money_spent))
            if (moneyLogs.isEmpty()) {
                EmptySectionText()
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    moneyLogs.forEach { log ->
                        MoneyRow(log = log)
                    }
                }
            }

            HorizontalDivider()

            SectionHeader(title = stringResource(R.string.time_logged))
            if (timeLogs.isEmpty()) {
                EmptySectionText()
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    timeLogs.forEach { log ->
                        TimeRow(log = log)
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun EmptySectionText() {
    Text(
        text = stringResource(R.string.none),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun MoneyRow(log: TrackerEntity) {
    val amountText = log.amount?.let { formatAmount(it) } ?: stringResource(R.string.unspecified)
    val modeText = when (log.paymentMode) {
        PaymentMode.CASH -> stringResource(R.string.cash)
        PaymentMode.ONLINE -> stringResource(R.string.online)
        null -> stringResource(R.string.unspecified)
    }

    Text(
        text = "$amountText - $modeText",
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun TimeRow(log: TrackerEntity) {
    val hourBlockText = log.hourBlock?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.unspecified)
    val activityText = log.activity?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.unspecified)

    Text(
        text = "$hourBlockText - $activityText",
        style = MaterialTheme.typography.bodyMedium
    )
}

private fun formatAmount(amount: Double): String {
    return String.format(Locale.getDefault(), "%.2f", amount)
}

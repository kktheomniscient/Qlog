package com.hadiyarajesh.composetemplate.ui.tracker

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.hadiyarajesh.composetemplate.R
import com.hadiyarajesh.composetemplate.data.database.entity.PaymentMode
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerType
import com.hadiyarajesh.composetemplate.navigation.NavDestination
import java.util.Locale

@Composable
internal fun TrackerInputScreenRoute(
    navController: NavController,
    viewModel: TrackerViewModel = hiltViewModel()
) {
    val formState by remember { viewModel.formState }.collectAsStateWithLifecycle()
    val context = LocalContext.current

    TrackerInputScreen(
        formState = formState,
        onTypeChange = viewModel::setSelectedType,
        onAmountChange = viewModel::setAmount,
        onPaymentModeChange = viewModel::setPaymentMode,
        onHourBlockChange = viewModel::setHourBlock,
        onActivityChange = viewModel::setActivity,
        onSaveClick = {
            val didSave = viewModel.saveEntry()
            if (didSave) {
                (context as? Activity)?.finish()
            }
        },
        onViewHistoryClick = { navController.navigate(NavDestination.History) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TrackerInputScreen(
    formState: TrackerFormState,
    onTypeChange: (TrackerType) -> Unit,
    onAmountChange: (String) -> Unit,
    onPaymentModeChange: (PaymentMode) -> Unit,
    onHourBlockChange: (String) -> Unit,
    onActivityChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onViewHistoryClick: () -> Unit
) {
    val amountFocusRequester = remember { FocusRequester() }
    val activityFocusRequester = remember { FocusRequester() }
    val hourBlocks = remember { buildHourBlocks() }
    var hourMenuExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(formState.selectedType) {
        when (formState.selectedType) {
            TrackerType.MONEY -> amountFocusRequester.requestFocus()
            TrackerType.TIME -> activityFocusRequester.requestFocus()
        }
    }

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
        ) {
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.quick_log_title),
                        style = MaterialTheme.typography.titleLarge
                    )

                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = formState.selectedType == TrackerType.TIME,
                            onClick = { onTypeChange(TrackerType.TIME) },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                        ) {
                            Text(text = stringResource(R.string.time))
                        }

                        SegmentedButton(
                            selected = formState.selectedType == TrackerType.MONEY,
                            onClick = { onTypeChange(TrackerType.MONEY) },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                        ) {
                            Text(text = stringResource(R.string.money))
                        }
                    }

                    if (formState.selectedType == TrackerType.MONEY) {
                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(amountFocusRequester),
                            value = formState.amount,
                            onValueChange = onAmountChange,
                            label = { Text(text = stringResource(R.string.amount)) },
                            placeholder = { Text(text = "0.00") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Done
                            ),
                            singleLine = true
                        )

                        Text(
                            text = stringResource(R.string.payment_mode),
                            style = MaterialTheme.typography.labelLarge
                        )

                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = formState.paymentMode == PaymentMode.CASH,
                                onClick = { onPaymentModeChange(PaymentMode.CASH) },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                            ) {
                                Text(text = stringResource(R.string.cash))
                            }

                            SegmentedButton(
                                selected = formState.paymentMode == PaymentMode.ONLINE,
                                onClick = { onPaymentModeChange(PaymentMode.ONLINE) },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                            ) {
                                Text(text = stringResource(R.string.online))
                            }
                        }
                    } else {
                        ExposedDropdownMenuBox(
                            expanded = hourMenuExpanded,
                            onExpandedChange = { hourMenuExpanded = !hourMenuExpanded }
                        ) {
                            OutlinedTextField(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                value = formState.hourBlock,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(text = stringResource(R.string.hour_block)) },
                                placeholder = { Text(text = "09:00 - 10:00") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = hourMenuExpanded
                                    )
                                },
                                singleLine = true
                            )

                            ExposedDropdownMenu(
                                expanded = hourMenuExpanded,
                                onDismissRequest = { hourMenuExpanded = false }
                            ) {
                                hourBlocks.forEach { block ->
                                    DropdownMenuItem(
                                        text = { Text(text = block) },
                                        onClick = {
                                            onHourBlockChange(block)
                                            hourMenuExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(activityFocusRequester),
                            value = formState.activity,
                            onValueChange = onActivityChange,
                            label = { Text(text = stringResource(R.string.activity)) },
                            placeholder = { Text(text = stringResource(R.string.activity_hint)) },
                            singleLine = true
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            modifier = Modifier.weight(1f),
                            onClick = onSaveClick
                        ) {
                            Text(text = stringResource(R.string.save))
                        }

                        OutlinedButton(
                            modifier = Modifier.weight(1f),
                            onClick = onViewHistoryClick
                        ) {
                            Text(text = stringResource(R.string.view_history))
                        }
                    }

                    Spacer(modifier = Modifier.size(4.dp))
                }
            }
        }
    }
}

private fun buildHourBlocks(): List<String> {
    val blocks = ArrayList<String>(24)
    for (startHour in 0..23) {
        val endHour = (startHour + 1) % 24
        val startLabel = String.format(Locale.getDefault(), "%02d:00", startHour)
        val endLabel = String.format(Locale.getDefault(), "%02d:00", endHour)
        blocks.add("$startLabel - $endLabel")
    }
    return blocks
}

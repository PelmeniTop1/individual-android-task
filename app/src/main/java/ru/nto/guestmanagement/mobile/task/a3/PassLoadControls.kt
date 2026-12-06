package ru.nto.guestmanagement.mobile.task.a3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.model.PassScreenState

@Composable
fun PassLoadControls(
    state: PassScreenState,
    onRefresh: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (state) {
            is PassScreenState.InitialLoading -> {
                CircularProgressIndicator(modifier = Modifier.testTag("pass_loading"))
            }
            is PassScreenState.InitialError -> {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.testTag("pass_error")
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onRetry,
                    modifier = Modifier.testTag("pass_retry")
                ) {
                    Text("Повторить")
                }
            }
            is PassScreenState.Content -> {
                if (state.isRefreshing) {
                    CircularProgressIndicator(modifier = Modifier.testTag("pass_loading"))
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {},
                        enabled = false,
                        modifier = Modifier.testTag("pass_refresh")
                    ) {
                        Text("Обновить")
                    }
                } else {
                    Button(
                        onClick = onRefresh,
                        modifier = Modifier.testTag("pass_refresh")
                    ) {
                        Text("Обновить")
                    }
                    if (state.isOffline) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Нет связи",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.testTag("pass_offline")
                        )
                    }
                }
            }
        }
    }
}
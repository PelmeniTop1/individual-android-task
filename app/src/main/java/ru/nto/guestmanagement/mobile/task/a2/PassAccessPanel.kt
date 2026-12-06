package ru.nto.guestmanagement.mobile.task.a2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.data.TimeProvider
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassStatus
import ru.nto.guestmanagement.mobile.ui.PassQr
import ru.nto.guestmanagement.mobile.ui.statusColor
import ru.nto.guestmanagement.mobile.R

@Composable
fun PassAccessPanel(
    data: PassData,
    timeProvider: TimeProvider,
    modifier: Modifier = Modifier
) {
    val now = timeProvider.now()
    val status = calculatePassStatus(data.pass, data.scans, now)

    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val statusText = when (status) {
                PassStatus.BLOCKED -> "Заблокирован"
                PassStatus.NOT_STARTED -> "Ещё не действует"
                PassStatus.EXPIRED -> "Истёк"
                PassStatus.EXHAUSTED -> "Лимит проходов исчерпан"
                PassStatus.ACTIVE -> "Активен"
            }

            val statusColor = when (status) {
                PassStatus.BLOCKED -> colorResource(id = R.color.status_blocked)
                PassStatus.NOT_STARTED -> colorResource(id = R.color.status_not_started)
                PassStatus.EXPIRED -> colorResource(id = R.color.status_expired)
                PassStatus.EXHAUSTED -> colorResource(id = R.color.status_exhausted)
                PassStatus.ACTIVE -> colorResource(id = R.color.status_active)
            }

            Text(
                text = statusText,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.testTag("pass_status").statusColor(statusColor)
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (status == PassStatus.ACTIVE) {
                PassQr(data.pass.qrCode)
            } else {
                Text(
                    text = "QR-код недоступен",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.testTag("pass_qr_hidden")
                )
            }
        }
    }
}
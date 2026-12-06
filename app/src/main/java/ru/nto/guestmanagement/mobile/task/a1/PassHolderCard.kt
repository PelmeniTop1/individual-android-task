package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.model.PassDetails
import java.time.format.DateTimeFormatter

@Composable
fun PassHolderCard(pass: PassDetails, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = pass.visitor.fullName,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.testTag("pass_holder")
            )

            val org = pass.visitor.organization
            if (!org.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = org,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.testTag("pass_organization")
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
            val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
            val dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")

            val isSameDay = pass.validFrom.toLocalDate() == pass.validTo.toLocalDate()
            val validPeriodText = if (isSameDay) {
                val date = pass.validFrom.format(dateFormatter)
                val start = pass.validFrom.format(timeFormatter)
                val end = pass.validTo.format(timeFormatter)
                "Действует $date, $start–$end"
            } else {
                "Действует с ${pass.validFrom.format(dateTimeFormatter)} по ${pass.validTo.format(dateTimeFormatter)}"
            }

            Text(
                text = validPeriodText,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.testTag("pass_valid_period")
            )

            Spacer(modifier = Modifier.height(8.dp))

            val limitText = if (pass.maxEntries == 1) {
                "Разовый пропуск"
            } else {
                "Лимит: ${pass.maxEntries} ${getEntriesWord(pass.maxEntries)}"
            }

            Text(
                text = limitText,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.testTag("pass_entries_limit")
            )
        }
    }
}

private fun getEntriesWord(count: Int): String {
    val mod100 = count % 100
    val mod10 = count % 10
    return when {
        mod100 in 11..14 -> "проходов"
        mod10 == 1 -> "проход"
        mod10 in 2..4 -> "прохода"
        else -> "проходов"
    }
}


package kg.iuca.habittracker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Карточка прогресса. Когда все привычки выполнены, она меняет цвет
@Composable
fun ProgressCard(
    done: Int,
    total: Int,
    mode: HabitMode,
    modifier: Modifier = Modifier,
) {
    val allDone = mode == HabitMode.ALL_DONE

    val containerColor = if (allDone) {
        MaterialTheme.colorScheme.tertiaryContainer
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = if (allDone) {
        MaterialTheme.colorScheme.onTertiaryContainer
    } else {
        MaterialTheme.colorScheme.onPrimaryContainer
    }

    // Подпись под заголовком зависит от режима
    val subtitle = when (mode) {
        HabitMode.EMPTY -> "Добавьте первую привычку"
        HabitMode.IN_PROGRESS -> "Осталось: ${total - done}"
        HabitMode.ALL_DONE -> "Отлично! Все привычки выполнены"
    }

    // Доля выполненного от 0.0 до 1.0 (если привычек нет, то 0)
    val progress = if (total == 0) 0f else done.toFloat() / total

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(containerColor)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Выполнено $done из $total",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = contentColor,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = contentColor,
        )
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = contentColor,
            trackColor = contentColor.copy(alpha = 0.2f),
        )
    }
}

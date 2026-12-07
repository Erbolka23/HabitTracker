package kg.iuca.habittracker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kg.iuca.habittracker.ui.theme.HabitTrackerTheme

// Главный экран. Сам ничего не хранит: получает состояние и отправляет команды наверх
@Composable
fun HabitTrackerScreen(
    state: HabitUiState,
    onCommand: (HabitCommand) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Трекер привычек",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground,
        )

        // Карточка с прогрессом: «Выполнено N из M»
        ProgressCard(done = state.done, total = state.total, mode = state.mode)

        // Поле ввода и кнопка «Добавить»
        AddHabitRow(
            input = state.input,
            error = state.error,
            onInputChange = { onCommand(HabitCommand.InputChanged(it)) },
            onAdd = { onCommand(HabitCommand.AddHabit) },
        )

        // Что показываем в середине, зависит от режима экрана
        when (state.mode) {
            HabitMode.EMPTY -> EmptyState(modifier = Modifier.weight(1f))

            HabitMode.IN_PROGRESS, HabitMode.ALL_DONE -> LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(items = state.habits, key = { it.id }) { habit ->
                    HabitItem(
                        habit = habit,
                        onToggle = { onCommand(HabitCommand.ToggleHabit(habit.id)) },
                        onDelete = { onCommand(HabitCommand.DeleteHabit(habit.id)) },
                    )
                }
            }
        }

        // Кнопка сброса работает, только если есть выполненные привычки
        OutlinedButton(
            onClick = { onCommand(HabitCommand.ResetDay) },
            enabled = state.done > 0,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Сбросить отметки за день")
        }
    }
}

// Предпросмотр 1: обычный список, часть привычек выполнена
@Preview(showBackground = true)
@Composable
fun HabitTrackerScreenPreview() {
    HabitTrackerTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitTrackerScreen(
                state = HabitUiState(
                    habits = listOf(
                        Habit(1, "Пить воду", isDone = true),
                        Habit(2, "Заниматься спортом"),
                        Habit(3, "Читать книгу"),
                    )
                ),
                onCommand = {},
            )
        }
    }
}

// Предпросмотр 2: пустое состояние
@Preview(showBackground = true)
@Composable
fun HabitTrackerScreenEmptyPreview() {
    HabitTrackerTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitTrackerScreen(state = HabitUiState(), onCommand = {})
        }
    }
}

// Предпросмотр 3: ошибка ввода
@Preview(showBackground = true)
@Composable
fun HabitTrackerScreenErrorPreview() {
    HabitTrackerTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitTrackerScreen(
                state = HabitUiState(
                    habits = listOf(Habit(1, "Пить воду")),
                    error = InputError.EMPTY,
                ),
                onCommand = {},
            )
        }
    }
}

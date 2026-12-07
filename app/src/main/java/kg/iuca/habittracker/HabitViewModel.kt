package kg.iuca.habittracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ViewModel хранит состояние экрана и обрабатывает команды от интерфейса
class HabitViewModel : ViewModel() {

    // Изменять состояние можно только здесь, внутри ViewModel
    private val _state = MutableStateFlow(
        HabitUiState(
            habits = listOf(
                Habit(id = 1, title = "Пить воду"),
                Habit(id = 2, title = "Заниматься спортом"),
                Habit(id = 3, title = "Читать книгу"),
            )
        )
    )

    // Экран получает состояние только для чтения
    val state: StateFlow<HabitUiState> = _state.asStateFlow()

    // Номер для следующей новой привычки (1, 2, 3 уже заняты)
    private var nextId = 4

    // Единственная точка входа: интерфейс отправляет сюда команды
    fun processCommand(command: HabitCommand) {
        when (command) {
            is HabitCommand.InputChanged -> {
                // Запоминаем текст и убираем старую ошибку
                _state.update { it.copy(input = command.text, error = null) }
            }

            HabitCommand.AddHabit -> addHabit()

            is HabitCommand.ToggleHabit -> {
                _state.update { current ->
                    current.copy(
                        habits = current.habits.map { habit ->
                            if (habit.id == command.id) habit.copy(isDone = !habit.isDone) else habit
                        }
                    )
                }
            }

            is HabitCommand.DeleteHabit -> {
                _state.update { current ->
                    current.copy(habits = current.habits.filterNot { it.id == command.id })
                }
            }

            HabitCommand.ResetDay -> {
                _state.update { current ->
                    current.copy(habits = current.habits.map { it.copy(isDone = false) })
                }
            }
        }
    }

    // Добавление привычки с проверкой введённого названия
    private fun addHabit() {
        val current = _state.value
        val title = current.input.trim()

        val error = when {
            title.isEmpty() -> InputError.EMPTY
            title.length > MAX_TITLE_LENGTH -> InputError.TOO_LONG
            current.habits.any { it.title.equals(title, ignoreCase = true) } -> InputError.DUPLICATE
            else -> null
        }

        if (error != null) {
            // Ничего не добавляем, только показываем ошибку
            _state.update { it.copy(error = error) }
            return
        }

        val newHabit = Habit(id = nextId, title = title)
        nextId += 1
        _state.update {
            it.copy(habits = it.habits + newHabit, input = "", error = null)
        }
    }

    companion object {
        const val MAX_TITLE_LENGTH = 40
    }
}

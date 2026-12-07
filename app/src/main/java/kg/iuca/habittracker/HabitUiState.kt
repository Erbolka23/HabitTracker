package kg.iuca.habittracker

// Всё, что нужно экрану, чтобы нарисоваться. Хранится в ViewModel
data class HabitUiState(
    val habits: List<Habit> = emptyList(), // список привычек
    val input: String = "",                // текст в поле ввода
    val error: InputError? = null,         // ошибка ввода (null, если всё в порядке)
) {
    // Сколько привычек всего
    val total: Int get() = habits.size

    // Сколько из них выполнено
    val done: Int get() = habits.count { it.isDone }

    // Режим экрана вычисляется из списка привычек
    val mode: HabitMode
        get() = when {
            habits.isEmpty() -> HabitMode.EMPTY
            done == total -> HabitMode.ALL_DONE
            else -> HabitMode.IN_PROGRESS
        }
}

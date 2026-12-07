package kg.iuca.habittracker

// Паттерн «Команда»: любое действие пользователя превращается в команду,
// а ViewModel решает, что с ней делать
sealed interface HabitCommand {

    // Пользователь изменил текст в поле ввода
    data class InputChanged(val text: String) : HabitCommand

    // Нажали «Добавить»
    data object AddHabit : HabitCommand

    // Нажали на привычку: выполнено / не выполнено
    data class ToggleHabit(val id: Int) : HabitCommand

    // Нажали «Удалить» у привычки
    data class DeleteHabit(val id: Int) : HabitCommand

    // Нажали «Сбросить отметки за день»
    data object ResetDay : HabitCommand
}

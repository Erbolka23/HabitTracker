package kg.iuca.habittracker

// Одна привычка: номер, название и отметка «выполнено сегодня»
data class Habit(
    val id: Int,
    val title: String,
    val isDone: Boolean = false,
)

package kg.iuca.habittracker

// В каком режиме сейчас экран: от этого зависит, что мы показываем
enum class HabitMode {
    EMPTY,       // привычек нет вообще
    IN_PROGRESS, // привычки есть, но не все выполнены
    ALL_DONE,    // все привычки выполнены
}

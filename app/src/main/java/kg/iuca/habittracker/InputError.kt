package kg.iuca.habittracker

// Возможные ошибки при вводе названия новой привычки
enum class InputError {
    EMPTY,     // поле пустое
    TOO_LONG,  // название слишком длинное
    DUPLICATE, // такая привычка уже есть
}

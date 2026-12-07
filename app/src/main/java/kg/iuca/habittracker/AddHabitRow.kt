package kg.iuca.habittracker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

// Строка для добавления привычки: поле ввода и кнопка
@Composable
fun AddHabitRow(
    input: String,
    error: InputError?,
    onInputChange: (String) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            modifier = Modifier.weight(1f), // поле занимает всё место, кроме кнопки
            label = { Text("Новая привычка") },
            singleLine = true,
            isError = error != null, // при ошибке поле становится красным
            supportingText = { if (error != null) Text(error.message()) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { onAdd() }), // кнопка Done на клавиатуре тоже добавляет
        )
        Button(
            onClick = onAdd,
            modifier = Modifier.padding(top = 8.dp), // выравниваем кнопку по центру поля
        ) {
            Text(text = "Добавить")
        }
    }
}

// Текст ошибки для каждого вида ошибки
private fun InputError.message(): String = when (this) {
    InputError.EMPTY -> "Введите название привычки"
    InputError.TOO_LONG -> "Не больше ${HabitViewModel.MAX_TITLE_LENGTH} символов"
    InputError.DUPLICATE -> "Такая привычка уже есть"
}

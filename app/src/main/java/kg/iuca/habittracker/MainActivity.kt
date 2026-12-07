package kg.iuca.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import kg.iuca.habittracker.ui.theme.HabitTrackerTheme

// Здесь только активность: создаёт ViewModel и показывает главный экран
class MainActivity : ComponentActivity() {

    // ViewModel переживает поворот экрана, поэтому привычки не пропадают
    private val viewModel: HabitViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitTrackerTheme {
                // Превращаем StateFlow в состояние Compose: при изменении экран перерисуется
                val state by viewModel.state.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HabitTrackerScreen(
                        state = state,
                        onCommand = viewModel::processCommand,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}

package com.example.cycles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cycles.ui.theme.CyclesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyclesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CyclesTheme {
        Greeting("Android")
    }
}

// Структура для хранения результатов расчёта
data class CalculationResult(
    val sum: Double,
    val lastTerm: Double,
    val iterations: Int
)

// Функция расчёта суммы ряда (Вариант 1)
fun calculateSeries(epsilon: Double): CalculationResult {
    var sum = 0.0
    var n = 1
    var term = 1.0 // Первое слагаемое: 1 / (1 * 1) = 1.0
    var lastAddedTerm = 0.0
    var count = 0

    // Выполняем цикл, пока очередная добавка по модулю не меньше заданного малого числа
    while (kotlin.math.abs(term) >= epsilon) {
        sum += term
        lastAddedTerm = term
        count++
        n++
        term = 1.0 / (n * n) // Вычисляем следующее слагаемое 1 / n^2
    }

    return CalculationResult(
        sum = sum,
        lastTerm = lastAddedTerm,
        iterations = count
    )
}

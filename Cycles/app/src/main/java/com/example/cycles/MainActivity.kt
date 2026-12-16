package com.example.cycles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun SeriesCalculatorScreen(modifier: Modifier = Modifier) {
    var epsilonInput by remember { mutableStateOf("0.001") }
    var result by remember { mutableStateOf<CalculationResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Сумма ряда: 1 + 1/4 + 1/9 + ...",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = epsilonInput,
            onValueChange = { epsilonInput = it },
            label = { Text("Малое число (точность ε):") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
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

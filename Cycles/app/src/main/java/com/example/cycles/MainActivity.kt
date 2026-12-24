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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cycles.ui.theme.CyclesTheme
import java.util.Locale
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyclesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SeriesCalculatorScreen(modifier = Modifier.padding(innerPadding))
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

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Series Sum",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "1 + 1/4 + 1/9 + 1/16 + ...",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = epsilonInput,
            onValueChange = {
                epsilonInput = it
                errorMessage = null
            },
            label = { Text("Epsilon (accuracy)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }
        Button(
            onClick = {
                val epsilon = epsilonInput.trim().replace(',', '.').toDoubleOrNull()
                if (epsilon == null || epsilon <= 0.0) {
                    errorMessage = "Enter a positive number"
                    result = null
                } else {
                    result = calculateSeries(epsilon)
                    errorMessage = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate")
        }
        result?.let {
            Text(
                text = "Result",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Sum: ${String.format(Locale.US, "%.6f", it.sum)}",
                fontSize = 18.sp
            )
            Text(
                text = "Last term: ${String.format(Locale.US, "%.6f", it.lastTerm)}",
                fontSize = 18.sp
            )
            Text(
                text = "Iterations: ${it.iterations}",
                fontSize = 18.sp
            )
        }
    }
}

data class CalculationResult(
    val sum: Double,
    val lastTerm: Double,
    val iterations: Int
)

fun calculateSeries(epsilon: Double): CalculationResult {
    var sum = 0.0
    var n = 1
    var term = 1.0 / (n * n)
    var lastAddedTerm = 0.0
    var count = 0

    while (abs(term) >= epsilon) {
        sum += term
        lastAddedTerm = term
        count++
        n++
        term = 1.0 / (n * n)
    }

    return CalculationResult(
        sum = sum,
        lastTerm = lastAddedTerm,
        iterations = count
    )
}

@Preview(showBackground = true)
@Composable
fun SeriesCalculatorPreview() {
    CyclesTheme {
        SeriesCalculatorScreen()
    }
}

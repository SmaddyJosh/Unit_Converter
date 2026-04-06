package com.example.unit_converter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Label
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unit_converter.ui.theme.Unit_ConverterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Unit_ConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    unitConverter(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable

fun unitConverter(name: String, modifier: Modifier = Modifier) {
    var inputValue by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val units = listOf("Kilometer", "Meter", "Centimeter")
    var fromUnits by remember { mutableStateOf(units[0]) }
    var toUnits by remember { mutableStateOf(units[1]) }


                                   Column(modifier = modifier.fillMaxSize()) {
       Text(
           text = "Unit Converter",
           modifier = Modifier.padding(16.dp)
       )
       Spacer(modifier = Modifier.height(24.dp))

       TextField(
           value = inputValue,
           onValueChange = {inputValue=it},
           label={Text("Enter Value")}

       )
       Spacer(modifier = Modifier.height(16.dp))
       UnitDropdown(
           label = "From",
           selectedUnit = fromUnits,
           units = units,
           onUnitSelected = {selectedUnit->
               fromUnits=selectedUnit


           }
       )

       Spacer(modifier = Modifier.height(16.dp))



       Spacer(modifier = Modifier.height(16.dp))

       UnitDropdown(
           label = "To",
           selectedUnit = toUnits,
           units = units,
           onUnitSelected = {selectedUnit->
               toUnits=selectedUnit


           }
       )
       Spacer(modifier = Modifier.height(16.dp))

       Button(
           onClick = {
               val value=inputValue.toDoubleOrNull()
               if (value != null) {
                   result=convertUnits(value,fromUnits,toUnits).toString()
           }else{
               result="Invalid input"
               }
               }
       ) {  Text("Convert") }



   }

}

@Composable
fun UnitDropdown(
    label: String,
    selectedUnit: String,
    units: List<String>,
    onUnitSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text(text = label)
        OutlinedButton(onClick = { expanded = true }) {
            Text(selectedUnit)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            units.forEach { unit ->
                DropdownMenuItem(
                    text = { Text(unit) },
                    onClick = {
                        onUnitSelected(unit)
                        expanded = false
                    }
                )
            }
        }
    }
}

fun convertUnits(value: Double, fromUnits: String, toUnits: String): Double{
   val meter=when (fromUnits){
       "meter"->value
       "kilometer"->value*1000
       "centimeter"->value/100
       else->value
   }

    return when(toUnits) {
        "meter" -> meter
        "kilometer" -> meter / 1000
        "centimeter" -> meter * 100
        else -> meter

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Unit_ConverterTheme {
        unitConverter("Android")
    }
}
package com.example.myapplication

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.nio.channels.Selector

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                GreetingPreview()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenu(){
    val name = rememberTextFieldState()
    var pizza by remember { mutableStateOf("small") }
    var cheeze by remember { mutableStateOf(false) }
    var shrooms by remember { mutableStateOf(false) }
    var bacon by remember { mutableStateOf(false) }
    var amount by remember { mutableFloatStateOf(1f) }
    val payments=listOf("картой","налом","аналом")
    var selectedpayment by remember { mutableStateOf(payments[0]) }
    var expanded by remember { mutableStateOf(false) }
    var rub by remember { mutableIntStateOf(0) }
    val result by remember { mutableStateOf("") }
    var delivery by remember { mutableStateOf(false) }
    Box(modifier = Modifier.background(Color.Gray)){
        Box(modifier = Modifier
            .padding(10.dp)
            .fillMaxSize()){
            Box(modifier=Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(Color.White)){
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Red)
                        .height(100.dp)
                        .padding(10.dp),
                    ){
                        Column() {
                            Text("<=3 Pizza house", fontSize = 40.sp,color=Color.White)
                            Text("Собери свою пиццу",color=Color.White)
                        }
                    }
                    Box(modifier = Modifier.padding(5.dp)){
                        Column() {
                            Text("Имя клиента:")
                            TextField(
                                state=name,
                                modifier = Modifier.fillMaxWidth(),
                                label = {Text("Введите ваше имя:")},
                                placeholder = {Text("aboba")},
                                shape = RoundedCornerShape(12.dp),
                                lineLimits = TextFieldLineLimits.SingleLine
                            )
                            Box(modifier = Modifier.fillMaxWidth()){
                                Column() {
                                    Column() {
                                        Text("Размер пиццы:", fontWeight = FontWeight.Bold)
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            RadioButton(
                                                onClick = { pizza = "small";rub=300 },
                                                selected = pizza == "small"
                                            )
                                            Text("Маленькая")
                                            Text("                                     500R")
                                        }
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            RadioButton(
                                                onClick = { pizza = "sred";rub=600 },
                                                selected = pizza == "sred"
                                            )
                                            Text("Средняя")
                                            Text("                                          600R")
                                        }
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            RadioButton(
                                                onClick = { pizza = "big";rub=1000 },
                                                selected = pizza == "big"
                                            )
                                            Text("Большая")
                                            Text("                                         1000R")
                                        }
                                        Text("--------------------------------------------------------------------------")
                                    }
                                    Column() {
                                        Text("Доп ингридиенты:", fontWeight = FontWeight.Bold)
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Checkbox(
                                                checked = cheeze,
                                                onCheckedChange = {cheeze=it;if(cheeze){rub+=100}else{rub-=100} },
                                                modifier = Modifier,
                                            )
                                            Text("Сыр")
                                            Text("                                                 +100R")
                                        }
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Checkbox(
                                                checked = shrooms,
                                                onCheckedChange = {shrooms=it;if(shrooms){rub+=80}else{rub-=80}},
                                                modifier = Modifier,
                                            )
                                            Text("Грибы")
                                            Text("                                              +80R")
                                        }
                                        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Checkbox(
                                                checked = bacon,
                                                onCheckedChange = {bacon=it;if(bacon){rub+=150}else{rub-=150}},
                                                modifier = Modifier,
                                            )
                                            Text("Бекон")
                                            Text("                                              +150R")
                                        }
                                        Text("--------------------------------------------------------------------------")
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Column {
                                            Text("Доставка", fontWeight = FontWeight.Bold)
                                            Text("Дополнительно 200₽", fontWeight = FontWeight.Thin)
                                        }
                                        Switch(
                                            checked = delivery,
                                            onCheckedChange = { delivery = it;if(cheeze){rub+=200}else{rub-=200} }
                                        )
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text("Количество", fontWeight = FontWeight.Bold)
                                        Text("${amount.toInt()}")
                                    }
                                    Slider(
                                        value = amount,
                                        onValueChange = { amount=it},
                                        modifier = Modifier.fillMaxWidth(),
                                        valueRange = 1f..10f
                                    )

                                    Text("Способ оплаты")
                                    ExposedDropdownMenuBox(
                                        expanded = expanded,
                                        onExpandedChange = { expanded = !expanded },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        OutlinedTextField(
                                            value = selectedpayment,
                                            onValueChange = {},
                                            readOnly = true,
                                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                        )

                                        ExposedDropdownMenu(
                                            expanded = expanded,
                                            onDismissRequest = { expanded = false }
                                        ) {
                                            for (a in payments) {
                                                DropdownMenuItem(
                                                    text = { Text(a) },
                                                    onClick = {
                                                        selectedpayment = a
                                                        expanded = false
                                                    }
                                                )
                                            }
                                        }
                                    }
                                    Text("--------------------------------------------------------------------------")

                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text("Итого")
                                        Text("$rub", fontWeight = FontWeight.Bold, color = Color.Red)
                                    }
                                    Button(modifier = Modifier.fillMaxWidth(), onClick = { println("но ничего не произошло")}) {Text("Оформить заказ") }
                                    Button(modifier = Modifier.fillMaxWidth(), onClick = {
                                        rub=0;
                                        cheeze=false;
                                        shrooms=false;
                                        bacon=false;
                                        pizza="small";
                                        delivery=false;
                                        amount=1f;
                                    }) {Text("Сбросить") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
        MainMenu()
    }
}
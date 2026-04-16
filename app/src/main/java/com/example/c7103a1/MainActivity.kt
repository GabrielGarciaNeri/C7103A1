package com.example.c7103a1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.c7103a1.ui.theme.C7103A1Theme
import androidx.compose.foundation.lazy.items
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Challenge 4
        setContent {
            BakeryRevenueScreen()
        }
    }
}


//Challenge 3
@Composable
fun BakeryRevenueScreen(){
    val currentSymbol = "$"

    var cookiesSold by remember { mutableStateOf("") }
    var cookiePrice by remember {mutableStateOf("")}

    //Challenge 6
    var muffinsSold by remember { mutableStateOf("") }
    var muffinsPrice by remember {mutableStateOf("")}

    var cakesSold by remember { mutableStateOf("") }
    var cakesPrice by remember {mutableStateOf("")}

    var bakeryItems = remember { mutableStateListOf<BakeryItem>() }
    var totalRevenue by remember { mutableStateOf(0.0) }
    var bestSellingItem by remember {mutableStateOf("")}
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(
            text = "Bakery Revenue Calculator",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Enter the sales information for each product",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = cookiePrice,
            onValueChange = {cookiePrice = it },
            label = { Text("Price per cookie") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 7
        OutlinedTextField(
            value = cookiesSold,
            onValueChange = {cookiesSold = it },
            label = { Text("Cookies Sold") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 8
        OutlinedTextField(
            value = muffinsPrice,
            onValueChange = {muffinsPrice = it },
            label = { Text("Price per muffin") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = muffinsSold,
            onValueChange = {muffinsSold = it },
            label = { Text("muffins Sold") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 9
        OutlinedTextField(
            value = cakesPrice,
            onValueChange = {cakesPrice = it },
            label = { Text("Price per cookie") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = cakesSold,
            onValueChange = {cakesSold = it },
            label = { Text("Cookies Sold") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 1 Session 2
        Button(
            onClick = {
                val cookieP = cookiePrice.toDoubleOrNull()
                val cookies = cookiesSold.toDoubleOrNull()
                //Challenge 2 Session 2
                val muffinP = muffinsPrice.toDoubleOrNull()
                val muffins = muffinsSold.toDoubleOrNull()
                val cakeP = cakesPrice.toDoubleOrNull()
                val cakes = cakesSold.toDoubleOrNull()

                if (
                    cookies == null || cookieP == null ||
                    muffins == null || muffinP == null ||
                    cakes == null || cakeP == null
                ){
                    errorMessage = "Please enter valid numeric values"
                }else {
                    errorMessage = ""
                    bakeryItems.clear()

                    //Challenge 3 Session 2
                    bakeryItems.add(BakeryItem("Cookies", cookies, cookieP))
                    bakeryItems.add(BakeryItem("Muffins", muffins, muffinP))
                    bakeryItems.add(BakeryItem("Cakes", cakes, cakeP))

                    totalRevenue = bakeryItems.sumOf {it.revenue()}

                    val topItem = bakeryItems.maxByOrNull { it.revenue() }

                    bestSellingItem = topItem?.name ?: ""


                }

            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("Calculate Revenue")
        }

        Spacer( modifier = Modifier.height(16.dp))

        if (errorMessage.isNotEmpty()){
            Text(
                text = errorMessage,
                color = Color.Red
            )
            Spacer( modifier = Modifier.height(8.dp))

        }
        Card (
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ){
            Column(
                modifier = Modifier.padding(16.dp)
            ){
                //Challenge 4 session 2
                Text(
                    text = "Daily Revenue Report",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer( modifier = Modifier.height(8.dp))

                if (bakeryItems.isNotEmpty()){
                    Text("No report available yet")
                } else{
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(bakeryItems){ item ->
                            Text(
                                text = "${item.name}: $currentSymbol${"%.2f".format(item.revenue())}"
                            )
                            Spacer( modifier = Modifier.height(4.dp))
                        }
                    }
                    //Challenge 5 Session 2
                    Spacer( modifier = Modifier.height(12.dp))

                    Text(
                        text = "Best revenue item: $bestSellingItem",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer( modifier = Modifier.height(8.dp))

                    Text(
                        text = "Total $currentSymbol${"%.2f.format(totalRevenue"}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }

}

//Challenge 5
@Preview(showBackground = true)
@Composable
fun BakeryRevenueScreenPreview() {
    BakeryRevenueScreen()
}
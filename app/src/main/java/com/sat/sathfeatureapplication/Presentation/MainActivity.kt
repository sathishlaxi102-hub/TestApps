package com.sat.sathfeatureapplication.Presentation

import androidx.compose.runtime.getValue
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sat.sathfeatureapplication.Data.ItemsViewModelFactory
import com.sat.sathfeatureapplication.Data.Product
import com.sat.sathfeatureapplication.Data.RetrofitInstance
import com.sat.sathfeatureapplication.Domain.ProductRepository
import com.sat.sathfeatureapplication.ui.theme.SathFeatureApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SathFeatureApplicationTheme {
                AppView()
            }
        }
    }
}
@Composable
fun AppView(){

    val factory = ItemsViewModelFactory()
    val itemViewModel: ItemViewModel = viewModel (factory = factory)
    LaunchedEffect(Unit) {
        itemViewModel.ProductsList()
    }
    val list: List<Product>  by itemViewModel.list.observeAsState(emptyList<Product>())
    Box(modifier = Modifier.fillMaxSize()){
        LazyColumn(modifier = Modifier.padding(20.dp)){
            items(list) {
                item -> Text(text = item.name)
            }
        }
    }
}
@Composable
fun CardItem(){
    Card(){
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(text = "Name : ",modifier = Modifier.padding(bottom = 0.dp))
                Text(text = "Sathish",modifier = Modifier.padding(bottom = 0.dp))
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(text = "Mail : ",modifier = Modifier.padding(bottom = 0.dp))
                Text(text = "Sathish@gmail.com",modifier = Modifier.padding(bottom = 0.dp))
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
    SathFeatureApplicationTheme {
        AppView()
    }
}
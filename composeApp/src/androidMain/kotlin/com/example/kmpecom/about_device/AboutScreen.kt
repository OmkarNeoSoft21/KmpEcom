package com.example.kmpecom.about_device

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kmpecom.Platform

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewAboutScreen(){
    AboutScreen{

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    onNavigateUp: () -> Unit
) {
    Column {
        TopAppBar(title = {
            Text("About Device", style = MaterialTheme.typography.headlineSmall)
        }, navigationIcon = {
            Icon(
                imageVector = Icons.Default.ArrowBackIosNew,
                contentDescription = "Navigate Back",
                modifier = Modifier
                    .padding(8.dp)
                    .clickable {
                        onNavigateUp()
                    },
                tint = Color.Black
            )
        }
        )

        ContentView()
    }
}

@Composable
fun ContentView() {
    val list = makeItems()
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(list) {
            RowView(it.first, it.second)
        }
    }

}

@Composable
fun RowView(title: String, subTitle: String) {
    Column(Modifier.padding(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
        )
        Text(text = subTitle, style = MaterialTheme.typography.bodyLarge)
    }
    HorizontalDivider()
}

fun makeItems(): List<Pair<String, String>> {
    return Platform().run {
        listOf(
            Pair("OS Name", "$osName $osVersion"),
            Pair("Device Model", deviceModel),
            Pair("Density", "@$density dpi"),
        )
    }
}
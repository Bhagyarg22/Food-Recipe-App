package com.example.ecommerce

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        ProfileAndNotificationSection()
        Spacer(modifier = Modifier.height(8.dp))
        SearchAndFilterSection()
        TwoTextsRow()
        MyScreen()
    }
}

@Composable
fun ProfileAndNotificationSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 56.dp, start = 16.dp, end = 16.dp), // Add padding for spacing
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Profile icon
        Icon(
            imageVector = Icons.Default.Person, // You can replace with your icon
            contentDescription = "Profile Icon",
            modifier = Modifier.size(40.dp) // Adjust the size of the profile icon
        )

        Spacer(modifier = Modifier.width(8.dp)) // Space between profile icon and texts

        // Column for two texts
        Column(
            modifier = Modifier.weight(1f) // Takes remaining space to push notification to the right
        ) {
            Text(text = "First Text", fontWeight = FontWeight.Bold) // First text
            Text(text = "Second Text", fontWeight = FontWeight.Normal) // Second text
        }

        // Notification icon at the end
        Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = "Notification Icon",
            modifier = Modifier.size(24.dp) // Adjust the size of the notification icon
        )
    }

}


@Composable
fun SearchAndFilterSection() {

    var searchText = TextFieldValue("")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Search bar card
        Card(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Search your groceries") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = MaterialTheme.colorScheme.surface,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent
                    )
                )

                IconButton(onClick = { /* Handle search click */ }) {
                    Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                }
            }
        }


        IconButton(onClick = { /* Handle filter click */ }) {
            Icon(imageVector = Icons.Default.FilterList, contentDescription = "Filter")
        }
    }
}


@Composable
fun TwoTextsRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Explore Catergories",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "view All",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun MyScreen() {
    val groceries = listOf(
        Pair(R.drawable.apple, "Apple"),
        Pair(R.drawable.banana, "Banana"),
        Pair(R.drawable.carrot, "Carrot"),
        Pair(R.drawable.tomato, "Tomato")
    )

    GroceryList(items = groceries)
}
@Composable
fun GroceryList(items: List<Pair<Int, String>>) {
    LazyRow(
        modifier = Modifier.padding(16.dp)
    ) {
        items(items) { item ->
            GroceryItemCard(imageRes = item.first, name = item.second)
        }
    }
}

@Composable
fun GroceryItemCard(imageRes: Int, name: String) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .width(150.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = name,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = name, style = MaterialTheme.typography.bodyMedium)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewAppUI() {
    DashboardScreen()
}










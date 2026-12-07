package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.R
import com.example.shafco.ui.theme.Urbanist

data class WishlistItemData(
    val name: String,
    val price: String,
    val imageRes: Int
)

@Composable
fun Wishlist(
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    var query by remember { mutableStateOf(searchQuery) }

    // --- WISHLIST ITEMS DATA ---
    val row1Items = listOf(
        WishlistItemData("Hijab Instant Marsha", "Rp 250.55", R.drawable.topimage1),
        WishlistItemData("Hijab Instant Marsha", "Rp 250.55", R.drawable.topimage2),
        WishlistItemData("Hijab Instant Marsha", "Rp 250.55", R.drawable.topimage3),
        WishlistItemData("Hijab Instant Marsha", "Rp 250.55", R.drawable.topimage4),
        WishlistItemData("Hijab Instant Marsha", "Rp 250.55", R.drawable.topimage1)
    )

    val row2Items = listOf(
        WishlistItemData("SkinCare Special", "Rp 180.00", R.drawable.beautyimage1),
        WishlistItemData("Make-Up Palette", "Rp 220.00", R.drawable.beautyimage2),
        WishlistItemData("Haircare Serum", "Rp 150.00", R.drawable.beautyimage3),
        WishlistItemData("Fragrance Perfume", "Rp 310.00", R.drawable.beautyimage4),
        WishlistItemData("SkinCare Glow", "Rp 195.00", R.drawable.beautyimage1)
    )

    val row3Items = listOf(
        WishlistItemData("Ray-Ban Glasses", "Rp 450.00", R.drawable.accessoriesimage1),
        WishlistItemData("Dolce & Gabbana", "Rp 520.00", R.drawable.accessoriesimage2)
    )

    Scaffold(
        topBar = {
            WishlistHeader(
                searchQuery = query,
                onSearchQueryChange = {
                    query = it
                    onSearchQueryChange(it)
                },
                onProfileClick = onProfileClick
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // --- ROW 1 (5 ITEMS) ---
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(row1Items) { item ->
                        WishlistProductItem(item = item)
                    }
                }
            }

            // --- ROW 2 (5 ITEMS) ---
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(row2Items) { item ->
                        WishlistProductItem(item = item)
                    }
                }
            }

            // --- ROW 3 (2 ITEMS) ---
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(row3Items) { item ->
                        WishlistProductItem(item = item)
                    }
                }
            }
        }
    }
}

@Composable
fun WishlistProductItem(item: WishlistItemData) {
    var isFavorite by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier
            .width(150.dp)
            .wrapContentHeight(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Image Box with Filled Heart Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Top Right Red Heart Badge
                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .size(26.dp)
                        .background(Color.White.copy(alpha = 0.85f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.DarkGray,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Name
            Text(
                text = item.name,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 1,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            // Price
            Text(
                text = item.price,
                fontSize = 12.sp,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Add to Bag Button
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "Add to Bag",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun WishlistHeader(
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var showFashionMenu by remember { mutableStateOf(false) }

    val tabCategories = listOf("FASHION", "BEAUTY", "GLASSES", "OTHERS")
    val fashionSubCategories = listOf("All", "Hijab", "Burkha", "Clothes", "Others")

    Column(
        modifier = Modifier
            .background(Color.White)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = R.drawable.maskgroup),
                contentDescription = "Logo",
                modifier = Modifier
                    .height(40.dp)
                    .width(100.dp),
                contentScale = ContentScale.Fit
            )
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                HeaderIconWithLabel(Icons.Filled.Favorite, "Wishlist")
                HeaderIconWithLabel(Icons.Outlined.ShoppingCart, "Cart")
                HeaderIconWithLabel(Icons.Outlined.Person, "Profile", onClick = onProfileClick)
            }
        }

        BasicTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .height(45.dp)
                .background(Color(0xFFF5F5F5), RoundedCornerShape(10.dp))
                .border(0.5.dp, Color.LightGray, RoundedCornerShape(10.dp)),
            singleLine = true,
            textStyle = LocalTextStyle.current.copy(fontSize = 13.sp, color = Color.Black),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        if (searchQuery.isEmpty()) {
                            Text("Search for brands, products...", color = Color.Gray, fontSize = 13.sp)
                        }
                        innerTextField()
                    }
                }
            }
        )

        ScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = Color.White,
            contentColor = Color.Red,
            edgePadding = 16.dp,
            divider = {},
            indicator = { tabPositions ->
                if (selectedTabIndex < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                        color = Color.Red,
                        height = 3.dp
                    )
                }
            }
        ) {
            tabCategories.forEachIndexed { index, title ->
                Box {
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = {
                            selectedTabIndex = index
                            if (title == "FASHION") {
                                showFashionMenu = true
                            }
                        },
                        text = {
                            Text(
                                text = title,
                                fontSize = 12.sp,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedTabIndex == index) Color.Red else Color.Black
                            )
                        }
                    )

                    if (title == "FASHION") {
                        DropdownMenu(
                            expanded = showFashionMenu,
                            onDismissRequest = { showFashionMenu = false },
                            modifier = Modifier.background(Color.White)
                        ) {
                            fashionSubCategories.forEach { subCategory ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = subCategory,
                                            fontSize = 14.sp,
                                            color = Color.Black,
                                            fontFamily = Urbanist
                                        )
                                    },
                                    onClick = {
                                        showFashionMenu = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
    }
}

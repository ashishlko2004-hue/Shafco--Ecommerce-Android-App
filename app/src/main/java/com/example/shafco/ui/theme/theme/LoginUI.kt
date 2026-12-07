package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.Popup
import com.example.shafco.R
import com.example.shafco.ui.theme.Urbanist
import kotlinx.coroutines.launch

data class TopPickProduct(
    val name: String,
    val price: String,
    val imageRes: Int
)

data class DiscoverByCategoryProduct(
    val name: String,
    val price: String,
    val imageRes: Int
)

data class TopStoriesProduct(
    val name: String,
    val price: String,
    val imageRes: Int
)

data class CartItemData(
    val name: String,
    val price: String,
    val imageRes: Int,
    var quantity: Int = 1
)

@Composable
fun LoginHomePage(
    onLoginSignUpClick: () -> Unit,
    onWishlistClick: () -> Unit = {},
    onMyOrdersClick: () -> Unit = {},
    onStoreLocationsClick: () -> Unit = {},
    onProfileDetailsClick: () -> Unit = {},
    onViewOrderDetailsClick: () -> Unit = {},
    onReviewsClick: () -> Unit = {},
    onNotificationPreferencesClick: () -> Unit = {},
    onProductClick: (name: String, price: String, imageRes: Int) -> Unit = { _, _, _ -> }
) {
    var showWelcomePopup by remember { mutableStateOf(false) }
    var showCartDialog by remember { mutableStateOf(false) }
    var showFilterSortModal by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // --- SHOPPING CART STATE ---
    val cartItems = remember { mutableStateListOf<CartItemData>() }

    fun addToCart(name: String, price: String, imageRes: Int) {
        val existingIndex = cartItems.indexOfFirst { it.name == name }
        if (existingIndex != -1) {
            val existing = cartItems[existingIndex]
            cartItems[existingIndex] = existing.copy(quantity = existing.quantity + 1)
        } else {
            cartItems.add(CartItemData(name, price, imageRes, 1))
        }
        coroutineScope.launch {
            snackbarHostState.showSnackbar("$name added to Cart! 🛒")
        }
    }

    val totalCartCount = cartItems.sumOf { it.quantity }

    // --- DATA SECTIONS ---
    val beautyPics = listOf(
        Pair("SkinCare", R.drawable.beautyimage1),
        Pair("Make-Up", R.drawable.beautyimage2),
        Pair("Haircare", R.drawable.beautyimage3),
        Pair(" Fragrance", R.drawable.beautyimage4),
    )

    // Accessory Items
    val accessoriesItems = listOf(
        Pair("Ray-Ban", R.drawable.accessoriesimage1),
        Pair("DOLCE & GABBANA", R.drawable.accessoriesimage2),
        Pair("BURBERRY", R.drawable.accessoriesimage3),
        Pair("PRADA", R.drawable.accessoriesimage4),
    )

    // --- TOP PICKS 4 PRODUCTS ---
    var topPicksProducts by remember {
        mutableStateOf(
            listOf(
                TopPickProduct(name = "Hijab Instant Marsha", price = "Rp 250.55", imageRes = R.drawable.topimage1),
                TopPickProduct(name = "Casual Cotton Abaya", price = "Rp 320.00", imageRes = R.drawable.topimage2),
                TopPickProduct(name = "Silk Chiffon Dupatta", price = "Rp 180.00", imageRes = R.drawable.topimage3),
                TopPickProduct(name = "Designer Burkha Set", price = "Rp 410.00", imageRes = R.drawable.topimage4)
            )
        )
    }

    // --- DISCOVER BY CATEGORY 4 PRODUCTS ---
    val discoverByCategoryProducts = listOf(
        DiscoverByCategoryProduct(name = "Hijab Instant Marsha Casual", price = "Rp 250.55", imageRes = R.drawable.discoverimage1),
        DiscoverByCategoryProduct(name = "Woman Clothes Set", price = "Rp 180.00", imageRes = R.drawable.discoverimage2),
        DiscoverByCategoryProduct(name = "Burkha Collection", price = "Rp 320.00", imageRes = R.drawable.discoverimage3),
        DiscoverByCategoryProduct(name = "Jilbab Premium", price = "Rp 210.00", imageRes = R.drawable.discoverimage4)
    )

    // --- TOP STORIES PRODUCTS ---
    val topStoriesProducts = listOf(
        TopStoriesProduct(name = "The Dubai Mall", price = "Rp 250.55", imageRes = R.drawable.dubaiimage1),
        TopStoriesProduct(name = "Boutique 1 Outlet", price = "Rp 290.00", imageRes = R.drawable.dubaiimage2),
        TopStoriesProduct(name = "Karim S.Studio", price = "Rp 350.00", imageRes = R.drawable.dubaiimage3),
        TopStoriesProduct(name = "Center Point Special", price = "Rp 210.00", imageRes = R.drawable.dubaiimage4)
    )

    val brandImages = listOf(
        R.drawable.exploreimage1, R.drawable.exploreimage2,
        R.drawable.exploreimage3, R.drawable.exploreimage4,
        R.drawable.exploreimage5, R.drawable.exploreimage6,
        R.drawable.exploreimage7, R.drawable.exploreimage8,
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            ProfessionalTieredHeader(
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                onProfileClick = onProfileDetailsClick,
                onWishlistClick = onWishlistClick,
                cartCount = totalCartCount,
                onCartClick = { showCartDialog = true },
                onFilterSortClick = { showFilterSortModal = true }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color.White)
            ) {
                item { HeroBannerSection() }

                // --- TOP PICKS SECTION ---
                item { SectionHeader("TOP PICKS") }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(topPicksProducts) { product ->
                            ProductItem(
                                name = product.name,
                                price = product.price,
                                imageRes = product.imageRes,
                                onAddToBagClick = { addToCart(product.name, product.price, product.imageRes) },
                                onWishlistClick = onWishlistClick,
                                onProductClick = { onProductClick(product.name, product.price, product.imageRes) }
                            )
                        }
                    }
                }

                // --- DISCOVER BY CATEGORY SECTION ---
                item { SectionHeader("DISCOVER BY CATEGORY") }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(discoverByCategoryProducts) { category ->
                            CategoryCircle(
                                name = category.name,
                                price = category.price,
                                imageRes = category.imageRes,
                                onAddToBagClick = { addToCart(category.name, category.price, category.imageRes) },
                                onWishlistClick = onWishlistClick,
                                onProductClick = { onProductClick(category.name, category.price, category.imageRes) }
                            )
                        }
                    }
                }
                
                item { SectionHeader("EXPLORE BY BRAND") }
                item { BrandsGridDisplay(brandImages) }

                // --- TOP STORIES SECTION ---
                item { SectionHeader("TOP STORIES") }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(topStoriesProducts) { story ->
                            StoryImageItem(
                                name = story.name,
                                price = story.price,
                                imageRes = story.imageRes,
                                onAddToBagClick = { addToCart(story.name, story.price, story.imageRes) },
                                onWishlistClick = onWishlistClick,
                                onProductClick = { onProductClick(story.name, story.price, story.imageRes) }
                            )
                        }
                    }
                }

                item { SectionHeader("DISCOVER TOP BEAUTY PICS") }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(beautyPics) { item ->
                            BeautyItem(
                                name = item.first,
                                imageRes = item.second,
                                onWishlistClick = onWishlistClick,
                                onProductClick = { onProductClick(item.first, "Rp 180.00", item.second) }
                            )
                        }
                    }
                }

                // --- ACCESSORIES SECTION ---
                item { SectionHeader("ACCESSORIES") }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(accessoriesItems) { item ->
                            AccessoryItem(
                                name = item.first,
                                imageRes = item.second,
                                onWishlistClick = onWishlistClick,
                                onProductClick = { onProductClick(item.first, "Rp 450.00", item.second) }
                            )
                        }
                    }
                }

                item {
                    Image(
                        painter = painterResource(R.drawable.bottm_image),
                        contentDescription = "Bottom Image ",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .padding(16.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                item { Spacer(modifier = Modifier.height(40.dp)) }
            }

            // --- WELCOME POPUP ---
            if (showWelcomePopup) {
                Popup(
                    alignment = Alignment.TopEnd,
                    onDismissRequest = { showWelcomePopup = false }
                ) {
                    WelcomePopupCard(
                        onClose = { showWelcomePopup = false },
                        onLoginSignUpClick = onLoginSignUpClick,
                        onMyOrdersClick = onMyOrdersClick,
                        onStoreLocationsClick = onStoreLocationsClick,
                        onProfileDetailsClick = onProfileDetailsClick,
                        onViewOrderDetailsClick = onViewOrderDetailsClick,
                        onReviewsClick = onReviewsClick,
                        onNotificationPreferencesClick = onNotificationPreferencesClick
                    )
                }
            }

            // --- SHOPPING CART DIALOG ---
            if (showCartDialog) {
                ShoppingCartDialog(
                    cartItems = cartItems,
                    onDismiss = { showCartDialog = false },
                    onIncreaseQuantity = { index ->
                        val item = cartItems[index]
                        cartItems[index] = item.copy(quantity = item.quantity + 1)
                    },
                    onDecreaseQuantity = { index ->
                        val item = cartItems[index]
                        if (item.quantity > 1) {
                            cartItems[index] = item.copy(quantity = item.quantity - 1)
                        } else {
                            cartItems.removeAt(index)
                        }
                    },
                    onRemoveItem = { index ->
                        cartItems.removeAt(index)
                    }
                )
            }

            // --- FLIPKART STYLE FILTER & SORTING MODAL DIALOG ---
            if (showFilterSortModal) {
                FilterAndSortModal(
                    onDismiss = { showFilterSortModal = false },
                    onApplyFilters = { sortOption ->
                        showFilterSortModal = false
                        when (sortOption) {
                            "LowToHigh" -> topPicksProducts = topPicksProducts.sortedBy { it.price }
                            "HighToLow" -> topPicksProducts = topPicksProducts.sortedByDescending { it.price }
                            else -> {}
                        }
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Filters & Sorting Applied! 🎯")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun FilterAndSortModal(
    onDismiss: () -> Unit,
    onApplyFilters: (sortOption: String) -> Unit
) {
    var selectedSortOption by remember { mutableStateOf("Popularity") }
    var selectedCategoryIndex by remember { mutableIntStateOf(0) }
    var selectedBrandIndex by remember { mutableIntStateOf(0) }
    var selectedColorIndex by remember { mutableIntStateOf(0) }
    var selectedSizeIndex by remember { mutableIntStateOf(0) }
    var selectedDiscountIndex by remember { mutableIntStateOf(0) }

    val categories = listOf("All Items", "Hijab", "Abaya", "Burkha", "Clothes", "Beauty")
    val brands = listOf("All Brands", "Shafco Premium", "Dubai Boutique", "Karim Studio", "Center Point", "Ray-Ban")
    val colors = listOf("All Colors", "Dusty Pink", "Jet Black", "Navy Blue", "Maroon", "Emerald Green", "White")
    val sizes = listOf("All Sizes", "S", "M", "L", "XL", "XXL")
    val discounts = listOf("Any Discount", "10% or more", "20% or more", "30% or more", "50% or more")

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Filter & Sort Products",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                    }
                }

                HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // --- 1. SORT BY OPTIONS ---
                    Text("Sort By", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { selectedSortOption = "Popularity" }
                        ) {
                            RadioButton(
                                selected = selectedSortOption == "Popularity",
                                onClick = { selectedSortOption = "Popularity" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
                            )
                            Text("Popularity (Default)", fontSize = 12.sp, color = Color.Black)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { selectedSortOption = "LowToHigh" }
                        ) {
                            RadioButton(
                                selected = selectedSortOption == "LowToHigh",
                                onClick = { selectedSortOption = "LowToHigh" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
                            )
                            Text("Price: Low to High 💲", fontSize = 12.sp, color = Color.Black)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { selectedSortOption = "HighToLow" }
                        ) {
                            RadioButton(
                                selected = selectedSortOption == "HighToLow",
                                onClick = { selectedSortOption = "HighToLow" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
                            )
                            Text("Price: High to Low 💰", fontSize = 12.sp, color = Color.Black)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { selectedSortOption = "Rating" }
                        ) {
                            RadioButton(
                                selected = selectedSortOption == "Rating",
                                onClick = { selectedSortOption = "Rating" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
                            )
                            Text("Customer Rating (4★ & Above)", fontSize = 12.sp, color = Color.Black)
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

                    // --- 2. CATEGORY FILTERS ---
                    Text("Category", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories.size) { index ->
                            FilterChip(
                                selected = selectedCategoryIndex == index,
                                onClick = { selectedCategoryIndex = index },
                                label = { Text(categories[index], fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.Red,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFFFAFAFA),
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

                    // --- 3. BRAND FILTERS ---
                    Text("Brand", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(brands.size) { index ->
                            FilterChip(
                                selected = selectedBrandIndex == index,
                                onClick = { selectedBrandIndex = index },
                                label = { Text(brands[index], fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.Red,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFFFAFAFA),
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

                    // --- 4. COLOR FILTERS ---
                    Text("Color", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(colors.size) { index ->
                            FilterChip(
                                selected = selectedColorIndex == index,
                                onClick = { selectedColorIndex = index },
                                label = { Text(colors[index], fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.Red,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFFFAFAFA),
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

                    // --- 5. SIZE FILTERS ---
                    Text("Size", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(sizes.size) { index ->
                            FilterChip(
                                selected = selectedSizeIndex == index,
                                onClick = { selectedSizeIndex = index },
                                label = { Text(sizes[index], fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.Red,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFFFAFAFA),
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

                    // --- 6. DISCOUNT FILTERS ---
                    Text("Discount", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(discounts.size) { index ->
                            FilterChip(
                                selected = selectedDiscountIndex == index,
                                onClick = { selectedDiscountIndex = index },
                                label = { Text(discounts[index], fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.Red,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFFFAFAFA),
                                    labelColor = Color.Black
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color.Gray)
                    ) {
                        Text("Clear All", fontSize = 12.sp, color = Color.DarkGray)
                    }

                    Button(
                        onClick = { onApplyFilters(selectedSortOption) },
                        modifier = Modifier.weight(1f).height(44.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Apply Filters", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ShoppingCartDialog(
    cartItems: List<CartItemData>,
    onDismiss: () -> Unit,
    onIncreaseQuantity: (Int) -> Unit,
    onDecreaseQuantity: (Int) -> Unit,
    onRemoveItem: (Int) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingCart,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Shopping Bag (${cartItems.sumOf { it.quantity }})",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                    }
                }

                HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))

                if (cartItems.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Outlined.ShoppingCart,
                                contentDescription = null,
                                tint = Color.LightGray,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Your Shopping Bag is empty", fontSize = 14.sp, color = Color.Gray)
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(cartItems.size) { index ->
                            val item = cartItems[index]
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                                border = BorderStroke(0.5.dp, Color.LightGray)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = item.imageRes),
                                        contentDescription = item.name,
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.name,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black,
                                            maxLines = 1
                                        )
                                        Text(
                                            text = item.price,
                                            fontSize = 12.sp,
                                            color = Color.Red,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }

                                    // Quantity Controls
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IconButton(
                                            onClick = { onDecreaseQuantity(index) },
                                            modifier = Modifier.size(28.dp)
                                        ) {
                                            Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = Color.Black)
                                        }

                                        Text(
                                            text = "${item.quantity}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 4.dp)
                                        )

                                        IconButton(
                                            onClick = { onIncreaseQuantity(index) },
                                            modifier = Modifier.size(28.dp)
                                        ) {
                                            Icon(Icons.Default.Add, contentDescription = "Increase", tint = Color.Black)
                                        }

                                        IconButton(
                                            onClick = { onRemoveItem(index) },
                                            modifier = Modifier.size(28.dp)
                                        ) {
                                            Icon(Icons.Default.Delete, contentDescription = "Remove", tint = Color.Gray)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Proceed to Checkout", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfessionalTieredHeader(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onProfileClick: () -> Unit,
    onWishlistClick: () -> Unit = {},
    cartCount: Int = 0,
    onCartClick: () -> Unit = {},
    onFilterSortClick: () -> Unit = {}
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
                modifier = Modifier.height(40.dp).width(100.dp),
                contentScale = ContentScale.Fit
            )
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                HeaderIconWithLabel(Icons.Outlined.FavoriteBorder, "Wishlist", onClick = onWishlistClick)
                HeaderIconWithLabel(
                    icon = Icons.Outlined.ShoppingCart,
                    label = if (cartCount > 0) "Cart ($cartCount)" else "Cart",
                    onClick = onCartClick
                )
                HeaderIconWithLabel(Icons.Outlined.Person, "Profile", onClick = onProfileClick)
            }
        }

        // Search Bar Row with Filter/Sort Button on LEFT Side
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Filter & Sort Button (ON THE LEFT)
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFFFF0F0))
                    .border(0.5.dp, Color.Red, RoundedCornerShape(10.dp))
                    .clickable { onFilterSortClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Tune,
                    contentDescription = "Filter & Sort",
                    tint = Color.Red,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Search Input Field
            BasicTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .weight(1f)
                    .height(45.dp)
                    .background(Color(0xFFF5F5F5), RoundedCornerShape(10.dp))
                    .border(0.5.dp, Color.LightGray, RoundedCornerShape(10.dp)),
                singleLine = true,
                textStyle = LocalTextStyle.current.copy(fontSize = 13.sp, color = Color.Black),
                decorationBox = { innerTextField ->
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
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
        }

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

@Composable
fun HeaderIconWithLabel(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(imageVector = icon, contentDescription = label, modifier = Modifier.size(24.dp), tint = Color.Black)
        Text(label, fontSize = 10.sp, color = Color.Black)
    }
}

@Composable
fun WelcomePopupCard(
    onClose: () -> Unit,
    onLoginSignUpClick: () -> Unit,
    onMyOrdersClick: () -> Unit = {},
    onStoreLocationsClick: () -> Unit = {},
    onProfileDetailsClick: () -> Unit = {},
    onViewOrderDetailsClick: () -> Unit = {},
    onReviewsClick: () -> Unit = {},
    onNotificationPreferencesClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(240.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(10.dp),
        border = BorderStroke(1.dp, Color(0xFFF0F0F0))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Welcome Menu", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text("Access all screens & features", fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(vertical = 2.dp))
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { 
                    onClose()
                    onLoginSignUpClick() 
                },
                modifier = Modifier.fillMaxWidth().height(38.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("LOGIN | SIGN UP", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 1. My Profile Details
            TextButton(
                onClick = {
                    onClose()
                    onProfileDetailsClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("👤 My Profile Details", fontSize = 13.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                    Text(">", fontSize = 16.sp, color = Color.Gray)
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 2. My Orders
            TextButton(
                onClick = {
                    onClose()
                    onMyOrdersClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📦 My Orders History", fontSize = 13.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                    Text(">", fontSize = 16.sp, color = Color.Gray)
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 3. View Order Details & Tracking
            TextButton(
                onClick = {
                    onClose()
                    onViewOrderDetailsClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📄 Order Details (#SHF-982341)", fontSize = 13.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                    Text(">", fontSize = 16.sp, color = Color.Red)
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 4. Customer Reviews & Ratings
            TextButton(
                onClick = {
                    onClose()
                    onReviewsClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("⭐ Reviews & Ratings Page", fontSize = 13.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                    Text(">", fontSize = 16.sp, color = Color.Red)
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 5. Store Locations Map
            TextButton(
                onClick = {
                    onClose()
                    onStoreLocationsClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📍 Store Locations Map", fontSize = 13.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                    Text(">", fontSize = 16.sp, color = Color.Gray)
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            // 6. Notification Preferences
            TextButton(
                onClick = {
                    onClose()
                    onNotificationPreferencesClick()
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔔 Notification Preferences", fontSize = 13.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                    Text(">", fontSize = 16.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun HeroBannerSection() {
    Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
        Image(
            painter = painterResource(id = R.drawable.banner),
            contentDescription = "Promo Banner",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Row( 
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(5) { i ->
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(if (i == 0) Color.DarkGray else Color.LightGray))
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 12.dp),
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = Color.Black
    )
}

@Composable
fun StoryImageItem(
    name: String,
    price: String = "",
    imageRes: Int,
    onAddToBagClick: () -> Unit = {},
    onWishlistClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }
    var isAddedToBag by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(130.dp)
            .wrapContentHeight()
            .clickable { onProductClick() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Story Image with Top Right Heart Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { 
                        isFavorite = !isFavorite
                        onWishlistClick()
                    },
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

            // Name (Centered)
            Text(
                text = name,
                fontSize = 12.sp,
                color = Color.Black,
                maxLines = 1,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            // Price (Centered, Black)
            if (price.isNotEmpty()) {
                Text(
                    text = price,
                    fontSize = 12.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Add to Bag Button
            Button(
                onClick = {
                    isAddedToBag = true
                    onAddToBagClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isAddedToBag) Color(0xFF388E3C) else Color.Red
                ),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = if (isAddedToBag) "Added ✓" else "Add to Bag",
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
fun BeautyItem(
    name: String,
    imageRes: Int,
    onWishlistClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onProductClick() }
    ) {
        Card(
            modifier = Modifier
                .width(130.dp)
                .height(170.dp),
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { 
                        isFavorite = !isFavorite
                        onWishlistClick()
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .background(Color.White.copy(alpha = 0.85f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.DarkGray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
        Text(
            text = name,
            modifier = Modifier.padding(top = 8.dp),
            fontSize = 13.sp,
            color = Color.Black,
            fontFamily = Urbanist,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AccessoryItem(
    name: String,
    imageRes: Int,
    onWishlistClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onProductClick() }
    ) {
        Card(
            modifier = Modifier
                .width(130.dp)
                .height(170.dp),
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { 
                        isFavorite = !isFavorite
                        onWishlistClick()
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .background(Color.White.copy(alpha = 0.85f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.DarkGray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
        Text(
            text = name,
            modifier = Modifier.padding(top = 8.dp),
            fontSize = 13.sp, 
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontFamily = Urbanist,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ProductItem(
    name: String,
    price: String,
    imageRes: Int,
    onAddToBagClick: () -> Unit = {},
    onWishlistClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }
    var isAddedToBag by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(160.dp)
            .wrapContentHeight()
            .clickable { onProductClick() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Product Image with Top Right Heart Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { 
                        isFavorite = !isFavorite
                        onWishlistClick()
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .background(Color.White.copy(alpha = 0.85f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.DarkGray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Product Name (Centered)
            Text(
                text = name,
                fontSize = 13.sp,
                color = Color.Black,
                maxLines = 1,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            // Product Price (Centered, Black)
            Text(
                text = price,
                fontSize = 13.sp,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Add to Bag Button (Clickable with State & Callback)
            Button(
                onClick = {
                    isAddedToBag = true
                    onAddToBagClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isAddedToBag) Color(0xFF388E3C) else Color.Red
                ),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = if (isAddedToBag) "Added ✓" else "Add to Bag",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun CategoryCircle(
    name: String,
    price: String = "",
    imageRes: Int,
    onAddToBagClick: () -> Unit = {},
    onWishlistClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }
    var isAddedToBag by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(130.dp)
            .clickable { onProductClick() }
    ) {
        // Parent Box for Circle Image + Unclipped Heart Icon
        Box(
            modifier = Modifier.size(100.dp),
            contentAlignment = Alignment.Center
        ) {
            // Circle Image
            Image(
                painter = painterResource(id = imageRes), 
                contentDescription = name, 
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(Color(0xFFFDF2F2)),
                contentScale = ContentScale.Crop
            )

            // Heart Badge (Top Right, perfectly unclipped)
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 2.dp, y = (-2).dp)
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(0.5.dp, Color.LightGray, CircleShape)
                    .clickable { 
                        isFavorite = !isFavorite
                        onWishlistClick()
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.DarkGray,
                    modifier = Modifier.size(15.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Name (Centered)
        Text(
            text = name,
            fontSize = 12.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.fillMaxWidth()
        )

        // Price (Centered, Black)
        if (price.isNotEmpty()) {
            Text(
                text = price,
                fontSize = 12.sp,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Add to Bag Button (Clickable with State & Callback)
        Button(
            onClick = {
                isAddedToBag = true
                onAddToBagClick()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isAddedToBag) Color(0xFF388E3C) else Color.Red
            ),
            shape = RoundedCornerShape(6.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = if (isAddedToBag) "Added ✓" else "Add to Bag",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun BrandsGridDisplay(brandImages: List<Int>) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        brandImages.chunked(4).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { imageRes ->
                    Card(
                        modifier = Modifier.weight(1f).height(60.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                        border = BorderStroke(0.5.dp, Color.LightGray),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Image(
                                painter = painterResource(id = imageRes),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().padding(8.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                }
            }
        }
    }
}

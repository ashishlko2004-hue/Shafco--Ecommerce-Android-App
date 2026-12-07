package com.example.shafco.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shafco.R
import com.example.shafco.ui.theme.theme.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Dynamic Selected Product State
    var selectedProductName by remember { mutableStateOf("Hijab Instant Marsha Casual") }
    var selectedProductPrice by remember { mutableStateOf("Rp 250.55") }
    var selectedProductImageRes by remember { mutableIntStateOf(R.drawable.productdetails) }
    NavHost(
        navController = navController,
        startDestination = "signin"
    )
    {
        // 1. Sign In
        composable("signin") {
            SignInScreen(
                onSignUpClick = { navController.navigate("signup") },
                onForgotPasswordClick = { navController.navigate("forgot_password") },
                onSignInClick = {
                    navController.navigate("home") {
                        popUpTo("signin") { inclusive = true }
                    }
                }
            )
        }

        // 2. Sign Up
        composable("signup") {
            CreateAccountScreen(
                onSignInClick = { navController.popBackStack() },
                onSignUpClick = { navController.navigate("personal_details") }
            )
        } 
        // 3. Personal Details
        composable("personal_details") {
            PersonalDetailsScreen(
                onComplete = { navController.navigate("otp_code") }
            )
        }
        // 4. Forgot Password
        composable("forgot_password") {
            ForgotPasswordScreen(
                onClose = { navController.popBackStack() },
                onSendOtp = { email -> navController.navigate("otp_code") }
            )
        }
        // 5. OTP Code
        composable("otp_code") {
            OtpCodeScreen(
                email = "user@example.com",
                onBackClick = { navController.popBackStack() },
                onContinueClick = { navController.navigate("new_password") }
            )
        }


        // 6. New Password
        composable("new_password") {
            NewPasswordScreen(
                onClose = { navController.popBackStack() },
                onUpdatePassword = { navController.navigate("all_done") }
            )
        }

        // 7. Success Screen
        composable("all_done") {
            AllDoneScreen(
                onClose = { navController.popBackStack() },
                onGoToHomepage = {
                    navController.navigate("home") {
                        popUpTo("signin") { inclusive = true }
                    }
                }
            )
        }

        // 8. Main Home Page
        composable("home") {
            LoginHomePage(
                onLoginSignUpClick = {
                    navController.navigate("signin") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onWishlistClick = {
                    navController.navigate("wishlist")
                },
                onMyOrdersClick = {
                    navController.navigate("my_orders")
                },
                onStoreLocationsClick = {
                    navController.navigate("map_view")
                },
                onProfileDetailsClick = {
                    navController.navigate("profile_details")
                },
                onViewOrderDetailsClick = {
                    navController.navigate("view_details")
                },
                onReviewsClick = {
                    navController.navigate("reviews")
                },
                onNotificationPreferencesClick = {
                    navController.navigate("notification_preferences")
                },
                onProductClick = { name, price, imageRes ->
                    selectedProductName = name
                    selectedProductPrice = price
                    selectedProductImageRes = imageRes
                    navController.navigate("product_details")
                }
            )
        }

        // 9. Wishlist Page
        composable("wishlist") {
            Wishlist(
                onProfileClick = {
                    navController.navigate("profile_details")
                }
            )
        }

        // 10. My Orders Page
        composable("my_orders") {
            MyOrderScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onCancelOrderClick = {
                    navController.navigate("cancel_order")
                },
                onViewDetailsClick = {
                    navController.navigate("view_details")
                }
            )
        }

        // 11. Cancel Order Page
        composable("cancel_order") {
            CancelOrder(
                onBackClick = {
                    navController.popBackStack()
                },
                onCancelConfirmClick = {
                    navController.navigate("my_orders") {
                        popUpTo("my_orders") { inclusive = true }
                    }
                }
            )
        }

        // 12. View Details Page
        composable("view_details") {
            ViewDetails(
                onBackClick = {
                    navController.popBackStack()
                },
                onCancelOrderClick = {
                    navController.navigate("cancel_order")
                },
                onReviewsClick = {
                    navController.navigate("reviews")
                },
                onReturnOrderClick = {
                    navController.navigate("return_order")
                }
            )
        }

        // 13. Map View Screen (Store Outlets & Markers)
        composable("map_view") {
            MapViewScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 14. Profile Details Screen
        composable("profile_details") {
            com.example.shafco.ui.theme.ProfileDetailsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveChangesClick = {
                    navController.popBackStack()
                },
                onNotificationPreferencesClick = {
                    navController.navigate("notification_preferences")
                },
                onPaymentMethodClick = {
                    navController.navigate("payment_method")
                },
                onSecurityPasswordClick = {
                    navController.navigate("security_password")
                }
            )
        }

        // 15. Notification Preferences Screen (Image & Options)
        composable("notification_preferences") {
            NotificationPreferances(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 16. Customer Reviews & Ratings Screen
        composable("reviews") {
            ReviewsScreen(
                onBackClick = {
                    navController.popBackStack()

                }
            )
        }

        // 17. Flipkart Style Product Details Screen (Dynamic per product tapped)
        composable("product_details") {
            ProductDetailsScreen(
                productName = selectedProductName,
                productPrice = selectedProductPrice,
                imageRes = selectedProductImageRes,
                onBackClick = {
                    navController.popBackStack()
                },
                onReviewsClick = {
                    navController.navigate("reviews")
                },
                onAddToCartClick = {
                    navController.popBackStack()
                },
                onBuyNowClick = {
                    navController.navigate("checkout_payment")
                }
            )
        }

        // 18. Saved Payment Methods Screen
        composable("payment_method") {
            PaymentMethod(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 19. Security & Change Password Screen
        composable("security_password") {
            SecurityAndPasswordScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 20. Checkout & Payment Screen (paymentimg.png)
        composable("checkout_payment") {
            CheckoutPaymentScreen(
                productName = selectedProductName,
                productPrice = selectedProductPrice,
                onBackClick = {
                    navController.popBackStack()
                },
                onPayAndPlaceOrderClick = {
                    navController.navigate("order_placed") {
                        popUpTo("home") { inclusive = false }
                    }
                },
                onAddNewAddressClick = {
                    navController.navigate("add_address")
                }
            )
        }

        // 21. Order Placed Success Screen
        composable("order_placed") {
            OrderPlacedScreen(
                orderId = "#SHF-982341",
                onTrackOrderClick = {
                    navController.navigate("view_details") {
                        popUpTo("home") { inclusive = false }
                    }
                },
                onContinueShoppingClick = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        // 22. Return Order Request Screen
        composable("return_order") {
            ReturnOrder(
                orderId = "#SHF-982341",
                productName = selectedProductName,
                productPrice = selectedProductPrice,
                onBackClick = {
                    navController.popBackStack()
                },
                onReturnSubmitClick = {
                    navController.navigate("my_orders") {
                        popUpTo("my_orders") { inclusive = true }
                    }
                }
            )
        }

        // 23. Add New Delivery Address Screen
        composable("add_address") {
            AddNewAddressScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onAddressSaved = { newAddress ->
                    navController.popBackStack()
                }
            )
        }
    }
}

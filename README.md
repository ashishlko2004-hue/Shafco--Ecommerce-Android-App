# 🛍️ Shafco – Full-Featured E-Commerce Android Application

A modern, production-grade **E-Commerce Android Application** built using **100% Kotlin** and **Jetpack Compose (Material 3)** following the **MVVM (Model-View-ViewModel)** architectural pattern.

---

## 📱 App Overview & Key Features

* **Authentication & User Onboarding (7 Screens):**
  - Sign In, Sign Up, Personal Details Onboarding, Forgot Password, 4-digit OTP Verification, Real-time Password Mismatch Detection, and Success Confirmation.
* **Product Catalog & Discovery Feed:**
  - Hero Banner Slider, Top Picks, Discover by Category, Explore by Brand, Top Stories, Beauty, Accessories.
  - Interactive Wishlist Heart Toggle & Dedicated Wishlist Screen.
* **Flipkart-Style Dynamic Product Details:**
  - Dynamic Hero Product Image (`productdetails.png`), Title, Price, Discount (`28% OFF`), `4.9 ★` Ratings.
  - Interactive Color Chips (Dusty Pink, Jet Black, Navy Blue, Maroon) & Size Selectors (S, M, L, XL).
  - Add to Bag & Buy Now instant checkout trigger.
* **Interactive Shopping Bag & State Management:**
  - Live Shopping Bag dialog with `+` / `-` quantity controls, item removal, live total calculation, and header cart badge counter (`Cart (1)`).
* **Checkout, Payment & Live GPS Location Tracking:**
  - Integrated **Google Maps SDK (`maps-compose`)** with an **Auto GPS Location Tracker** to detect live device coordinates and select delivery addresses on an interactive India Map.
  - Add New Delivery Address form with Home 🏠, Work 💼, Other 📍 address type tags.
  - Multi-method Payment Options (Visa Card, Cash on Delivery, UPI / Instant QR Payment).
  - **Order Placed Success Screen** featuring animated success badge, Order ID `#SHF-982341`, estimated delivery date, and live Order Tracking link.
* **Order Lifecycle & Customer Service:**
  - **Order Tracking Timeline:** Vertical progress tracker (Placed ➔ Packed ➔ Out for Delivery ➔ Delivered).
  - **Cancel Order Request:** Cancellation reasons dropdown & description input.
  - **Return / Refund Request:** Return reasons, Full Refund vs Item Replacement preference, and Photo/Video proof upload.
* **Google Maps Store Outlets:**
  - Interactive Google Map displaying store location markers with top-aligned vertical scrollable store cards column.
* **Profile & Advanced Security Settings:**
  - Interactive Gallery Profile Photo Picker with fallback to Unknown User Avatar (`Icons.Default.Person`).
  - Saved Payment Credit Card Widgets (Visa & Mastercard with Gold Chip simulation).
  - Security & Change Password screen (Two-Factor 2FA, Biometric Fingerprint lock, Login alerts).
  - Customer Reviews & Ratings page with rating breakdown progress bars & review submission modal.

---

## 🛠️ Technical Stack & Architecture

- **Language:** Kotlin (100%)
- **UI Framework:** Jetpack Compose & Material 3
- **Architecture:** MVVM (Model-View-ViewModel with Unidirectional Data Flow)
- **Navigation:** Navigation Compose (`NavHost`)
- **Database & Persistence:** Room Database (`@Entity`, `@Dao`, Coroutines Flow & Repository Pattern)
- **Maps & Location:** Google Maps SDK (`maps-compose`, `play-services-maps`)
- **Image Loading:** Coil (`AsyncImage`)
- **Async Execution:** Kotlin Coroutines & StateFlow

---

## 📂 Project Structure

```text
com.example.shafco
 ├── data
 │    └── local
 │         ├── AppDatabase.kt        # Room Database Singleton
 │         ├── CartDao.kt            # Room DAO with Flow & Suspend Queries
 │         ├── CartEntity.kt         # SQLite Table Entity
 │         └── CartRepository.kt     # Repository Pattern
 ├── navigation
 │    └── AppNavigation.kt         # Centralized Navigation (23 Routes)
 └── ui
      └── theme
           ├── ProfileDetails.kt    # User Profile & Address Manager
           └── theme
                ├── AddNewAddressScreen.kt
                ├── AddressMapLocationPicker.kt
                ├── CheckoutPaymentScreen.kt
                ├── LoginUI.kt                # Home Shopping Feed & Cart
                ├── MapViewScreen.kt          # Google Maps Store Outlets
                ├── MyOrder.kt                # Orders History & Status Badges
                ├── OrderPlacedScreen.kt      # Order Success Confirmation
                ├── PaymentMethod.kt          # Saved Credit Cards & Wallets
                ├── ProductDetailsScreen.kt   # Flipkart-style Product Details
                ├── ReturnOrder.kt            # Return/Refund Request
                ├── ReviewsScreen.kt          # Customer Ratings & Reviews
                ├── SecurityAndPasswordScreen.kt
                └── ViewDetails.kt            # Order Tracking Timeline
```

---

## 🚀 How to Build and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/Shafco-Ecommerce-Android-App.git
   ```
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Sync project with Gradle files (`gradle_sync`).
4. Select an Android Emulator or physical device (Android 7.0 / API 24+ recommended).
5. Click **Run ▶** (Shift + F10).

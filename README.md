# Richas — modern e-commerce Android application

**Richas** is an elegant, modern e-commerce Android application built with **Kotlin** and **Jetpack Compose**. Designed as a high-end luxury saree and ethnic wear boutique ("Atelier"), the app offers an intuitive shopping experience for hand-woven silk sarees, designer drapes, ethnic ensembles, and accessories. It includes interactive drape/blouse sizing, seamless cart & promo checkout, user profile management, and adaptive layout support for mobile and tablet devices.

---

## 🌟 Key Features

### 🥻 Saree & Ethnic Collection Browsing
* **Curated Home Feed:** Showcases featured handcrafted sarees, seasonal banners ("Festive Edit / Autumn Edit"), category filters, and quick search.
* **Boutique Catalog:** Comprehensive saree catalog with real-time search, category filtering (Silk Sarees, Organza & Chiffon, Handloom Knitwear, Accessories & Silk Scarves), and sorting (Featured, Price: Low to High, Price: High to Low, Top Rated).
* **Grid & List View Toggle:** Switch seamlessly between a high-fashion two-column grid layout and a detailed single-column list view.

### 🪡 Product Customization & Fabric Details
* **Blouse & Garment Size Selection:** Choose blouse/drape sizes (`XS`, `S`, `M`, `L`, `XL`) and inspect weave, fabric composition, and care instructions.
* **Rich Visual Media:** High-resolution saree imagery loaded asynchronously with Coil, with local fallback drawable rendering.
* **Wishlist Curation:** Tap the heart icon to save favorite sarees and ethnic pieces.

### 🛒 Cart, Promo Codes & Checkout
* **Cart Management:** Manage selected sarees, adjust quantities, view itemized price breakdowns, and track subtotal/total calculations.
* **Promo Code Discounts:** Apply promo code `AUTUMN25` for an instant 25% discount.
* **Order Placement:** Simulated instant checkout generating digital order receipts (`RCH-XXXX`).

### 👤 Profile & User Form
* **User Profile Form:** Edit member details including Full Name, Age, Shipping Address, and Email with real-time avatar initial updates.
* **Saved Sarees Wishlist:** Horizontal scrollable carousel of curated saved pieces.
* **Order History:** Track past saree orders, order dates, piece counts, total amounts, and delivery status.
* **Theme Preferences:** Toggle between light (Alabaster) and dark (Evening Espresso) aesthetic modes.
* **Preferred Blouse / Garment Size:** Set and save a preferred size default.

### 📱 Adaptive Layout & Modern UI
* **Adaptive Navigation:** Bottom `NavigationBar` for handheld phones, dynamically transitioning to a side `NavigationRail` on tablet/wide screens (600dp+).
* **Edge-to-Edge Experience:** Seamless integration with status and navigation bar insets (`enableEdgeToEdge()`).
* **Modal Sheets:** Material 3 bottom sheets for filtering/sorting catalog items and viewing Atelier notifications.

---

## 🏗️ Architecture & Technology Stack

* **Language:** [Kotlin](https://kotlinlang.org/) 2.x
* **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) with [Material Design 3](https://m3.material.io/)
* **Architecture Pattern:** Unidirectional Data Flow (UDF) with `ViewModel` and `StateFlow`
* **Navigation:** Jetpack Navigation Compose with top-level route state preservation
* **Image Loading:** [Coil](https://coil-kt.github.io/coil/) (`coil-compose`)
* **Asynchronous Operations:** Kotlin Coroutines & `StateFlow`
* **Testing:** JUnit 4, Robolectric, AndroidX Compose UI Test, Espresso

---

## 📁 Project Structure

```
app/src/main/java/com/example/
├── MainActivity.kt                      # Entry Activity, Edge-to-Edge, Navigation & Adaptive Layout Scaffold
├── data/
│   └── RichasCatalog.kt                 # Saree catalog dataset, cart state, order records, & notifications
├── model/
│   └── Product.kt                       # Data models (Product, ProductCategory, CartItem, OrderRecord, etc.)
├── ui/
│   ├── RichasViewModel.kt               # Central ViewModel managing UI State, cart, favorites, and profile
│   ├── components/
│   │   ├── RichasComponents.kt          # Reusable UI components (TopAppBar, SearchBar, ProductCards, BottomNav)
│   │   └── RichasBottomSheets.kt        # Filter/Sort and Notifications Bottom Sheets
│   ├── screens/
│   │   ├── HomeScreen.kt                # Featured sarees, search bar, seasonal banner & categories
│   │   ├── ShopScreen.kt                # Saree catalog with grid/list toggles & sorting
│   │   ├── ProductDetailScreen.kt       # Detailed view with weave, fabric care, size selection & add-to-cart
│   │   ├── CartScreen.kt                # Cart summary, promo code calculation & order modal
│   │   └── ProfileScreen.kt             # Personal user form, saved wishlist carousel, order history & preferences
│   └── theme/
│       ├── Color.kt                     # Material 3 light & dark palette definitions
│       ├── Theme.kt                     # Application theme configuration (RichasTheme)
│       └── Type.kt                      # Typography & Faustina serif font family
```

---

## 🚀 Getting Started

### Prerequisites
* **Android Studio:** Ladybug (2024.2.1) or newer
* **JDK:** Java 11 or higher
* **Android SDK:** Compile SDK 36, Min SDK 24

### Building & Running
```bash
# Build Debug APK
./gradlew assembleDebug

# Run Unit Tests
./gradlew testDebugUnitTest
```

---

## 🧪 Testing

The codebase includes unit and Robolectric tests covering ViewModel state, product catalog logic, and UI state:

```bash
./gradlew test
```

---

## 📄 License
This project is maintained under standard application development terms.

## 📱 Download APK

[![Download Latest APK](https://img.shields.io/github/v/release/sendipayan/Richas_app?label=Download%20Latest%20APK&style=for-the-badge)](https://github.com/sendipayan/Richas_app/releases/latest/download/app-release.apk)

# FoodShop - Grocery Shopping Mobile App

A modern, clean grocery shopping mobile app built with Kotlin and Jetpack Compose following MVVM architecture.

## Features

### Screen 1: Splash Screen
- Purple gradient background with curved waves
- Green circular logo with "D" icon
- Centered white rounded card with delivery information
- "Order Now" button (green) and "Dismiss" text button

### Screen 2: Categories Screen
- Search bar with magnifying glass icon
- Grid layout of category cards showing:
  - Vegetables (43 items)
  - Fruits (32 items)
  - Bread (22 items)
  - Sweets (56 items)
  - Pasta (25 items)
  - Drinks (48 items)
- Bottom navigation bar with 3 icons

### Screen 3: Products List (Vegetables)
- Search functionality
- Horizontal filter chips (Cabbage and lettuce, Cucumbers and tomatoes, etc.)
- Vertical product list with:
  - Product image
  - Product name and price
  - Favorite toggle button
  - Add to cart button (green)
- Bottom navigation bar

## Design Characteristics

- **Color Scheme**: Purple accent color (#7C3AED), green buttons (#22C55E)
- **Typography**: Bold titles, clean sans-serif fonts
- **Elements**: Rounded corners (12-16dp), soft card shadows
- **Style**: Modern, minimalistic, high contrast, large images

## Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture:

```
app/
├── data/
│   ├── Models.kt           # Data classes (Category, Product, FilterChip)
│   └── DataRepository.kt   # Sample data provider
├── viewmodel/
│   ├── CategoriesViewModel.kt  # Categories screen logic
│   └── ProductsViewModel.kt    # Products screen logic
├── ui/
│   ├── screens/
│   │   ├── SplashScreen.kt
│   │   ├── CategoriesScreen.kt
│   │   └── ProductsScreen.kt
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   └── Theme.kt
│   └── Navigation.kt       # Navigation setup
└── MainActivity.kt
```

## Technologies Used

- **Kotlin** - Programming language
- **Jetpack Compose** - Modern UI toolkit
- **Material Design 3** - Design system
- **Navigation Compose** - Screen navigation
- **ViewModel** - Lifecycle-aware state management
- **StateFlow** - Reactive state handling
- **Coil** - Image loading (ready for future use)

## Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- JDK 11 or later
- Android SDK (API 26+)

### Running the App

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Select an emulator or connect a physical device
4. Click the "Run" button or press Shift+F10

## Project Structure Details

### Data Layer
- **Models.kt**: Contains data classes for Category, Product, and FilterChip
- **DataRepository.kt**: Provides sample data for categories and products

### ViewModel Layer
- **CategoriesViewModel**: Manages categories list and search functionality
- **ProductsViewModel**: Manages products list, filters, and favorites

### UI Layer
- **SplashScreen**: Landing screen with delivery information
- **CategoriesScreen**: Grid of product categories with search
- **ProductsScreen**: List of products with filters and search
- **Navigation**: Handles screen transitions and routing

### Theme
- **Color.kt**: Purple and green color palette
- **Type.kt**: Typography definitions
- **Theme.kt**: Material Design 3 theme configuration

## Navigation Flow

```
Splash Screen → Categories Screen → Products Screen
     ↓                ↑                    ↑
  (Order Now)    (Back Button)       (Back Button)
     ↓
Categories Screen
```

## Key Features Implemented

✅ Purple gradient splash screen with centered card
✅ Categories grid with colorful icons
✅ Search functionality on both categories and products
✅ Filter chips for product categorization
✅ Favorite toggle for products
✅ Add to cart functionality (UI ready)
✅ Bottom navigation bar
✅ Smooth navigation between screens
✅ MVVM architecture with ViewModels
✅ State management with StateFlow
✅ Material Design 3 components
✅ Rounded corners and modern styling

## Future Enhancements

- [ ] Implement shopping cart functionality
- [ ] Add user profile management
- [ ] Integrate with backend API
- [ ] Add product detail screen
- [ ] Implement order placement
- [ ] Add payment integration
- [ ] Real product images with Coil
- [ ] Dark theme support
- [ ] Animations and transitions

## License

This project is created for educational purposes.

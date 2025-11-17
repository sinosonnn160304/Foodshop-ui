# FoodShop Project Structure

## Complete File Tree

```
FoodShop/
├── app/
│   ├── build.gradle.kts                    # Dependencies and build configuration
│   └── src/main/java/com/example/foodshop/
│       ├── MainActivity.kt                 # App entry point
│       │
│       ├── data/                          # Data Layer
│       │   ├── Models.kt                  # Category, Product, FilterChip models
│       │   └── DataRepository.kt          # Sample data provider
│       │
│       ├── viewmodel/                     # ViewModel Layer (MVVM)
│       │   ├── CategoriesViewModel.kt     # Categories screen state management
│       │   └── ProductsViewModel.kt       # Products screen state management
│       │
│       └── ui/                            # UI Layer
│           ├── Navigation.kt              # App navigation setup
│           │
│           ├── screens/                   # Screen Composables
│           │   ├── SplashScreen.kt        # Screen 1: Purple gradient + delivery card
│           │   ├── CategoriesScreen.kt    # Screen 2: Grid of categories
│           │   └── ProductsScreen.kt      # Screen 3: Products list with filters
│           │
│           └── theme/                     # Material Design 3 Theme
│               ├── Color.kt               # Purple & green color palette
│               ├── Type.kt                # Typography styles
│               └── Theme.kt               # Theme configuration
│
└── README.md                              # Project documentation
```

## Screen Flow

```
┌─────────────────┐
│  SplashScreen   │  Purple gradient background
│                 │  Green circular "D" logo
│  [Order Now]    │  White rounded card
│  [Dismiss]      │  Delivery information
└────────┬────────┘
         │ Both buttons navigate to:
         ↓
┌─────────────────┐
│ CategoriesScreen│  Search bar
│                 │  2-column grid:
│ [🥬 Vegetables] │  - Vegetables (43)
│ [🍎 Fruits]     │  - Fruits (32)
│ [🍞 Bread]      │  - Bread (22)
│ [🍰 Sweets]     │  - Sweets (56)
│ [🍝 Pasta]      │  - Pasta (25)
│ [☕ Drinks]     │  - Drinks (48)
│                 │
│ [≡] [🛒] [👤]  │  Bottom navigation
└────────┬────────┘
         │ Click any category:
         ↓
┌─────────────────┐
│ ProductsScreen  │  Search bar
│  "Vegetables"   │  Filter chips:
│                 │  [Cabbage] [Tomatoes]...
│ ┌─────────────┐│
│ │🥬 Lettuce   ││  Product list:
│ │$1.10 /kg ♡+││  - Image placeholder
│ └─────────────┘│  - Name & price
│ ┌─────────────┐│  - Favorite ♡
│ │🥦 Cauliflower│  - Add to cart +
│ │$1.85 /kg ♡+││
│ └─────────────┘│
│                 │
│ [≡] [🛒] [👤]  │  Bottom navigation
└─────────────────┘
```

## Architecture Pattern: MVVM

```
┌─────────────────────────────────────────────┐
│                   VIEW                       │
│  (Composable UI - SplashScreen, etc.)       │
│  - Displays UI                               │
│  - Reacts to state changes                   │
└──────────────────┬──────────────────────────┘
                   │ observes StateFlow
                   ↓
┌─────────────────────────────────────────────┐
│                VIEWMODEL                     │
│  (CategoriesViewModel, ProductsViewModel)   │
│  - Manages UI state                          │
│  - Business logic                            │
│  - Exposes StateFlow                         │
└──────────────────┬──────────────────────────┘
                   │ fetches data
                   ↓
┌─────────────────────────────────────────────┐
│                  MODEL                       │
│  (DataRepository, Models)                    │
│  - Data classes                              │
│  - Data operations                           │
│  - Sample data                               │
└─────────────────────────────────────────────┘
```

## Key Components

### 1. Data Models (app/data/Models.kt)
```kotlin
Category(id, name, itemCount, imageUrl)
Product(id, name, price, unit, imageUrl, categoryId, isFavorite)
FilterChip(id, label, isSelected)
```

### 2. ViewModels
```kotlin
CategoriesViewModel:
  - categories: StateFlow<List<Category>>
  - searchQuery: StateFlow<String>
  - updateSearchQuery(query)
  - getFilteredCategories()

ProductsViewModel:
  - products: StateFlow<List<Product>>
  - filters: StateFlow<List<FilterChip>>
  - searchQuery: StateFlow<String>
  - loadProducts(categoryId)
  - toggleFilter(filterId)
  - toggleFavorite(productId)
```

### 3. Navigation Routes
```kotlin
Screen.Splash → "splash"
Screen.Categories → "categories"
Screen.Products → "products/{categoryId}/{categoryName}"
```

## Color Palette

### Purple (Primary)
- Purple700: #6D28D9 (Gradient top)
- Purple600: #7C3AED (Primary color)
- Purple500: #8B5CF6 (Gradient bottom)
- Purple80: #D0BCFF (Container)

### Green (Secondary)
- Green500: #22C55E (Buttons, logo)
- Green400: #4ADE80 (Lighter accent)
- Green600: #16A34A (Darker accent)

### Neutrals
- BackgroundLight: #F8F9FA
- SurfaceLight: #FFFFFF
- SurfaceGray: #F3F4F6
- TextPrimary: #1F2937
- TextSecondary: #6B7280
- TextLight: #9CA3AF

## Running the App

1. **Open in Android Studio**
   - File → Open → Select FoodShop folder

2. **Sync Gradle**
   - Wait for "Gradle sync" to complete
   - Dependencies will be downloaded

3. **Run**
   - Select device/emulator
   - Click Run button (▶️)
   - App will launch showing Splash Screen

## Testing Navigation

1. Launch app → See Splash Screen with purple gradient
2. Click "Order Now" or "Dismiss" → Navigate to Categories
3. Click any category (e.g., Vegetables) → Navigate to Products
4. Use search bars to filter items
5. Click filter chips to toggle selection
6. Click heart icon to favorite products
7. Click + button to add to cart (UI only)

## State Management

- **StateFlow**: Reactive state updates
- **collectAsState()**: Observe StateFlow in Composables
- **MutableStateFlow**: Mutable state in ViewModels
- **viewModelScope**: Coroutine scope for ViewModels

## Design Principles

✓ Material Design 3 components
✓ Rounded corners (12-24dp)
✓ Soft shadows (2-8dp elevation)
✓ High contrast colors
✓ Purple accent throughout
✓ Green for actions
✓ Clean, minimalistic layout
✓ Large, friendly icons
✓ Responsive touch targets (40dp+)

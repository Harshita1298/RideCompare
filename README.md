# 🚀 RideCompare — Compare Rides Instantly 🇮🇳

**RideCompare** is a smart Android application that allows users to compare ride prices across multiple providers like **Uber, Ola, Rapido, and inDrive** on a single screen. No more switching between apps—save time and money by finding the cheapest ride instantly!

---

## 🌟 Key Features

| Feature | Details |
|---|---|
| 🔍 **Live Comparison** | View options from Uber, Ola, Rapido, and inDrive side-by-side. |
| 🗺️ **Free Map Picker** | Integrated OpenStreetMap (OSM) for location selection (100% Free). |
| 🏍️ **Vehicle Filters** | Specific filters for Bike, Auto, Mini, Sedan, and SUV. |
| 🎁 **Exclusive Offers** | Access special coupons and deals for RideCompare users. |
| 👤 **User Profile** | Full registration flow with Name, DOB, and Address. |
| 🔑 **Auth Flow** | Secure Login, Registration, and Forgot Password features. |
| 📍 **Smart Location** | Automatically detects current location using GPS. |
| ⚡ **No Google Fees** | Uses OSMDroid to avoid billing and API key requirements. |

---

## 📸 App Flow

1. **Splash Screen:** App introduction.
2. **Main Screen:** Enter Pickup and Drop locations (or select from Map).
3. **Compare Screen:** View all available rides sorted by price and ETA.
4. **Offers Screen:** Browse exclusive deals and promo codes (Login required).
5. **Profile Screen:** Manage personal details and Logout.

---

## 🛠️ Tech Stack & Libraries

- **Language:** Java
- **UI:** Material Design Components, RecyclerView, CardView
- **Maps:** OpenStreetMap (osmdroid) — *Free alternative to Google Maps*
- **Location:** Google Play Services Location (FusedLocationProvider)
- **Networking:** Retrofit & OkHttp (Ready for real API integration)
- **Storage:** SharedPreferences (User session management)

---

## 🚀 How to Run the Project

1. **Clone the Repo:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/RideCompare.git
   ```
2. **Open in Android Studio:**
   - Go to `File > Open` and select the project folder.
3. **Sync Gradle:**
   - Android Studio will automatically download all dependencies.
4. **Run:**
   - Click `Run > Run 'app'` or connect your physical device.

*Note: This project uses OpenStreetMap, so no Google Maps API key is required. Everything works out-of-the-box!*

---

## 📂 Project Structure

- `com.ridecompare.MainActivity`: Search and location selection.
- `com.ridecompare.CompareActivity`: Price comparison logic and sorting.
- `com.ridecompare.MapPickerActivity`: OpenStreetMap based location picking.
- `com.ridecompare.LoginActivity / RegisterActivity`: User Authentication flow.
- `com.ridecompare.utils.PriceCalculator`: Simulated fare calculation engine.

---

## 🤝 Contributing
Contributions are welcome! If you'd like to integrate real APIs or add new features, please **Fork** the repo and submit a **Pull Request**.

---

## 👤 Developed By
**Harshita Gupta**  
*Helping users save time and money on every ride.* 🚀

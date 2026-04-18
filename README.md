# 🚀 RideCompare — Sabse Sasta Ride, Ek Jagah 🇮🇳

**RideCompare** ek smart Android application hai jo users ko **Uber, Ola, Rapido, aur inDrive** ke prices ek hi screen par compare karne mein madad karta hai. Ab aapko har app alag se kholne ki zaroorat nahi — bas destination daalo aur sabse sasti ride chunno!

---

## 🌟 Key Features

| Feature | Details |
|---|---|
| 🔍 **Live Comparison** | Uber, Ola, Rapido, inDrive ke options ek saath dekho |
| 🗺️ **Free Map Picker** | OpenStreetMap (OSM) integration — select location on map (100% Free) |
| 🏍️ **Vehicle Filters** | Bike, Auto, Mini, Sedan, aur SUV ke liye alag filters |
| 🎁 **Exclusive Offers** | RideCompare users ke liye special coupons aur deals |
| 👤 **User Profile** | Personal details (Name, DOB, Address) ke saath registration |
| 🔑 **Auth Flow** | Login, Registration, aur Forgot Password features |
| 📍 **Smart Location** | GPS se current location automatically detect kare |
| ⚡ **No Google Fees** | OSM use karne ki wajah se koi billing ya API key ka chakkar nahi |

---

## 📸 App Flow

1. **Splash Screen:** App ka intro.
2. **Main Screen:** Pickup aur Drop location dalein (ya Map se select karein).
3. **Compare Screen:** Sabhi available rides ki list prices aur ETA ke saath.
4. **Offers Screen:** Exclusive deals aur promo codes (Login required).
5. **Profile Screen:** User settings aur Logout option.

---

## 🛠️ Tech Stack & Libraries

- **Language:** Java
- **UI:** Material Design Components, RecyclerView, CardView
- **Maps:** OpenStreetMap (osmdroid) — *Free alternative to Google Maps*
- **Location:** Google Play Services Location (FusedLocationProvider)
- **Networking:** Retrofit & OkHttp (Ready for real API integration)
- **Storage:** SharedPreferences (for User Session)

---

## 🚀 How to Run the Project

1. **Clone the Repo:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/RideCompare.git
   ```
2. **Open in Android Studio:**
   - `File > Open` par jayein aur project folder select karein.
3. **Sync Gradle:**
   - Android Studio automatically dependencies download karega.
4. **Run:**
   - `Run > Run 'app'` par click karein ya apne device ko connect karein.

*Note: Is project mein OpenStreetMap use kiya gaya hai, isliye aapko Google Maps API key ki zaroorat nahi hai. Sab kuch out-of-the-box chalega!*

---

## 📂 Project Structure

- `com.ridecompare.MainActivity`: Search aur Location selection.
- `com.ridecompare.CompareActivity`: Price comparison logic.
- `com.ridecompare.MapPickerActivity`: OpenStreetMap based pin selection.
- `com.ridecompare.LoginActivity / RegisterActivity`: User Authentication.
- `com.ridecompare.utils.PriceCalculator`: Fare calculation logic.

---

## 🤝 Contributing
Agar aap is project mein contribute karna chahte hain (jaise real API integration), toh please **Fork** karein aur **Pull Request** bheinjein.

---

## 👤 Developed By
**Your Name / Team RideCompare**  
*Saving every Indian's time and money, one ride at a time.* 🚀

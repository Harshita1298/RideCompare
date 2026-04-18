package com.ridecompare.models;

public class RideOption {
    private String appName;
    private String vehicleType;   // BIKE, AUTO, MINI, SEDAN, SUV
    private int price;            // in rupees
    private int eta;              // estimated time in minutes
    private float rating;
    private String deepLink;      // to open the respective app
    private boolean hasSurge;
    private int originalPrice;    // before surge/discount
    private String offerText;     // e.g., "20% OFF with RAPIDO20"
    private boolean isCheapest;
    private int logoResId;

    public RideOption(String appName, String vehicleType, int price, int eta,
                      float rating, String deepLink) {
        this.appName = appName;
        this.vehicleType = vehicleType;
        this.price = price;
        this.eta = eta;
        this.rating = rating;
        this.deepLink = deepLink;
        this.hasSurge = false;
        this.originalPrice = price;
        this.offerText = "";
        this.isCheapest = false;
    }

    // Getters
    public String getAppName() { return appName; }
    public String getVehicleType() { return vehicleType; }
    public int getPrice() { return price; }
    public int getEta() { return eta; }
    public float getRating() { return rating; }
    public String getDeepLink() { return deepLink; }
    public boolean isHasSurge() { return hasSurge; }
    public int getOriginalPrice() { return originalPrice; }
    public String getOfferText() { return offerText; }
    public boolean isCheapest() { return isCheapest; }
    public int getLogoResId() { return logoResId; }

    // Setters
    public void setAppName(String appName) { this.appName = appName; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public void setPrice(int price) { this.price = price; }
    public void setEta(int eta) { this.eta = eta; }
    public void setRating(float rating) { this.rating = rating; }
    public void setDeepLink(String deepLink) { this.deepLink = deepLink; }
    public void setHasSurge(boolean hasSurge) { this.hasSurge = hasSurge; }
    public void setOriginalPrice(int originalPrice) { this.originalPrice = originalPrice; }
    public void setOfferText(String offerText) { this.offerText = offerText; }
    public void setCheapest(boolean cheapest) { isCheapest = cheapest; }
    public void setLogoResId(int logoResId) { this.logoResId = logoResId; }
}

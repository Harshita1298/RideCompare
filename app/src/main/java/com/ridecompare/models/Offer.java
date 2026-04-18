package com.ridecompare.models;

public class Offer {
    private String appName;
    private String title;
    private String description;
    private String couponCode;
    private int discountPercent;
    private int maxDiscount;   // max discount in rupees
    private String vehicleType; // which vehicle type offer applies to, "ALL" for all
    private String expiryDate;
    private boolean isExclusive; // exclusive to RideCompare users

    public Offer(String appName, String title, String description, String couponCode,
                 int discountPercent, int maxDiscount, String vehicleType,
                 String expiryDate, boolean isExclusive) {
        this.appName = appName;
        this.title = title;
        this.description = description;
        this.couponCode = couponCode;
        this.discountPercent = discountPercent;
        this.maxDiscount = maxDiscount;
        this.vehicleType = vehicleType;
        this.expiryDate = expiryDate;
        this.isExclusive = isExclusive;
    }

    // Getters
    public String getAppName() { return appName; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCouponCode() { return couponCode; }
    public int getDiscountPercent() { return discountPercent; }
    public int getMaxDiscount() { return maxDiscount; }
    public String getVehicleType() { return vehicleType; }
    public String getExpiryDate() { return expiryDate; }
    public boolean isExclusive() { return isExclusive; }

    // Setters
    public void setAppName(String appName) { this.appName = appName; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCouponCode(String couponCode) { this.couponCode = couponCode; }
    public void setDiscountPercent(int discountPercent) { this.discountPercent = discountPercent; }
    public void setMaxDiscount(int maxDiscount) { this.maxDiscount = maxDiscount; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
    public void setExclusive(boolean exclusive) { isExclusive = exclusive; }
}

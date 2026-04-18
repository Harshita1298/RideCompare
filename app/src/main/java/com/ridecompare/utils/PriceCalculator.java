package com.ridecompare.utils;

import com.ridecompare.models.RideOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * PriceCalculator — simulates realistic ride fares for Uber, Ola, Rapido, inDrive.
 *
 * Pricing formulas are based on publicly available base-fare information.
 * In a production app, these would be replaced by each platform's official API.
 */
public class PriceCalculator {

    // ── Vehicle types ─────────────────────────────────────────────────────────
    public static final String BIKE  = "Bike";
    public static final String AUTO  = "Auto";
    public static final String MINI  = "Mini";
    public static final String SEDAN = "Sedan";
    public static final String SUV   = "SUV";

    // ── App names ─────────────────────────────────────────────────────────────
    public static final String UBER   = "Uber";
    public static final String OLA    = "Ola";
    public static final String RAPIDO = "Rapido";
    public static final String INDRIVE = "inDrive";

    // ── Deep-link URI schemes ─────────────────────────────────────────────────
    private static final String UBER_DEEPLINK   = "uber://";
    private static final String OLA_DEEPLINK    = "olacabs://";
    private static final String RAPIDO_DEEPLINK = "rapido://";
    private static final String INDRIVE_DEEPLINK= "indrive://";

    // ── Base fares (₹) per km, per minute, and fixed base ─────────────────────
    // Source: approximate published rates (may vary by city & surge)
    //  { baseFare, perKm, perMin }
    private static final float[] UBER_BIKE   = {10f, 4.5f, 0.75f};
    private static final float[] UBER_AUTO   = {25f, 9f,   1.0f};
    private static final float[] UBER_MINI   = {40f, 11f,  1.5f};
    private static final float[] UBER_SEDAN  = {50f, 14f,  2.0f};
    private static final float[] UBER_SUV    = {80f, 18f,  2.5f};

    private static final float[] OLA_BIKE    = {10f, 4f,   0.75f};
    private static final float[] OLA_AUTO    = {20f, 8.5f, 1.0f};
    private static final float[] OLA_MINI    = {35f, 10f,  1.5f};
    private static final float[] OLA_SEDAN   = {50f, 13f,  2.0f};
    private static final float[] OLA_SUV     = {75f, 17f,  2.5f};

    private static final float[] RAPIDO_BIKE  = {10f, 3.5f, 0.5f};
    private static final float[] RAPIDO_AUTO  = {20f, 8f,   1.0f};
    private static final float[] RAPIDO_SEDAN = {45f, 12f,  1.75f};

    private static final float[] INDRIVE_BIKE  = {10f, 4.2f, 0.6f};
    private static final float[] INDRIVE_AUTO  = {22f, 8.5f, 0.9f};
    private static final float[] INDRIVE_MINI  = {38f, 10.5f,1.4f};
    private static final float[] INDRIVE_SEDAN = {48f, 13.5f,1.9f};

    private final Random random = new Random();

    // ─────────────────────────────────────────────────────────────────────────
    // Public API
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Returns ride options for all apps that support the requested vehicle type.
     *
     * @param distanceKm   straight-line distance between pickup & drop (km)
     * @param durationMin  estimated travel time (minutes)
     * @param filterType   vehicle type to filter by, or "ALL" for everything
     */
    public List<RideOption> getRideOptions(float distanceKm, int durationMin, String filterType) {
        List<RideOption> options = new ArrayList<>();

        boolean all = "ALL".equals(filterType);

        // ── Uber ──────────────────────────────────────────────────────────────
        if (all || BIKE.equals(filterType))
            options.add(buildOption(UBER, BIKE,   UBER_BIKE,   distanceKm, durationMin, UBER_DEEPLINK,   4.2f));
        if (all || AUTO.equals(filterType))
            options.add(buildOption(UBER, AUTO,   UBER_AUTO,   distanceKm, durationMin, UBER_DEEPLINK,   4.3f));
        if (all || MINI.equals(filterType))
            options.add(buildOption(UBER, MINI,   UBER_MINI,   distanceKm, durationMin, UBER_DEEPLINK,   4.4f));
        if (all || SEDAN.equals(filterType))
            options.add(buildOption(UBER, SEDAN,  UBER_SEDAN,  distanceKm, durationMin, UBER_DEEPLINK,   4.5f));
        if (all || SUV.equals(filterType))
            options.add(buildOption(UBER, SUV,    UBER_SUV,    distanceKm, durationMin, UBER_DEEPLINK,   4.4f));

        // ── Ola ───────────────────────────────────────────────────────────────
        if (all || BIKE.equals(filterType))
            options.add(buildOption(OLA,  BIKE,   OLA_BIKE,    distanceKm, durationMin, OLA_DEEPLINK,    4.1f));
        if (all || AUTO.equals(filterType))
            options.add(buildOption(OLA,  AUTO,   OLA_AUTO,    distanceKm, durationMin, OLA_DEEPLINK,    4.2f));
        if (all || MINI.equals(filterType))
            options.add(buildOption(OLA,  MINI,   OLA_MINI,    distanceKm, durationMin, OLA_DEEPLINK,    4.3f));
        if (all || SEDAN.equals(filterType))
            options.add(buildOption(OLA,  SEDAN,  OLA_SEDAN,   distanceKm, durationMin, OLA_DEEPLINK,    4.4f));
        if (all || SUV.equals(filterType))
            options.add(buildOption(OLA,  SUV,    OLA_SUV,     distanceKm, durationMin, OLA_DEEPLINK,    4.3f));

        // ── Rapido (no SUV / MINI) ────────────────────────────────────────────
        if (all || BIKE.equals(filterType))
            options.add(buildOption(RAPIDO, BIKE,  RAPIDO_BIKE,  distanceKm, durationMin, RAPIDO_DEEPLINK, 4.0f));
        if (all || AUTO.equals(filterType))
            options.add(buildOption(RAPIDO, AUTO,  RAPIDO_AUTO,  distanceKm, durationMin, RAPIDO_DEEPLINK, 4.1f));
        if (all || SEDAN.equals(filterType))
            options.add(buildOption(RAPIDO, SEDAN, RAPIDO_SEDAN, distanceKm, durationMin, RAPIDO_DEEPLINK, 4.2f));

        // ── inDrive ───────────────────────────────────────────────────────────
        if (all || BIKE.equals(filterType))
            options.add(buildOption(INDRIVE, BIKE,  INDRIVE_BIKE,  distanceKm, durationMin, INDRIVE_DEEPLINK, 4.0f));
        if (all || AUTO.equals(filterType))
            options.add(buildOption(INDRIVE, AUTO,  INDRIVE_AUTO,  distanceKm, durationMin, INDRIVE_DEEPLINK, 4.1f));
        if (all || MINI.equals(filterType))
            options.add(buildOption(INDRIVE, MINI,  INDRIVE_MINI,  distanceKm, durationMin, INDRIVE_DEEPLINK, 4.2f));
        if (all || SEDAN.equals(filterType))
            options.add(buildOption(INDRIVE, SEDAN, INDRIVE_SEDAN, distanceKm, durationMin, INDRIVE_DEEPLINK, 4.3f));

        // Mark cheapest per vehicle type
        markCheapest(options, filterType);

        // Sort: cheapest first
        Collections.sort(options, Comparator.comparingInt(RideOption::getPrice));

        return options;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Private helpers
    // ─────────────────────────────────────────────────────────────────────────

    private RideOption buildOption(String app, String vehicle, float[] fares,
                                   float distKm, int durMin, String deepLink, float baseRating) {
        int price = calculateFare(fares, distKm, durMin);

        // Simulate surge pricing (30 % chance, 1.2 × – 1.8 × multiplier)
        boolean surge = random.nextInt(10) < 3;
        int originalPrice = price;
        if (surge) {
            float mult = 1.2f + random.nextFloat() * 0.6f;
            price = Math.round(price * mult);
        }

        // ETA varies 3 – 12 min depending on app and vehicle
        int eta = 3 + random.nextInt(10);

        // Rating small random variance
        float rating = Math.min(5.0f, baseRating + (random.nextFloat() * 0.3f));

        RideOption opt = new RideOption(app, vehicle, price, eta, rating, deepLink);
        opt.setHasSurge(surge);
        opt.setOriginalPrice(originalPrice);

        // Attach a sample offer occasionally
        if (random.nextInt(5) == 0) {
            opt.setOfferText("Use " + getOfferCode(app) + " for extra ₹30 off");
        }

        return opt;
    }

    private int calculateFare(float[] fares, float distKm, int durMin) {
        float base    = fares[0];
        float perKm   = fares[1];
        float perMin  = fares[2];
        float total   = base + (perKm * distKm) + (perMin * durMin);
        // Round to nearest ₹5
        return (int) (Math.ceil(total / 5.0) * 5);
    }

    private void markCheapest(List<RideOption> options, String filterType) {
        // For each vehicle type find minimum price and mark it
        String[] types = filterType.equals("ALL")
                ? new String[]{BIKE, AUTO, MINI, SEDAN, SUV}
                : new String[]{filterType};

        for (String type : types) {
            int min = Integer.MAX_VALUE;
            for (RideOption o : options) {
                if (o.getVehicleType().equals(type) && o.getPrice() < min)
                    min = o.getPrice();
            }
            for (RideOption o : options) {
                if (o.getVehicleType().equals(type) && o.getPrice() == min)
                    o.setCheapest(true);
            }
        }
    }

    private String getOfferCode(String app) {
        switch (app) {
            case UBER:   return "UBERFIRST";
            case OLA:    return "OLASAVE";
            case RAPIDO: return "RAPIDO30";
            case INDRIVE:return "INDRIVE20";
            default:     return "SAVE30";
        }
    }
}

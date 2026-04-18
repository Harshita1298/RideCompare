package com.ridecompare.utils;

import com.ridecompare.models.Offer;
import java.util.ArrayList;
import java.util.List;

public class OffersData {

    public static List<Offer> getAllOffers() {
        List<Offer> offers = new ArrayList<>();

        // ── Uber offers ───────────────────────────────────────────────────────
        offers.add(new Offer(
                "Uber",
                "20% Off on UberGo",
                "Get 20% discount on your first UberGo ride of the day",
                "UBERSAVE20",
                20, 80,
                "Mini",
                "30 Apr 2026",
                false
        ));
        offers.add(new Offer(
                "Uber",
                "Flat ₹50 Off — RideCompare Exclusive!",
                "Book via RideCompare & get ₹50 flat off on Uber",
                "RC50UBER",
                0, 50,
                "ALL",
                "15 May 2026",
                true   // exclusive
        ));

        // ── Ola offers ────────────────────────────────────────────────────────
        offers.add(new Offer(
                "Ola",
                "30% Off on Ola Auto",
                "Save up to ₹60 on Ola Auto rides",
                "OLAAUTO30",
                30, 60,
                "Auto",
                "25 Apr 2026",
                false
        ));
        offers.add(new Offer(
                "Ola",
                "₹40 Off — RideCompare Users Only",
                "Exclusive coupon for RideCompare users on any Ola ride",
                "RC40OLA",
                0, 40,
                "ALL",
                "10 May 2026",
                true
        ));

        // ── Rapido offers ─────────────────────────────────────────────────────
        offers.add(new Offer(
                "Rapido",
                "Bike Ride ₹10 Off",
                "Get ₹10 flat off on every Rapido Bike ride",
                "RAPID10",
                0, 10,
                "Bike",
                "05 May 2026",
                false
        ));
        offers.add(new Offer(
                "Rapido",
                "25% Off — RideCompare Special",
                "Use this code from RideCompare and save 25% on Rapido",
                "RC25RAPIDO",
                25, 50,
                "ALL",
                "20 May 2026",
                true
        ));

        // ── inDrive offers ────────────────────────────────────────────────────
        offers.add(new Offer(
                "inDrive",
                "First Ride Free (up to ₹100)",
                "New users get their first inDrive ride free up to ₹100",
                "INDRIVEFIRST",
                100, 100,
                "ALL",
                "30 Apr 2026",
                false
        ));
        offers.add(new Offer(
                "inDrive",
                "₹30 Off — RideCompare Gift",
                "RideCompare users get ₹30 off on inDrive sedan rides",
                "RC30INDRIVE",
                0, 30,
                "Sedan",
                "12 May 2026",
                true
        ));

        return offers;
    }
}

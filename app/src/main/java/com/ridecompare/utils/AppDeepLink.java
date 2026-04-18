package com.ridecompare.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/**
 * Opens the selected ride-hailing app via deep-link.
 * Falls back to Play Store if the app is not installed.
 */
public class AppDeepLink {

    public static void openApp(Context context, String appName,
                               String pickupLat, String pickupLng,
                               String dropLat,   String dropLng) {

        String uri;
        String playStoreId;

        switch (appName) {
            case "Uber":
                // Uber universal deep-link with pickup & drop coordinates
                uri = "https://m.uber.com/ul/?action=setPickup"
                        + "&pickup[latitude]="  + pickupLat
                        + "&pickup[longitude]=" + pickupLng
                        + "&dropoff[latitude]=" + dropLat
                        + "&dropoff[longitude]="+ dropLng;
                playStoreId = "com.ubercab";
                break;

            case "Ola":
                uri = "olacabs://app/launch?pickup_lat=" + pickupLat
                        + "&pickup_lng=" + pickupLng
                        + "&drop_lat="   + dropLat
                        + "&drop_lng="   + dropLng;
                playStoreId = "com.olacabs.customer";
                break;

            case "Rapido":
                uri = "rapido://app?pickup_lat=" + pickupLat
                        + "&pickup_lng=" + pickupLng
                        + "&drop_lat="   + dropLat
                        + "&drop_lng="   + dropLng;
                playStoreId = "com.rapido.passenger";
                break;

            case "inDrive":
                uri = "indrive://app?from=" + pickupLat + "," + pickupLng
                        + "&to=" + dropLat + "," + dropLng;
                playStoreId = "sinet.startup.inDriver";
                break;

            default:
                Toast.makeText(context, "App not supported", Toast.LENGTH_SHORT).show();
                return;
        }

        // Try deep-link first
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Exception e) {
            // App not installed — open Play Store
            openPlayStore(context, playStoreId);
        }
    }

    private static void openPlayStore(Context context, String packageId) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=" + packageId));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Exception ex) {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=" + packageId));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        }
        Toast.makeText(context, appName(packageId) + " is not installed. Opening Play Store.",
                Toast.LENGTH_LONG).show();
    }

    private static String appName(String pkg) {
        if (pkg.contains("uber"))    return "Uber";
        if (pkg.contains("olacabs")) return "Ola";
        if (pkg.contains("rapido"))  return "Rapido";
        return "inDrive";
    }
}

package com.ridecompare.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ridecompare.R;
import com.ridecompare.models.RideOption;

import java.util.List;

public class RideAdapter extends RecyclerView.Adapter<RideAdapter.RideViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(RideOption option);
    }

    private final Context context;
    private List<RideOption> rideList;
    private final OnBookClickListener listener;

    public RideAdapter(Context context, List<RideOption> rideList, OnBookClickListener listener) {
        this.context  = context;
        this.rideList = rideList;
        this.listener = listener;
    }

    public void updateList(List<RideOption> newList) {
        this.rideList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_ride, parent, false);
        return new RideViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RideViewHolder holder, int position) {
        RideOption opt = rideList.get(position);

        // App logo
        holder.imgLogo.setImageResource(getLogoRes(opt.getAppName()));

        // App name & vehicle type
        holder.tvAppName.setText(opt.getAppName());
        holder.tvVehicleType.setText(opt.getVehicleType() + "  •  ⭐ " +
                String.format("%.1f", opt.getRating()));

        // Price
        holder.tvPrice.setText("₹" + opt.getPrice());

        // Surge indicator
        if (opt.isHasSurge()) {
            holder.tvSurge.setVisibility(View.VISIBLE);
            holder.tvOriginalPrice.setVisibility(View.VISIBLE);
            holder.tvOriginalPrice.setText("₹" + opt.getOriginalPrice());
        } else {
            holder.tvSurge.setVisibility(View.GONE);
            holder.tvOriginalPrice.setVisibility(View.GONE);
        }

        // ETA
        holder.tvEta.setText("ETA: " + opt.getEta() + " min");

        // Cheapest badge
        if (opt.isCheapest()) {
            holder.tvCheapest.setVisibility(View.VISIBLE);
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9")); // light green
        } else {
            holder.tvCheapest.setVisibility(View.GONE);
            holder.cardView.setCardBackgroundColor(Color.WHITE);
        }

        // Offer text
        if (opt.getOfferText() != null && !opt.getOfferText().isEmpty()) {
            holder.tvOffer.setVisibility(View.VISIBLE);
            holder.tvOffer.setText("🎁 " + opt.getOfferText());
        } else {
            holder.tvOffer.setVisibility(View.GONE);
        }

        // Book button
        holder.btnBook.setOnClickListener(v -> listener.onBookClick(opt));

        // App-specific button colour
        holder.btnBook.setBackgroundColor(Color.parseColor(getAppColor(opt.getAppName())));
    }

    @Override
    public int getItemCount() { return rideList == null ? 0 : rideList.size(); }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private int getLogoRes(String app) {
        switch (app) {
            case "Uber":    return R.drawable.ic_uber;
            case "Ola":     return R.drawable.ic_ola;
            case "Rapido":  return R.drawable.ic_rapido;
            case "inDrive": return R.drawable.ic_indrive;
            default:        return R.drawable.ic_launcher_foreground;
        }
    }

    private String getAppColor(String app) {
        switch (app) {
            case "Uber":    return "#000000";
            case "Ola":     return "#EF5A29";  // Ola orange
            case "Rapido":  return "#FFD000";  // Rapido yellow
            case "inDrive": return "#1AB563";  // inDrive green
            default:        return "#2196F3";
        }
    }

    // ── ViewHolder ────────────────────────────────────────────────────────────

    public static class RideViewHolder extends RecyclerView.ViewHolder {
        CardView  cardView;
        ImageView imgLogo;
        TextView  tvAppName, tvVehicleType, tvPrice, tvOriginalPrice,
                  tvSurge, tvEta, tvCheapest, tvOffer;
        Button    btnBook;

        public RideViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView        = itemView.findViewById(R.id.cardView);
            imgLogo         = itemView.findViewById(R.id.imgLogo);
            tvAppName       = itemView.findViewById(R.id.tvAppName);
            tvVehicleType   = itemView.findViewById(R.id.tvVehicleType);
            tvPrice         = itemView.findViewById(R.id.tvPrice);
            tvOriginalPrice = itemView.findViewById(R.id.tvOriginalPrice);
            tvSurge         = itemView.findViewById(R.id.tvSurge);
            tvEta           = itemView.findViewById(R.id.tvEta);
            tvCheapest      = itemView.findViewById(R.id.tvCheapest);
            tvOffer         = itemView.findViewById(R.id.tvOffer);
            btnBook         = itemView.findViewById(R.id.btnBook);
        }
    }
}

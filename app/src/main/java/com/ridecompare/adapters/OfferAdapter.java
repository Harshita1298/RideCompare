package com.ridecompare.adapters;

import android.content.Context;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ridecompare.R;
import com.ridecompare.models.Offer;

import java.util.List;

public class OfferAdapter extends RecyclerView.Adapter<OfferAdapter.OfferViewHolder> {

    private final Context context;
    private final List<Offer> offerList;

    public OfferAdapter(Context context, List<Offer> offerList) {
        this.context   = context;
        this.offerList = offerList;
    }

    @NonNull
    @Override
    public OfferViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_offer, parent, false);
        return new OfferViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OfferViewHolder holder, int position) {
        Offer offer = offerList.get(position);

        holder.tvAppName.setText(offer.getAppName());
        holder.tvAppName.setTextColor(Color.parseColor(getAppColor(offer.getAppName())));

        holder.tvTitle.setText(offer.getTitle());
        holder.tvDescription.setText(offer.getDescription());
        holder.tvCode.setText(offer.getCouponCode());
        holder.tvExpiry.setText("Expires: " + offer.getExpiryDate());
        holder.tvVehicle.setText("Valid on: " + offer.getVehicleType());

        if (offer.isExclusive()) {
            holder.tvExclusive.setVisibility(View.VISIBLE);
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFF8E1")); // warm yellow
        } else {
            holder.tvExclusive.setVisibility(View.GONE);
            holder.cardView.setCardBackgroundColor(Color.WHITE);
        }

        // Copy coupon code on click
        holder.btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard =
                    (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Coupon", offer.getCouponCode());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, "Code " + offer.getCouponCode() + " copied!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() { return offerList == null ? 0 : offerList.size(); }

    private String getAppColor(String app) {
        switch (app) {
            case "Uber":    return "#000000";
            case "Ola":     return "#EF5A29";
            case "Rapido":  return "#C8A000";
            case "inDrive": return "#1AB563";
            default:        return "#2196F3";
        }
    }

    public static class OfferViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvAppName, tvTitle, tvDescription, tvCode, tvExpiry, tvVehicle, tvExclusive;
        Button   btnCopy;

        public OfferViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView      = itemView.findViewById(R.id.offerCard);
            tvAppName     = itemView.findViewById(R.id.tvOfferApp);
            tvTitle       = itemView.findViewById(R.id.tvOfferTitle);
            tvDescription = itemView.findViewById(R.id.tvOfferDesc);
            tvCode        = itemView.findViewById(R.id.tvOfferCode);
            tvExpiry      = itemView.findViewById(R.id.tvOfferExpiry);
            tvVehicle     = itemView.findViewById(R.id.tvOfferVehicle);
            tvExclusive   = itemView.findViewById(R.id.tvExclusive);
            btnCopy       = itemView.findViewById(R.id.btnCopyCode);
        }
    }
}

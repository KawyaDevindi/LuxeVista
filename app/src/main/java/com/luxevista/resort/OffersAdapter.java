package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OffersAdapter extends RecyclerView.Adapter<OffersAdapter.OfferViewHolder> {

    private final List<Offer> offers;

    public OffersAdapter(List<Offer> offers) {
        this.offers = offers;
    }

    @NonNull
    @Override
    public OfferViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_offer, parent, false);
        return new OfferViewHolder(view);
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    @Override
    public void onBindViewHolder(@NonNull OfferViewHolder holder, int position) {
        Offer offer = offers.get(position);
        holder.offerImage.setImageResource(offer.getImageResource());
        holder.offerTitle.setText(offer.getTitle());
        holder.offerDescription.setText(offer.getDescription());
        holder.offerDiscount.setText(String.format("%.0f%% OFF", offer.getDiscount()));
        holder.offerValidUntil.setText("Valid until: " + offer.getValidUntil());
        holder.offerCode.setText("Code: " + offer.getOfferCode());
    }

    @Override
    public int getItemCount() {
        return offers.size();
    }

    static class OfferViewHolder extends RecyclerView.ViewHolder {
        ImageView offerImage;
        TextView offerTitle, offerDescription, offerDiscount, offerValidUntil, offerCode;

        public OfferViewHolder(@NonNull View itemView) {
            super(itemView);
            offerImage = itemView.findViewById(R.id.offerImage);
            offerTitle = itemView.findViewById(R.id.offerTitle);
            offerDescription = itemView.findViewById(R.id.offerDescription);
            offerDiscount = itemView.findViewById(R.id.offerDiscount);
            offerValidUntil = itemView.findViewById(R.id.offerValidUntil);
            offerCode = itemView.findViewById(R.id.offerCode);
        }
    }
}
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

public class AttractionsAdapter extends RecyclerView.Adapter<AttractionsAdapter.AttractionViewHolder> {

    private final List<Attraction> attractions;

    public AttractionsAdapter(List<Attraction> attractions) {
        this.attractions = attractions;
    }

    @NonNull
    @Override
    public AttractionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attraction, parent, false);
        return new AttractionViewHolder(view);
    }

    @SuppressLint("DefaultLocale")
    @Override
    public void onBindViewHolder(@NonNull AttractionViewHolder holder, int position) {
        Attraction attraction = attractions.get(position);
        holder.attractionImage.setImageResource(attraction.getImageResource());
        holder.attractionName.setText(attraction.getName());
        holder.attractionDescription.setText(attraction.getDescription());
        holder.attractionDistance.setText(String.format("%.1f km away", attraction.getDistance()));
        holder.attractionPrice.setText(attraction.getPrice() == 0 ? "Free" : String.format("$%.2f", attraction.getPrice()));
        holder.attractionType.setText(attraction.getType());
        holder.attractionLocation.setText(attraction.getLocation());
    }

    @Override
    public int getItemCount() {
        return attractions.size();
    }

    static class AttractionViewHolder extends RecyclerView.ViewHolder {
        ImageView attractionImage;
        TextView attractionName, attractionDescription, attractionDistance,
                attractionPrice, attractionType, attractionLocation;

        public AttractionViewHolder(@NonNull View itemView) {
            super(itemView);
            attractionImage = itemView.findViewById(R.id.attractionImage);
            attractionName = itemView.findViewById(R.id.attractionName);
            attractionDescription = itemView.findViewById(R.id.attractionDescription);
            attractionDistance = itemView.findViewById(R.id.attractionDistance);
            attractionPrice = itemView.findViewById(R.id.attractionPrice);
            attractionType = itemView.findViewById(R.id.attractionType);
            attractionLocation = itemView.findViewById(R.id.attractionLocation);
        }
    }
}

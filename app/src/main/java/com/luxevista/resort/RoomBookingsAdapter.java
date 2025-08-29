package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoomBookingsAdapter extends RecyclerView.Adapter<RoomBookingsAdapter.ViewHolder> {
    private final List<RoomBooking> bookings;
    private final OnBookingClickListener listener;

    public interface OnBookingClickListener {
        void onCancelClick(RoomBooking booking);
    }

    public RoomBookingsAdapter(List<RoomBooking> bookings, OnBookingClickListener listener) {
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_room_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RoomBooking booking = bookings.get(position);
        holder.bind(booking, listener);
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView roomType;
        private final TextView checkIn;
        private final TextView checkOut;
        private final TextView guests;
        private final TextView totalPrice;
        private final TextView status;
        private final Button cancelButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            roomType = itemView.findViewById(R.id.roomType);
            checkIn = itemView.findViewById(R.id.checkIn);
            checkOut = itemView.findViewById(R.id.checkOut);
            guests = itemView.findViewById(R.id.guests);
            totalPrice = itemView.findViewById(R.id.totalPrice);
            status = itemView.findViewById(R.id.status);
            cancelButton = itemView.findViewById(R.id.cancelButton);
        }

        @SuppressLint({"SetTextI18n", "DefaultLocale"})
        public void bind(RoomBooking booking, OnBookingClickListener listener) {
            roomType.setText("Room: " + booking.getRoomType());
            checkIn.setText("Check-in: " + booking.getCheckIn());
            checkOut.setText("Check-out: " + booking.getCheckOut());
            guests.setText("Guests: " + booking.getGuests());
            totalPrice.setText(String.format("Total: $%.2f", booking.getTotalPrice()));
            status.setText("Status: " + booking.getStatus());

            // Only show cancel button for confirmed bookings
            if ("Confirmed".equals(booking.getStatus())) {
                cancelButton.setVisibility(View.VISIBLE);
                cancelButton.setOnClickListener(v -> listener.onCancelClick(booking));
            } else {
                cancelButton.setVisibility(View.GONE);
            }
        }
    }

}

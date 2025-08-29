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

public class ServiceBookingsAdapter extends RecyclerView.Adapter<ServiceBookingsAdapter.ViewHolder> {
    private final List<ServiceBooking> bookings;
    private final OnBookingClickListener listener;

    public interface OnBookingClickListener {
        void onCancelClick(ServiceBooking booking);
    }

    public ServiceBookingsAdapter(List<ServiceBooking> bookings, OnBookingClickListener listener) {
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ServiceBooking booking = bookings.get(position);
        holder.bind(booking, listener);
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView serviceName;
        private final TextView bookingDate;
        private final TextView bookingTime;
        private final TextView guestCount;
        private final TextView totalPrice;
        private final TextView status;
        private final Button cancelButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceName = itemView.findViewById(R.id.serviceName);
            bookingDate = itemView.findViewById(R.id.bookingDate);
            bookingTime = itemView.findViewById(R.id.bookingTime);
            guestCount = itemView.findViewById(R.id.guestCount);
            totalPrice = itemView.findViewById(R.id.totalPrice);
            status = itemView.findViewById(R.id.status);
            cancelButton = itemView.findViewById(R.id.cancelButton);
        }

        @SuppressLint({"SetTextI18n", "DefaultLocale"})
        public void bind(ServiceBooking booking, OnBookingClickListener listener) {
            serviceName.setText("Service: " + booking.getServiceName());
            bookingDate.setText("Date: " + booking.getBookingDate());
            bookingTime.setText("Time: " + booking.getBookingTime());
            guestCount.setText("Guests: " + booking.getGuestCount());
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

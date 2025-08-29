package com.luxevista.resort;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookingHistoryAdapter extends RecyclerView.Adapter<BookingHistoryAdapter.BookingViewHolder> {

    private List<BookingHistory> bookingHistory;

    public BookingHistoryAdapter(List<BookingHistory> bookingHistory) {
        this.bookingHistory = bookingHistory;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking_history, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        BookingHistory booking = bookingHistory.get(position);
        holder.bookingType.setText(booking.getType());
        holder.bookingName.setText(booking.getItemName());
        holder.bookingDate.setText(booking.getDate());
        holder.bookingPrice.setText(String.format("$%.2f", booking.getPrice()));
        holder.bookingStatus.setText(booking.getStatus());
    }

    @Override
    public int getItemCount() {
        return bookingHistory.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView bookingType, bookingName, bookingDate, bookingPrice, bookingStatus;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            bookingType = itemView.findViewById(R.id.bookingType);
            bookingName = itemView.findViewById(R.id.bookingName);
            bookingDate = itemView.findViewById(R.id.bookingDate);
            bookingPrice = itemView.findViewById(R.id.bookingPrice);
            bookingStatus = itemView.findViewById(R.id.bookingStatus);
        }
    }
}

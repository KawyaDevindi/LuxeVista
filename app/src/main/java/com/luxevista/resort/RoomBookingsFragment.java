package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoomBookingsFragment extends Fragment implements RoomBookingsAdapter.OnBookingClickListener {
    private RecyclerView recyclerView;
    private TextView emptyTextView;
    private DBHelper dbHelper;
    private String userEmail;

    public static RoomBookingsFragment newInstance(String userEmail, DBHelper dbHelper) {
        RoomBookingsFragment fragment = new RoomBookingsFragment();
        fragment.userEmail = userEmail;
        fragment.dbHelper = dbHelper;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);

        recyclerView = view.findViewById(R.id.bookingsRecyclerView);
        emptyTextView = view.findViewById(R.id.emptyTextView);

        loadRoomBookings();
        return view;
    }

    @SuppressLint("SetTextI18n")
    private void loadRoomBookings() {
        List<RoomBooking> bookings = dbHelper.getUserRoomBookings(userEmail);

        if (bookings.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            emptyTextView.setText("No room bookings found");
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            RoomBookingsAdapter adapter = new RoomBookingsAdapter(bookings, this);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public void onCancelClick(RoomBooking booking) {
        showCancelDialog(booking);
    }

    private void showCancelDialog(RoomBooking booking) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Cancel Booking")
                .setMessage("Are you sure you want to cancel this room booking?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    boolean success = dbHelper.cancelRoomBooking(booking.getId());
                    if (success) {
                        loadRoomBookings(); // Refresh the list
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}

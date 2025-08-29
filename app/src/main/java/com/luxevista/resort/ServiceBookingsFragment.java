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

public class ServiceBookingsFragment extends Fragment implements ServiceBookingsAdapter.OnBookingClickListener {
    private RecyclerView recyclerView;
    private TextView emptyTextView;
    private DBHelper dbHelper;
    private String userEmail;

    public static ServiceBookingsFragment newInstance(String userEmail, DBHelper dbHelper) {
        ServiceBookingsFragment fragment = new ServiceBookingsFragment();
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

        loadServiceBookings();
        return view;
    }

    @SuppressLint("SetTextI18n")
    private void loadServiceBookings() {
        List<ServiceBooking> bookings = dbHelper.getUserServiceBookings(userEmail);

        if (bookings.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            emptyTextView.setText("No service bookings found");
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            ServiceBookingsAdapter adapter = new ServiceBookingsAdapter(bookings, this);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public void onCancelClick(ServiceBooking booking) {
        showCancelDialog(booking);
    }

    private void showCancelDialog(ServiceBooking booking) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Cancel Booking")
                .setMessage("Are you sure you want to cancel this service booking?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    boolean success = dbHelper.cancelServiceBooking(booking.getId());
                    if (success) {
                        loadServiceBookings(); // Refresh the list
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}

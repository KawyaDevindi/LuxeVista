package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private TextView welcomeTextView, statsRooms, statsServices, statsTotal;
    private EditText fullNameEditText, phoneEditText, preferredRoomTypeEditText,
            preferredServiceTypeEditText, travelDatesEditText, specialRequestsEditText;
    private Button btnViewBookings;
    private RecyclerView bookingsRecyclerView;
    private TabLayout tabLayout;
    private DBHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dbHelper = new DBHelper(this);

        // Get user email from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        userEmail = prefs.getString("user_email", "");

        initializeViews();
        setupToolbar(); // Add this
        setupTabLayout();
        loadUserProfile();
        loadUserStats();
        loadBookingHistory();
    }

    private void setupToolbar() {
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void initializeViews() {
        welcomeTextView = findViewById(R.id.welcomeTextView);
        statsRooms = findViewById(R.id.statsRooms);
        statsServices = findViewById(R.id.statsServices);
        statsTotal = findViewById(R.id.statsTotal);

        fullNameEditText = findViewById(R.id.fullNameEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        preferredRoomTypeEditText = findViewById(R.id.preferredRoomTypeEditText);
        preferredServiceTypeEditText = findViewById(R.id.preferredServiceTypeEditText);
        travelDatesEditText = findViewById(R.id.travelDatesEditText);
        specialRequestsEditText = findViewById(R.id.specialRequestsEditText);

        Button btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnViewBookings = findViewById(R.id.btnViewBookings);
        bookingsRecyclerView = findViewById(R.id.bookingsRecyclerView);
        tabLayout = findViewById(R.id.tabLayout);

        btnSaveProfile.setOnClickListener(v -> saveProfile());
        btnViewBookings.setOnClickListener(v -> toggleBookingsView());
    }

    private void setupTabLayout() {
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        showProfileTab();
                        break;
                    case 1:
                        showBookingsTab();
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    @SuppressLint("SetTextI18n")
    private void loadUserProfile() {
        if (userEmail != null && !userEmail.isEmpty()) {
            User user = dbHelper.getUserDetails(userEmail);
            if (user != null) {
                welcomeTextView.setText("Welcome, " + user.getFullName() + "!");
                fullNameEditText.setText(user.getFullName());
                phoneEditText.setText(user.getPhone());
                preferredRoomTypeEditText.setText(user.getPreferredRoomType());
                preferredServiceTypeEditText.setText(user.getPreferredServiceType());
                travelDatesEditText.setText(user.getTravelDates());
                specialRequestsEditText.setText(user.getSpecialRequests());
            }
        }
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    private void loadUserStats() {
        if (userEmail != null && !userEmail.isEmpty()) {
            UserStats stats = dbHelper.getUserStats(userEmail);
            statsRooms.setText(stats.getTotalRoomBookings() + " Bookings");
            statsServices.setText(stats.getTotalServiceBookings() + " Bookings");
            statsTotal.setText("$" + String.format("%.2f", stats.getTotalSpent()));
        }
    }

    private void loadBookingHistory() {
        if (userEmail != null && !userEmail.isEmpty()) {
            List<BookingHistory> bookingHistory = dbHelper.getUserBookingHistory(userEmail);
            BookingHistoryAdapter adapter = new BookingHistoryAdapter(bookingHistory);
            bookingsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            bookingsRecyclerView.setAdapter(adapter);
        }
    }

    private void saveProfile() {
        String fullName = fullNameEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();
        String preferredRoomType = preferredRoomTypeEditText.getText().toString().trim();
        String preferredServiceType = preferredServiceTypeEditText.getText().toString().trim();
        String travelDates = travelDatesEditText.getText().toString().trim();
        String specialRequests = specialRequestsEditText.getText().toString().trim();

        if (fullName.isEmpty()) {
            Toast.makeText(this, "Please enter your full name", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = dbHelper.updateUserProfile(userEmail, fullName, phone,
                preferredRoomType, preferredServiceType, travelDates, specialRequests);

        if (success) {
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            loadUserProfile(); // Refresh the displayed data
        } else {
            Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressLint("SetTextI18n")
    private void toggleBookingsView() {
        if (bookingsRecyclerView.getVisibility() == View.VISIBLE) {
            bookingsRecyclerView.setVisibility(View.GONE);
            btnViewBookings.setText("View Booking History");
        } else {
            bookingsRecyclerView.setVisibility(View.VISIBLE);
            btnViewBookings.setText("Hide Booking History");
        }
    }

    private void showProfileTab() {
        findViewById(R.id.profileSection).setVisibility(View.VISIBLE);
        findViewById(R.id.bookingsSection).setVisibility(View.GONE);
    }

    private void showBookingsTab() {
        findViewById(R.id.profileSection).setVisibility(View.GONE);
        findViewById(R.id.bookingsSection).setVisibility(View.VISIBLE);
    }
}
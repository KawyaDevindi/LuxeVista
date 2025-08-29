package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {
    private TextView welcomeTextView;
    private MaterialCardView cardRooms, cardServices, cardAttractions, cardBookings, cardProfile;
    private Button logoutButton;
    private DBHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);

        // Get user email from SharedPreferences or Intent
        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        userEmail = prefs.getString("user_email", "");

        if (userEmail.isEmpty()) {
            Intent intent = getIntent();
            userEmail = intent.getStringExtra("user_email");
            if (userEmail != null) {
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("user_email", userEmail);
                editor.apply();
            }
        }

        initializeViews();
        setupClickListeners();
        updateUserInfo();
    }

    private void initializeViews() {
        welcomeTextView = findViewById(R.id.welcomeTextView);
        findViewById(R.id.bookingCountTextView);
        cardRooms = findViewById(R.id.cardRooms);
        cardServices = findViewById(R.id.cardServices);
        cardAttractions = findViewById(R.id.cardAttractions);
        cardBookings = findViewById(R.id.cardBookings);
        cardProfile = findViewById(R.id.cardProfile);
        logoutButton = findViewById(R.id.logoutButton);
    }

    private void setupClickListeners() {
        cardRooms.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BrowseRoomsActivity.class);
            startActivity(intent);
        });

        cardServices.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ServicesActivity.class);
            startActivity(intent);
        });

        cardAttractions.setOnClickListener(v -> {
            showAttractionsAndOffersDialog();
        });

        cardBookings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });

        cardProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> logoutUser());
    }

    private void showAttractionsAndOffersDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Explore More")
                .setMessage("What would you like to discover?")
                .setPositiveButton("🏖️ Nearby Attractions", (dialog, which) -> {
                    Intent intent = new Intent(MainActivity.this, AttractionsActivity.class);
                    startActivity(intent);
                })
                .setNegativeButton("🎁 Exclusive Offers", (dialog, which) -> {
                    Intent intent = new Intent(MainActivity.this, OffersActivity.class);
                    startActivity(intent);
                })
                .setNeutralButton("Cancel", null)
                .setIcon(R.drawable.ic_explore)
                .show();
    }

    @SuppressLint("SetTextI18n")
    private void updateUserInfo() {
        if (userEmail != null && !userEmail.isEmpty()) {
            String fullName = dbHelper.getUserFullName(userEmail);
            welcomeTextView.setText("Welcome, " + fullName + "!");
        }
    }

    private void logoutUser() {
        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove("user_email");
        editor.apply();

        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUserInfo();
    }
}
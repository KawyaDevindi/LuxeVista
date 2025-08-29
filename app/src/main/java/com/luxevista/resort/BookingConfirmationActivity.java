package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookingConfirmationActivity extends AppCompatActivity {
    private TextView confirmationMessage;
    private Button backToHomeButton, viewBookingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        initializeViews();
        displayConfirmation();
        setupButtons();
    }

    private void initializeViews() {
        confirmationMessage = findViewById(R.id.confirmationMessage);
        backToHomeButton = findViewById(R.id.backToHomeButton);
        viewBookingsButton = findViewById(R.id.viewBookingsButton);
    }

    private void displayConfirmation() {
        Intent intent = getIntent();
        String roomName = intent.getStringExtra("room_name");
        double totalPrice = intent.getDoubleExtra("total_price", 0);

        @SuppressLint("DefaultLocale") String message = "Congratulations! Your booking for " + roomName +
                " has been confirmed.\nTotal: $" + String.format("%.2f", totalPrice);
        confirmationMessage.setText(message);
    }

    private void setupButtons() {
        backToHomeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        viewBookingsButton.setOnClickListener(v -> {
            // Will implement later
        });
    }
}

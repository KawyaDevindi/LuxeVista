package com.luxevista.resort;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ServiceBookingConfirmationActivity extends AppCompatActivity {
    private TextView confirmationMessage;
    private Button backToServicesButton, viewBookingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_booking_confirmation);

        initializeViews();
        displayConfirmation();
        setupButtons();
    }

    private void initializeViews() {
        confirmationMessage = findViewById(R.id.confirmationMessage);
        backToServicesButton = findViewById(R.id.backToServicesButton);
        viewBookingsButton = findViewById(R.id.viewBookingsButton);
    }

    private void displayConfirmation() {
        Intent intent = getIntent();
        String serviceName = intent.getStringExtra("service_name");
        double totalPrice = intent.getDoubleExtra("total_price", 0);
        String date = intent.getStringExtra("booking_date");
        String time = intent.getStringExtra("booking_time");

        String message = "Your " + serviceName + " has been booked successfully!\n\n" +
                "Date: " + date + "\n" +
                "Time: " + time + "\n" +
                "Total: $" + String.format("%.2f", totalPrice) + "\n\n" +
                "Confirmation sent to your email.";
        confirmationMessage.setText(message);
    }

    private void setupButtons() {
        backToServicesButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ServicesActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        viewBookingsButton.setOnClickListener(v -> {
            // Will implement later for service bookings view
            Toast.makeText(this, "Service bookings view will be implemented", Toast.LENGTH_SHORT).show();
        });
    }
}

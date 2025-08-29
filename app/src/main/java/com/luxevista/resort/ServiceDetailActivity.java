package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ServiceDetailActivity extends AppCompatActivity {
    private ImageView serviceImage;
    private TextView serviceName, serviceType, servicePrice, serviceDuration, serviceDescription;
    private EditText dateEditText, timeEditText, guestsEditText;
    private Button bookNowButton;
    private DBHelper dbHelper;
    private Service currentService;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_detail);

        dbHelper = new DBHelper(this);

        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        userEmail = prefs.getString("user_email", "");

        initializeViews();
        loadServiceDetails();
        setupBookButton();
        setupDefaultDateTime();
    }

    private void initializeViews() {
        serviceImage = findViewById(R.id.serviceDetailImage);
        serviceName = findViewById(R.id.serviceDetailName);
        serviceType = findViewById(R.id.serviceDetailType);
        servicePrice = findViewById(R.id.serviceDetailPrice);
        serviceDuration = findViewById(R.id.serviceDetailDuration);
        serviceDescription = findViewById(R.id.serviceDetailDescription);
        dateEditText = findViewById(R.id.dateEditText);
        timeEditText = findViewById(R.id.timeEditText);
        guestsEditText = findViewById(R.id.guestsEditText);
        bookNowButton = findViewById(R.id.bookNowButton);
    }

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    private void loadServiceDetails() {
        int serviceId = getIntent().getIntExtra("service_id", -1);
        if (serviceId != -1) {
            currentService = dbHelper.getServiceById(serviceId);
            if (currentService != null) {
                serviceImage.setImageResource(currentService.getImageResource());
                serviceName.setText(currentService.getName());
                serviceType.setText(currentService.getType());
                servicePrice.setText(String.format("$%.2f", currentService.getPrice()));
                serviceDuration.setText("Duration: " + currentService.getDuration());
                serviceDescription.setText(currentService.getDescription());
            }
        }
    }

    private void setupDefaultDateTime() {
        // Set default date (today)
        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
        dateEditText.setText(currentDate);

        // Set default time (next available hour)
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.HOUR, 1);
        String currentTime = new SimpleDateFormat("HH:00", Locale.getDefault()).format(calendar.getTime());
        timeEditText.setText(currentTime);
    }

    private void setupBookButton() {
        bookNowButton.setOnClickListener(v -> {
            if (currentService != null) {
                String date = dateEditText.getText().toString().trim();
                String time = timeEditText.getText().toString().trim();
                String guestsStr = guestsEditText.getText().toString().trim();

                if (date.isEmpty() || time.isEmpty() || guestsStr.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    int guests = Integer.parseInt(guestsStr);
                    double totalPrice = currentService.getPrice() * guests;

                    boolean success = dbHelper.addServiceBooking(
                            userEmail,
                            currentService.getName(),
                            date,
                            time,
                            guests,
                            totalPrice
                    );

                    if (success) {
                        Intent intent = new Intent(this, ServiceBookingConfirmationActivity.class);
                        intent.putExtra("service_name", currentService.getName());
                        intent.putExtra("total_price", totalPrice);
                        intent.putExtra("booking_date", date);
                        intent.putExtra("booking_time", time);
                        startActivity(intent);
                    } else {
                        Toast.makeText(this, "Booking failed. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Please enter a valid number of guests", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}

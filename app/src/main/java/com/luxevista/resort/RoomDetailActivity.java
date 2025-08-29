package com.luxevista.resort;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RoomDetailActivity extends AppCompatActivity {
    private ImageView roomImage;
    private TextView roomName, roomType, roomPrice, roomCapacity, roomFeatures, roomDescription;
    private Button bookNowButton;
    private DBHelper dbHelper;
    private Room currentRoom;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_detail);

        dbHelper = new DBHelper(this);

        // Get user email
        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        userEmail = prefs.getString("user_email", "");

        initializeViews();
        loadRoomDetails();
        setupBookButton();
    }

    private void initializeViews() {
        roomImage = findViewById(R.id.roomDetailImage);
        roomName = findViewById(R.id.roomDetailName);
        roomType = findViewById(R.id.roomDetailType);
        roomPrice = findViewById(R.id.roomDetailPrice);
        roomCapacity = findViewById(R.id.roomDetailCapacity);
        roomFeatures = findViewById(R.id.roomDetailFeatures);
        roomDescription = findViewById(R.id.roomDetailDescription);
        bookNowButton = findViewById(R.id.bookNowButton);
    }

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    private void loadRoomDetails() {
        int roomId = getIntent().getIntExtra("room_id", -1);
        if (roomId != -1) {
            currentRoom = dbHelper.getRoomById(roomId);
            if (currentRoom != null) {
                roomImage.setImageResource(currentRoom.getImageResource());
                roomName.setText(currentRoom.getName());
                roomType.setText(currentRoom.getType());
                roomPrice.setText(String.format("$%.2f per night", currentRoom.getPrice()));
                roomCapacity.setText("Capacity: " + currentRoom.getCapacity() + " guests");
                roomFeatures.setText("Features: " + currentRoom.getFeatures());
                roomDescription.setText(currentRoom.getDescription());
            }
        }
    }

    private void setupBookButton() {
        bookNowButton.setOnClickListener(v -> {
            if (currentRoom != null) {
                // Simple booking - in real app, you'd have a date picker
                String checkIn = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                String checkOut = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(
                        new Date(System.currentTimeMillis() + 86400000)); // Next day

                double totalPrice = currentRoom.getPrice() * 1; // 1 night for demo

                boolean success = dbHelper.addRoomBooking(
                        userEmail,
                        currentRoom.getType(),
                        checkIn,
                        checkOut,
                        currentRoom.getCapacity(),
                        totalPrice
                );

                if (success) {
                    Intent intent = new Intent(this, BookingConfirmationActivity.class);
                    intent.putExtra("room_name", currentRoom.getName());
                    intent.putExtra("total_price", totalPrice);
                    startActivity(intent);
                }
            }
        });
    }
}
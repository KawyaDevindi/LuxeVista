package com.luxevista.resort;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MyBookingsActivity extends AppCompatActivity {
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private DBHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        dbHelper = new DBHelper(this);

        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        userEmail = prefs.getString("user_email", "");

        initializeViews();
        setupViewPager();
    }

    private void initializeViews() {
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
    }

    private void setupViewPager() {
        BookingsPagerAdapter adapter = new BookingsPagerAdapter(this, userEmail, dbHelper);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    if (position == 0) {
                        tab.setText("Room Bookings");
                    } else {
                        tab.setText("Service Bookings");
                    }
                }
        ).attach();
    }
}

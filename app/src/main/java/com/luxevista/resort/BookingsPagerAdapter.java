package com.luxevista.resort;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class BookingsPagerAdapter extends FragmentStateAdapter {
    private final String userEmail;
    private final DBHelper dbHelper;

    public BookingsPagerAdapter(FragmentActivity fragmentActivity, String userEmail, DBHelper dbHelper) {
        super(fragmentActivity);
        this.userEmail = userEmail;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return RoomBookingsFragment.newInstance(userEmail, dbHelper);
        } else {
            return ServiceBookingsFragment.newInstance(userEmail, dbHelper);
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}

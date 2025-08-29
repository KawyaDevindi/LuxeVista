package com.luxevista.resort;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OffersActivity extends AppCompatActivity {

    private RecyclerView offersRecyclerView;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offers);

        dbHelper = new DBHelper(this);
        offersRecyclerView = findViewById(R.id.offersRecyclerView);
        Toolbar toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        loadOffers();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadOffers() {
        List<Offer> offers = dbHelper.getAllOffers();
        if (offers.isEmpty()) {
            Toast.makeText(this, "No current offers available", Toast.LENGTH_SHORT).show();
        } else {
            OffersAdapter adapter = new OffersAdapter(offers);
            offersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            offersRecyclerView.setAdapter(adapter);
        }
    }
}

package com.luxevista.resort;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AttractionsActivity extends AppCompatActivity {

    private RecyclerView attractionsRecyclerView;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attractions);

        dbHelper = new DBHelper(this);
        attractionsRecyclerView = findViewById(R.id.attractionsRecyclerView);
        Toolbar toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        loadAttractions();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadAttractions() {
        List<Attraction> attractions = dbHelper.getAllAttractions();
        if (attractions.isEmpty()) {
            Toast.makeText(this, "No attractions available", Toast.LENGTH_SHORT).show();
        } else {
            AttractionsAdapter adapter = new AttractionsAdapter(attractions);
            attractionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            attractionsRecyclerView.setAdapter(adapter);
        }
    }
}
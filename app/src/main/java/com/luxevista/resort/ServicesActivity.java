package com.luxevista.resort;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import android.view.View;

public class ServicesActivity extends AppCompatActivity implements ServiceAdapter.OnServiceClickListener {
    private RecyclerView servicesRecyclerView;
    private DBHelper dbHelper;
    private Spinner filterSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);

        dbHelper = new DBHelper(this);

        initializeViews();
        setupFilterSpinner();
        loadServices(null);
    }

    private void initializeViews() {
        servicesRecyclerView = findViewById(R.id.servicesRecyclerView);
        filterSpinner = findViewById(R.id.filterSpinner);

        servicesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupFilterSpinner() {
        String[] filterOptions = {"All Services", "Spa", "Dining", "Cabana", "Beach Tour"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, filterOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(adapter);

        filterSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String selectedType = position == 0 ? null : filterOptions[position];
                loadServices(selectedType);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                loadServices(null);
            }
        });
    }

    private void loadServices(String serviceType) {
        List<Service> services;
        if (serviceType == null) {
            services = dbHelper.getAllServices();
        } else {
            services = dbHelper.getServicesByType(serviceType);
        }

        ServiceAdapter serviceAdapter = new ServiceAdapter(services, this);
        servicesRecyclerView.setAdapter(serviceAdapter);
    }

    @Override
    public void onServiceClick(Service service) {
        Intent intent = new Intent(this, ServiceDetailActivity.class);
        intent.putExtra("service_id", service.getId());
        startActivity(intent);
    }
}

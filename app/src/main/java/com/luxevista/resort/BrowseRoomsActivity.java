package com.luxevista.resort;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BrowseRoomsActivity extends AppCompatActivity implements RoomAdapter.OnRoomClickListener {
    private RecyclerView roomsRecyclerView;
    private DBHelper dbHelper;
    private Spinner filterSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_rooms);

        dbHelper = new DBHelper(this);

        initializeViews();
        setupFilterSpinner();
        loadRooms(null);
    }

    private void initializeViews() {
        roomsRecyclerView = findViewById(R.id.roomsRecyclerView);
        filterSpinner = findViewById(R.id.filterSpinner);

        roomsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupFilterSpinner() {
        String[] filterOptions = {"All Rooms", "Suite", "Deluxe"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, filterOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(adapter);

        filterSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String selectedType = position == 0 ? null : filterOptions[position];
                loadRooms(selectedType);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                loadRooms(null);
            }
        });
    }

    private void loadRooms(String roomType) {
        List<Room> rooms;
        if (roomType == null) {
            rooms = dbHelper.getAllRooms();
        } else {
            rooms = dbHelper.getRoomsByType(roomType);
        }

        RoomAdapter roomAdapter = new RoomAdapter(rooms, this);
        roomsRecyclerView.setAdapter(roomAdapter);
    }

    @Override
    public void onRoomClick(Room room) {
        Intent intent = new Intent(this, RoomDetailActivity.class);
        intent.putExtra("room_id", room.getId());
        startActivity(intent);
    }
}

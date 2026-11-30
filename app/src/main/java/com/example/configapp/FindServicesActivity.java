package com.example.configapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindServicesActivity extends AppCompatActivity {

    private final List<String> serviceItems = new ArrayList<>(
            Arrays.asList("Appointment", "Medication", "Pharmacy", "Doctor visit", "Transport", "Meal Support"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_services);

        RecyclerView rvServices = findViewById(R.id.rvServices);
        rvServices.setLayoutManager(new LinearLayoutManager(this));

        ActivityAdapter adapter = new ActivityAdapter(serviceItems, item -> {
            if (!TaskStore.tasks.contains(item)) {
                TaskStore.tasks.add(item);
                Toast.makeText(this, item + " added to tasks", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, item + " is already in tasks", Toast.LENGTH_SHORT).show();
            }
        });

        rvServices.setAdapter(adapter);
    }
}

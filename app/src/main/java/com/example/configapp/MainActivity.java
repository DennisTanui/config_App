package com.example.configapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_CODE = 100;
    private final ArrayList<String> settings = new ArrayList<>(
            Arrays.asList("Notifications", "privacy","Brightness", "Language", "Updates"));

    private View settingsPanel;
    private final String[] emergencyNames = {
            "Ambulance", "Police", "Fire Brigade", "NHS Non-Emergency (111)"
    };
    private final String[] emergencyNumbers = {
            "999", "999", "999", "111"
    };

    private final ArrayList<String> serviceItems = new ArrayList<>(
            Arrays.asList("Appointment", "medication","Pharmacy", "Doctor visit", "Transport", "Meal"));
    private final ArrayList<String> taskItems = new ArrayList<>();

    private RecyclerView rvService, rvTask;
    private TextView tvEmpty;
    private ActivityAdapter taskAdapter;

    private final String[] services = {
            "Appointment", "Medication", "Doctor Visit", "Pharmacy", "Transport", "Meal"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // IDs must match the ones in activity_main.xml
        Button buttonSOS = findViewById(R.id.buttonSOS);
        Button buttonFindServices = findViewById(R.id.buttonFindServices);
        Button buttonLocation = findViewById(R.id.buttonLocation);
        Button buttonContact = findViewById(R.id.buttonContact);
        Button buttonTasks = findViewById(R.id.buttonTasks);
        Button buttonSettings = findViewById(R.id.buttonSettings);

        tvEmpty = findViewById(R.id.tvEmpty);

        buttonSOS.setOnClickListener(v -> showEmergencyContacts());
        buttonFindServices.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FindServicesActivity.class)));
        buttonTasks.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, TaskActivity.class)));
        buttonSettings.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SettingsActivity.class)));
        buttonLocation.setOnClickListener(v -> openGoogleMaps());
        buttonContact.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ContactActivity.class)));
    }

    private void addTask(String name) {
        if (!taskItems.contains(name)) {          // avoid duplicates
            taskItems.add(name);
            taskAdapter.notifyItemInserted(taskItems.size() - 1);
            updateEmptyText(rvTask.getVisibility() == View.VISIBLE);
        }
    }

    private void removeTask(String name) {
        int index = taskItems.indexOf(name);
        if (index != -1) {
            taskItems.remove(index);
            taskAdapter.notifyItemRemoved(index);
            updateEmptyText(rvTask.getVisibility() == View.VISIBLE);
        }
    }

    private void updateEmptyText(boolean taskOpen) {
        tvEmpty.setVisibility(taskOpen && taskItems.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void toggle(View view) {
        view.setVisibility(view.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
    }

    private void showEmergencyContacts() {
        new AlertDialog.Builder(this)
                .setTitle("Emergency Support")
                .setItems(emergencyNames, (dialog, which) -> {
                    // ACTION_DIAL opens the dialer with the number filled in (no permission needed)
                    Intent dial = new Intent(Intent.ACTION_DIAL);
                    dial.setData(Uri.parse("tel:" + emergencyNumbers[which]));
                    startActivity(dial);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void openGoogleMaps() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/"));
        intent.setPackage("com.google.android.apps.maps"); // force the Google Maps app
        try {
            startActivity(intent);
        } catch (Exception e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/")));
        }
    }

    private void showCurrentLocationOnMap() {
        Uri mapUri;
        Location best = null;

        try {
            LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
            for (String provider : lm.getProviders(true)) {
                Location l = lm.getLastKnownLocation(provider);
                if (l != null && (best == null || l.getAccuracy() < best.getAccuracy())) {
                    best = l;
                }
            }
        } catch (SecurityException ignored) { }

        if (best != null) {
            mapUri = Uri.parse("geo:" + best.getLatitude() + "," + best.getLongitude()
                    + "?q=" + best.getLatitude() + "," + best.getLongitude() + "(You are here)");
        } else {
            mapUri = Uri.parse("geo:0,0?q=hospitals near me");
            Toast.makeText(this, "Location unavailable, showing nearby hospitals",
                    Toast.LENGTH_SHORT).show();
        }

        Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
        try {
            startActivity(mapIntent);
        } catch (Exception e) {
            Intent web = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/"));
            startActivity(web);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showCurrentLocationOnMap();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
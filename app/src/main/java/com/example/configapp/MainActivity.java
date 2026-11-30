package com.example.configapp;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Context;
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

    //Stores an array of emergency services
    private final String[] emergencyNames = {
            "Ambulance", "Police", "Fire Brigade", "NHS Non-Emergency (111)"
    };
    //Stores an array of emergency numbers for the emergency services
    private final String[] emergencyNumbers = {
            "999", "999", "999", "111"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //The buttons found on the home screen, found using IDs from activity_main.xml
        Button buttonSOS = findViewById(R.id.buttonSOS);
        Button buttonFindServices = findViewById(R.id.buttonFindServices);
        Button buttonLocation = findViewById(R.id.buttonLocation);
        Button buttonContact = findViewById(R.id.buttonContact);
        Button buttonTasks = findViewById(R.id.buttonTasks);
        Button buttonSettings = findViewById(R.id.buttonSettings);

        //Takes the user to the other activities upon clicking a button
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
    //Method that handles the emergency services
    private void showEmergencyContacts() {
        new AlertDialog.Builder(this)
                //Makes the title of the pop-up box 'Emergency Support'
                .setTitle("Emergency Support")
                //Uses the emergency names array to show the different options
                //Action dial sends the user to the call screen with the emergency service number
                //already typed in for them
                .setItems(emergencyNames, (dialog, which) -> {
                    Intent dial = new Intent(Intent.ACTION_DIAL);
                    dial.setData(Uri.parse("tel:" + emergencyNumbers[which]));
                    startActivity(dial);
                })
                //Pressing cancel closes the pop-up box, no emergency to be had :(
                .setNegativeButton("Cancel", null)
                .show();
    }

    //Pressing location sends the user to Google Maps
    private void openGoogleMaps() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/"));
        //Tries to open Google Maps, if not the user will see a message telling them Google Maps
        //has failed to open, ActivityNotFoundException looks specifically for this issue
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Google Maps failed to open...", Toast.LENGTH_SHORT).show();
        }
    }
}
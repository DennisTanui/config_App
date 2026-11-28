package com.example.configapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings);

        Button btnSettings = findViewById(R.id.btnSettings);
        View settingsPanel = findViewById(R.id.settingsPanel);
        Button btnNotifications = findViewById(R.id.btnNotifications);
        Button btnPrivacy = findViewById(R.id.btnPrivacy);
        Button btnBrightness = findViewById(R.id.btnBrightness);
        Button btnLanguage = findViewById(R.id.btnLanguage);
        Button btnUpdates = findViewById(R.id.btnUpdates);

        btnSettings.setOnClickListener(v -> {
            if (settingsPanel.getVisibility() == View.VISIBLE) {
                settingsPanel.setVisibility(View.GONE);
            } else {
                settingsPanel.setVisibility(View.VISIBLE);
            }
        });

        btnNotifications.setOnClickListener(v ->
                Toast.makeText(this, "Notifications selected", Toast.LENGTH_SHORT).show());
        btnPrivacy.setOnClickListener(v ->
                Toast.makeText(this, "Privacy selected", Toast.LENGTH_SHORT).show());
        btnBrightness.setOnClickListener(v ->
                Toast.makeText(this, "Brightness selected", Toast.LENGTH_SHORT).show());
        btnLanguage.setOnClickListener(v ->
                Toast.makeText(this, "Language selected", Toast.LENGTH_SHORT).show());
        btnUpdates.setOnClickListener(v ->
                Toast.makeText(this, "Updates selected", Toast.LENGTH_SHORT).show());
    }
}

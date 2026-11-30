package com.example.configapp;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings);

        // Notifications: opens ConfiGo's notification settings
        findViewById(R.id.btnNotifications).setOnClickListener(v -> {
            Intent intent;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                intent = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
                intent.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
            } else {
                intent = appDetailsIntent();
            }
            openSafely(intent);
        });

        // Privacy: explains what the app does with data, with a link to permissions
        findViewById(R.id.btnPrivacy).setOnClickListener(v -> showPrivacyDialog());

        // Brightness: opens the phone's display settings
        // The brightness changes for the entire phone and not just the app
        findViewById(R.id.btnBrightness).setOnClickListener(v ->
                openSafely(new Intent(Settings.ACTION_DISPLAY_SETTINGS)));

        // Language: opens the phone's language settings
        findViewById(R.id.btnLanguage).setOnClickListener(v ->
                openSafely(new Intent(Settings.ACTION_LOCALE_SETTINGS)));

        // Updates: shows the installed app version
        findViewById(R.id.btnUpdates).setOnClickListener(v -> showVersionDialog());
    }

    //Used by notifications and privacy settings to open system settings for ConfiGo
    private Intent appDetailsIntent() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        return intent;
    }

    // Opens a system screen, and shows a message instead of crashing if the phone lacks it
    private void openSafely(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "This setting is not available on your phone",
                    Toast.LENGTH_SHORT).show();
        }
    }

    //Shows a prompt to the user with an explanation of how the app uses the user's personal information
    //and the user has the option to manage the app's permissions by clicking 'Manage Permission'
    //this takes the user out of the app
    private void showPrivacyDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Privacy")
                .setMessage("ConfiGo keeps your contacts and tasks on this phone. "
                        + "Your location is only used when you ask for it or in an emergency. "
                        + "You can change what the app is allowed to do at any time.")
                .setPositiveButton("Manage permissions",
                        (dialog, which) -> openSafely(appDetailsIntent()))
                .setNegativeButton("Close", null)
                .show();
    }

    //Shows the current version of the app, later versions might send the user to the Play Store
    //or to the local file system to find the latest APK for the app
    private void showVersionDialog() {
        String version = "unknown";
        try {
            version = getPackageManager()
                    .getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException ignored) { }

        new AlertDialog.Builder(this)
                .setTitle("About ConfiGo")
                .setMessage("Version " + version + "\nYou are using the latest build.")
                .setPositiveButton("OK", null)
                .show();
    }
}
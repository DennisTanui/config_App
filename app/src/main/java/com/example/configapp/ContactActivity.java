package com.example.configapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ContactActivity extends AppCompatActivity {

    private static final String PREFS = "contacts_prefs";
    private static final String KEY = "contacts";

    private EditText editName, editPhone;
    private TextView textEmpty;

    private final List<String[]> contacts = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private final List<String> displayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);


        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        Button buttonAdd = findViewById(R.id.buttonAddContact);
        ListView listContacts = findViewById(R.id.listContacts);
        textEmpty = findViewById(R.id.textEmpty);

        //Creates an adapter using ArrayAdapter, it converts the data into view items for the UI
        //The data is linked to the ArrayAdapter
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        listContacts.setAdapter(adapter);

        loadContacts();
        refreshList();

        buttonAdd.setOnClickListener(v -> addContact());

        //Clicking on a contact sends the user to the calling app
        listContacts.setOnItemClickListener((parent, view, position, id) -> {
            Intent dial = new Intent(Intent.ACTION_DIAL);
            dial.setData(Uri.parse("tel:" + contacts.get(position)[1]));
            startActivity(dial);
        });

        //Holding on a contact prompts the user to delete the contact
        listContacts.setOnItemLongClickListener((parent, view, position, id) -> {
            deleteContact(position);
            return true;
        });
    }

    //A function to add a new contact, at the top of the screen
    private void addContact() {
        //The input types are specified in activity_contact.xml to specify the user's expected
        //input type
        String name = editName.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Enter both name and phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        contacts.add(new String[]{name, phone});
        saveContacts();
        refreshList();

        editName.setText("");
        editPhone.setText("");
        Toast.makeText(this, "Contact saved", Toast.LENGTH_SHORT).show();
    }

    //Updates the contacts when the data changes to show to the user
    private void refreshList() {
        displayList.clear();
        //A for loop that iterates through the contacts list and shows each contact to the user
        for (String[] contact : contacts) {
            displayList.add(contact[0] + "\n" + contact[1]);
        }
        adapter.notifyDataSetChanged();
        textEmpty.setVisibility(contacts.isEmpty() ? TextView.VISIBLE : TextView.GONE);
    }

    private void saveContacts() {
        JSONArray array = new JSONArray();
        //Saves the contact's name and phone number to a JSON array
        try {
            for (String[] contact : contacts) {
                JSONObject obj = new JSONObject();
                obj.put("name", contact[0]);
                obj.put("phone", contact[1]);
                array.put(obj);
            }
            //Moved this into the try block so it only runs if try is successful
            //Shared Preferences stores and retrieves data in device storage in key/value pairs
            getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit().putString(KEY, array.toString()).apply();
        //Looks for errors when building JSON array and shows the error log in the console
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void loadContacts() {
        contacts.clear();
        //Retrieves a string from the contact preferences
        String json = getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "[]");
        try {
            //The data formats the retrieved string to a JSON array
            JSONArray array = new JSONArray(json);
            //The for loop iterates through all of the contacts and retrieves each contact
            //including their name and phone number
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                contacts.add(new String[]{obj.getString("name"), obj.getString("phone")});
            }
            //If there is an error parsing the JSON array / object an error log is shown in the console
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    //Moved this out of the listener into its own method for modularity and reusability
    //Holding the contact will prompt the user to cancel the delete action or to delete the contact
    private void deleteContact(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete contact")
                .setMessage("Delete " + contacts.get(position)[0] + "?")
                .setPositiveButton("Delete", (d, w) -> {
                    contacts.remove(position);
                    saveContacts();
                    refreshList();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
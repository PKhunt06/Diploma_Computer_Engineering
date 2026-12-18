// P-10 Develop an Android application to store data locally using SharedPreferences and access/modify it in different activities.


package com.example.p_10;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameInput, emailInput;
    Button saveButton, retrieveButton, cancelButton;

    private static final String PREFS_NAME = "UserPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);

        saveButton = findViewById(R.id.saveButton);
        retrieveButton = findViewById(R.id.retrieveButton);
        cancelButton = findViewById(R.id.cancelButton);

        SharedPreferences sharedPreferences =
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        saveButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString();
            String email = emailInput.getText().toString();

            SharedPreferences.Editor editor = sharedPreferences.edit();

            editor.putString("name", name);
            editor.putString("email", email);
            editor.putInt("age", 25);
            editor.putBoolean("isSubscribed", true);

            editor.apply();

            Toast.makeText(
                    this,
                    "Data saved",
                    Toast.LENGTH_SHORT
            ).show();
        });

        retrieveButton.setOnClickListener(v -> {

            String name = sharedPreferences.getString("name", "No Name");
            String email = sharedPreferences.getString("email", "No Email");
            int age = sharedPreferences.getInt("age", 0);
            boolean isSubscribed =
                    sharedPreferences.getBoolean("isSubscribed", false);

            nameInput.setText(name);
            emailInput.setText(email);

            Toast.makeText(
                    this,
                    "Retrieved:\nName: " + name
                            + "\nEmail: " + email
                            + "\nAge: " + age
                            + "\nSubscribed: " + isSubscribed,
                    Toast.LENGTH_LONG
            ).show();
        });

        cancelButton.setOnClickListener(v -> {
            nameInput.setText("");
            emailInput.setText("");
        });
    }
}

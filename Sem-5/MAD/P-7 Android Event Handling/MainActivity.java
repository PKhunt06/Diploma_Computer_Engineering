// P-7 Develop code to demonstrate different ways of Handling different events (onClick, onLongClick etc.) over Button, EditText etc. to perform action in Android application at run-time.

package com.example.p_7;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextUsername, editTextPassword;
    Button loginButton, resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);

        loginButton = findViewById(R.id.loginButton);
        resetButton = findViewById(R.id.resetButton);

        loginButton.setOnClickListener(v -> {

            String username = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    MainActivity.this,
                    "Please enter username and password",
                    Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent intent = new Intent(
                    MainActivity.this, activity2.class
                );

                intent.putExtra("USERNAME", username);
                startActivity(intent);
            }
        });

        resetButton.setOnClickListener(v -> {

            editTextUsername.setText("");
            editTextPassword.setText("");

        });
    }
}


package com.example.extra_1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText usernameEditText, passwordEditText;
    private Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);

        // Add TextWatchers to validate inputs
        usernameEditText.addTextChangedListener(inputWatcher);
        passwordEditText.addTextChangedListener(inputWatcher);

        // Set button click listener
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onLoginClick(v);
            }
        });
    }

    // TextWatcher to watch for changes in the username and password
    private final TextWatcher inputWatcher = new TextWatcher() {

        @Override
        public void beforeTextChanged(
                CharSequence charSequence,
                int start,
                int count,
                int after
        ) {
        }

        @Override
        public void onTextChanged(
                CharSequence charSequence,
                int start,
                int before,
                int count
        ) {
            // Validate email and password
            validateInputs();
        }

        @Override
        public void afterTextChanged(Editable editable) {
        }
    };

    // Method to validate email and password
    private void validateInputs() {

        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // Validate email
        boolean isEmailValid =
                Patterns.EMAIL_ADDRESS.matcher(username).matches();

        // Validate password (minimum 6 characters)
        boolean isPasswordValid = password.length() >= 6;

        // Enable login button if both inputs are valid
        loginButton.setEnabled(isEmailValid && isPasswordValid);
    }

    // OnClickListener for the login button
    public void onLoginClick(View view) {

        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // For demonstration, hardcoded check
        if (username.equals("parikshit@gmail.com")
                && password.equals("parikshit123")) {

            Toast.makeText(
                    this,
                    "Login Successful!",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            Toast.makeText(
                    this,
                    "Invalid username or password",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}

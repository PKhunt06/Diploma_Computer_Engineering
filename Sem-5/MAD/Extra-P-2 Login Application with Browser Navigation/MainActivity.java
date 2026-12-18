// Extra-P-2 Create a Login application. On successful login, open a browser with any URL.


package com.example.extra_2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText usernameEditText, passwordEditText;
    Button loginButton;

    final String validEmail = "parikshit@gmail.com";
    final String validPassword = "parikshit123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usernameEditText = findViewById(R.id.editTextUsername);
        passwordEditText = findViewById(R.id.editTextPassword);
        loginButton = findViewById(R.id.buttonLogin);

        loginButton.setOnClickListener(v -> {

            String email = usernameEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString();

            if (email.equals(validEmail) && password.equals(validPassword)) {

                // Open browser with URL
                String url = "https://tapidiploma.org/";

                Intent browserIntent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(url)
                );

                startActivity(browserIntent);

            } else {
                Toast.makeText(
                    MainActivity.this,
                    "Invalid credentials",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}

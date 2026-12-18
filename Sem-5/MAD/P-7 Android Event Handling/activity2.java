package com.example.p_7;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity2 extends AppCompatActivity {

    TextView welcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity2);

        welcomeText = findViewById(R.id.welcomeText);

        String username = getIntent().getStringExtra("USERNAME");

        welcomeText.setText("Welcome " + username + "!");
    }
}

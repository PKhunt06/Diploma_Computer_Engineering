
package com.example.p_9;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity2 extends AppCompatActivity {

    TextView infoTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        infoTextView = findViewById(R.id.textViewInfo);

        String name = getIntent().getStringExtra("name");
        String enrollment = getIntent().getStringExtra("enrollment");
        String department = getIntent().getStringExtra("department");
        String city = getIntent().getStringExtra("city");

        String displayText = "Name: " + name + "\n"
                + "Enrollment No: " + enrollment + "\n"
                + "Department: " + department + "\n"
                + "City: " + city;

        infoTextView.setText(displayText);
    }
}

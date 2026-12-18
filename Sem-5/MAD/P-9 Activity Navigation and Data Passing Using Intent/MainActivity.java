// P-9 Develop code to navigate between different activities and pass data from one activity to another activity using Intent.


package com.example.p_9;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameEditText, enrollmentEditText,
            departmentEditText, cityEditText;

    Button submitButton, cancelButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameEditText = findViewById(R.id.editTextName);
        enrollmentEditText = findViewById(R.id.editTextEnrollment);
        departmentEditText = findViewById(R.id.editTextDepartment);
        cityEditText = findViewById(R.id.editTextCity);

        submitButton = findViewById(R.id.buttonSubmit);
        cancelButton = findViewById(R.id.buttonCancel);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = nameEditText.getText().toString();
                String enrollment = enrollmentEditText.getText().toString();
                String department = departmentEditText.getText().toString();
                String city = cityEditText.getText().toString();

                Intent intent = new Intent(MainActivity.this, activity2.class);

                intent.putExtra("name", name);
                intent.putExtra("enrollment", enrollment);
                intent.putExtra("department", department);
                intent.putExtra("city", city);

                startActivity(intent);
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                nameEditText.setText("");
                enrollmentEditText.setText("");
                departmentEditText.setText("");
                cityEditText.setText("");
            }
        });
    }
}

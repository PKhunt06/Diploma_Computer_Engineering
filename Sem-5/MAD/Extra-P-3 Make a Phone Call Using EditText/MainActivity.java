// Extra-P-3 Create an application to call a specific phone number entered by the user in the EditText.


package com.example.extra_3;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CALL_PERMISSION = 1;

    private EditText phoneNumberEditText;
    private Button callButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneNumberEditText = findViewById(R.id.phoneNumberEditText);
        callButton = findViewById(R.id.callButton);

        callButton.setOnClickListener(view -> {

            String phoneNumber = phoneNumberEditText.getText()
                    .toString()
                    .trim();

            if (phoneNumber.isEmpty()) {
                Toast.makeText(
                    MainActivity.this,
                    "Please enter a phone number",
                    Toast.LENGTH_SHORT
                ).show();
            } else {
                makePhoneCall(phoneNumber);
            }
        });
    }

    private void makePhoneCall(String phoneNumber) {

        if (ContextCompat.checkSelfPermission(
                MainActivity.this,
                Manifest.permission.CALL_PHONE
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                MainActivity.this,
                new String[]{Manifest.permission.CALL_PHONE},
                REQUEST_CALL_PERMISSION
            );

        } else {
            startCall(phoneNumber);
        }
    }

    private void startCall(String phoneNumber) {

        String dial = "tel:" + phoneNumber;

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse(dial));

        startActivity(intent);
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        );

        if (requestCode == REQUEST_CALL_PERMISSION) {

            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                String phoneNumber = phoneNumberEditText.getText()
                        .toString()
                        .trim();

                if (!phoneNumber.isEmpty()) {
                    startCall(phoneNumber);
                }

            } else {
                Toast.makeText(
                    this,
                    "Permission DENIED to make calls",
                    Toast.LENGTH_SHORT
                ).show();
            }
        }
    }
}

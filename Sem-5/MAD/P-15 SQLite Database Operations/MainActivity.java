// P-15 Develop Android Application for local database connectivity and performing basic database operations (select, insert, update, delete) using SQLiteDatabase and SQLiteOpenHelper Classes.


package com.example.p_15;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
        implements View.OnClickListener {

    private DBHelper dbHelper;

    private EditText edtName, edtPhone, edtEmail, edtContactId;
    private Button btnInsert, btnUpdate, btnDelete, btnShow;
    private TextView tvResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        edtContactId = findViewById(R.id.edtContactId);

        btnInsert = findViewById(R.id.btnInsert);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnShow = findViewById(R.id.btnShow);

        tvResults = findViewById(R.id.tvResults);

        dbHelper = new DBHelper(this);

        // Set listeners
        btnInsert.setOnClickListener(this);
        btnUpdate.setOnClickListener(this);
        btnDelete.setOnClickListener(this);
        btnShow.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        int vid = v.getId();

        if (vid == R.id.btnInsert) {

            String name = edtName.getText().toString();
            String phone = edtPhone.getText().toString();
            String email = edtEmail.getText().toString();

            long res = dbHelper.insertContact(name, phone, email);

            if (res != -1) {
                Toast.makeText(
                        this,
                        "Contact Inserted",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "Insert Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else if (vid == R.id.btnUpdate) {

            if (edtContactId.getText().toString().isEmpty()) {
                Toast.makeText(
                        this,
                        "Enter Contact ID",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            int id = Integer.parseInt(
                    edtContactId.getText().toString()
            );

            String name = edtName.getText().toString();
            String phone = edtPhone.getText().toString();
            String email = edtEmail.getText().toString();

            int rows = dbHelper.updateContact(id, name, phone, email);

            if (rows > 0) {
                Toast.makeText(
                        this,
                        "Contact Updated",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "Update Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else if (vid == R.id.btnDelete) {

            if (edtContactId.getText().toString().isEmpty()) {
                Toast.makeText(
                        this,
                        "Enter Contact ID",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            int id = Integer.parseInt(
                    edtContactId.getText().toString()
            );

            int rows = dbHelper.deleteContact(id);

            if (rows > 0) {
                Toast.makeText(
                        this,
                        "Contact Deleted",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "Delete Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else if (vid == R.id.btnShow) {

            Cursor cursor = dbHelper.getAllContacts();

            StringBuilder sb = new StringBuilder();

            if (cursor != null && cursor.moveToFirst()) {

                do {
                    int cid = cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                    );

                    String name = cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    );

                    String phone = cursor.getString(
                            cursor.getColumnIndexOrThrow("phone")
                    );

                    String email = cursor.getString(
                            cursor.getColumnIndexOrThrow("email")
                    );

                    sb.append("ID: ").append(cid)
                            .append(", Name: ").append(name)
                            .append(", Phone: ").append(phone)
                            .append(", Email: ").append(email)
                            .append("\n");

                } while (cursor.moveToNext());

                cursor.close();

                tvResults.setText(sb.toString());

            } else {
                if (cursor != null) {
                    cursor.close();
                }

                tvResults.setText("No Contacts Found");
            }
        }
    }
}

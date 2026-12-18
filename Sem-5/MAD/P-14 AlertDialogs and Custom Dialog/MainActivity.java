// P-14 Develop Android Applications to demonstrate different AlertDialogs and the Custom Dialog.


package com.example.p_14;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Basic Layout Dialog
        findViewById(R.id.button).setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(MainActivity.this);

            builder.setTitle("Basic Layout")
                    .setMessage("This is a simple dialog with just a message.")
                    .setPositiveButton("OK", (dialog, which) -> {
                        Toast.makeText(
                                MainActivity.this,
                                "Basic Layout OK clicked",
                                Toast.LENGTH_SHORT
                        ).show();
                    });

            builder.show();
        });

        // Basic Custom Dialog
        findViewById(R.id.button5).setOnClickListener(v -> {

            View dialogView = LayoutInflater.from(MainActivity.this)
                    .inflate(R.layout.customdialog, null);

            EditText nameInput =
                    dialogView.findViewById(R.id.editTextText2);

            Button submitBtn =
                    dialogView.findViewById(R.id.button2);

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(MainActivity.this);

            builder.setView(dialogView)
                    .setTitle("Custom Dialog")
                    .setMessage("Please enter your name below.");

            AlertDialog dialog = builder.create();
            dialog.show();

            submitBtn.setOnClickListener(view -> {

                String name = nameInput.getText().toString().trim();

                if (!name.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "Hello, " + name + "!",
                            Toast.LENGTH_LONG
                    ).show();

                    dialog.dismiss();

                } else {
                    Toast.makeText(
                            MainActivity.this,
                            "Please enter your name.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });

        // Confirm Dialog
        findViewById(R.id.button6).setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(MainActivity.this);

            builder.setTitle("Confirm Dialog")
                    .setMessage("Do you want to proceed?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        Toast.makeText(
                                MainActivity.this,
                                "Confirmed!",
                                Toast.LENGTH_SHORT
                        ).show();
                    })
                    .setNegativeButton("No", (dialog, which) -> {
                        Toast.makeText(
                                MainActivity.this,
                                "Cancelled",
                                Toast.LENGTH_SHORT
                        ).show();

                        dialog.dismiss();
                    });

            builder.show();
        });

        // Customize Toolbar Dialog
        findViewById(R.id.button7).setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(MainActivity.this);

            builder.setTitle("Customize Toolbar")
                    .setMessage("Would you like to customize the toolbar?")
                    .setPositiveButton("Customize", (dialog, which) -> {
                        Toast.makeText(
                                MainActivity.this,
                                "Toolbar customization started!",
                                Toast.LENGTH_SHORT
                        ).show();
                    })
                    .setNegativeButton("Later", (dialog, which) -> {
                        Toast.makeText(
                                MainActivity.this,
                                "Maybe next time!",
                                Toast.LENGTH_SHORT
                        ).show();

                        dialog.dismiss();
                    });

            builder.show();
        });
    }
}

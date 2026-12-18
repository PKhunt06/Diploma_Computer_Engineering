// P-8 Develop code to demonstrate event handling of CheckBox and RadioButton selection.


package com.example.p_8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioButton rbComputer, rbIT, rbChemical;
    CheckBox cbCpp, cbJava, cbPython;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rbComputer = findViewById(R.id.radioButton);
        rbIT = findViewById(R.id.radioButton2);
        rbChemical = findViewById(R.id.radioButton3);

        cbCpp = findViewById(R.id.checkBox);
        cbJava = findViewById(R.id.checkBox2);
        cbPython = findViewById(R.id.checkBox4);

        btnSubmit = findViewById(R.id.button);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String dept = "";
                String langs = "";

                if (rbComputer.isChecked()) {
                    dept = "Computer";
                } else if (rbIT.isChecked()) {
                    dept = "IT";
                } else if (rbChemical.isChecked()) {
                    dept = "Chemical";
                }

                if (cbCpp.isChecked()) {
                    langs += "C++ ";
                }

                if (cbJava.isChecked()) {
                    langs += "Java ";
                }

                if (cbPython.isChecked()) {
                    langs += "Python ";
                }

                String result = "Your Department is:- " + dept
                        + "\nLanguages you know:- " + langs;

                Toast.makeText(
                        MainActivity.this,
                        result,
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}

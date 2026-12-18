// P-11 Develop code to implement ListView and Spinner views, perform add, update, and remove item operations, and 
//      implement item selection event handling over ListView and Spinner for an appropriate example.


package com.example.p_11;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd, btnUpdate, btnRemove;

    ArrayList<String> items;
    ArrayAdapter<String> adapter;

    int selectedIndex = -1;

    // Predefined languages to cycle through
    String[] languages = {
            "Java", "Kotlin", "Python", "C++", "JavaScript",
            "Swift", "Ruby", "Go", "Rust", "PHP"
    };

    int addIndex = 0;
    int updateIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        btnAdd = findViewById(R.id.button);
        btnUpdate = findViewById(R.id.button2);
        btnRemove = findViewById(R.id.button3);

        items = new ArrayList<>();

        // Start list with a few languages
        items.add("Java");
        items.add("Kotlin");
        items.add("Python");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);

        // Handle selected item
        listView.setOnItemClickListener((parent, view, position, id) -> {

            selectedIndex = position;

            Toast.makeText(
                    MainActivity.this,
                    "Selected: " + items.get(position),
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Add item
        btnAdd.setOnClickListener(v -> {

            items.add(languages[addIndex]);

            Toast.makeText(
                    MainActivity.this,
                    "Added: " + languages[addIndex],
                    Toast.LENGTH_SHORT
            ).show();

            addIndex = (addIndex + 1) % languages.length;

            adapter.notifyDataSetChanged();
        });

        // Update selected item
        btnUpdate.setOnClickListener(v -> {

            if (selectedIndex != -1) {

                String updatedLang = languages[updateIndex];

                items.set(selectedIndex, updatedLang);

                Toast.makeText(
                        MainActivity.this,
                        "Updated item to: " + updatedLang,
                        Toast.LENGTH_SHORT
                ).show();

                updateIndex = (updateIndex + 1) % languages.length;

                adapter.notifyDataSetChanged();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Select an item to update",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Remove selected item
        btnRemove.setOnClickListener(v -> {

            if (selectedIndex != -1) {

                String removedItem = items.get(selectedIndex);

                items.remove(selectedIndex);

                Toast.makeText(
                        MainActivity.this,
                        "Deleted: " + removedItem,
                        Toast.LENGTH_SHORT
                ).show();

                adapter.notifyDataSetChanged();

                selectedIndex = -1;

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Select an item to delete",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}

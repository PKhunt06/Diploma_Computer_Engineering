// P-16 Develop an Android Application to demonstrate the use of RecyclerView and CardView for displaying a list of items with multiple information.


package com.example.p_16;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ItemAdapter adapter;
    List<Item> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // Create sample data
        itemList = new ArrayList<>();

        itemList.add(new Item(
                "Android",
                "Mobile OS by Google",
                R.mipmap.ic_launcher
        ));

        itemList.add(new Item(
                "iOS",
                "Mobile OS by Apple",
                R.mipmap.ic_launcher
        ));

        itemList.add(new Item(
                "Windows",
                "OS by Microsoft",
                R.mipmap.ic_launcher
        ));

        itemList.add(new Item(
                "Linux",
                "Open Source OS",
                R.mipmap.ic_launcher
        ));

        // Add more items as necessary

        // Set up the Adapter for the RecyclerView
        adapter = new ItemAdapter(this, itemList);
        recyclerView.setAdapter(adapter);
    }
}

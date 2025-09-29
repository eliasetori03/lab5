package com.example.yourpackagename; // Change this to your actual package name

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RecyclerView.Adapter mAdapter;
    private RecyclerView.LayoutManager layoutManager;

    private final String[] myDataset = {
            "Apple", "Banana", "Orange", "Grape", "Strawberry", "Mango",
            "Pineapple", "Kiwi", "Blueberry", "Raspberry", "Lemon",
            "Lime", "Cherry", "Peach", "Plum"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Get a reference to your RecyclerView
        recyclerView = findViewById(R.id.myRecyclerView);

        // 2. Set the Layout Manager
        // A LinearLayoutManager shows items in a vertical or horizontal scrolling list.
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // 3. Specify the Adapter
        // Pass your data array to the custom adapter
        mAdapter = new MyAdapter(myDataset);
        recyclerView.setAdapter(mAdapter);
    }
}
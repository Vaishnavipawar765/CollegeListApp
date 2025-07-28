package com.example.collegelistapp;

import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    EditText nameET, locationEt;
    Button button;
    RecyclerView recyclerView;
    List<College> collegeList;
    CollegeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        nameET = findViewById(R.id.name);
        locationEt = findViewById(R.id.location);
        button = findViewById(R.id.button);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        collegeList = new ArrayList<>();
        collegeList.add(new College("VESIT", "Chembur"));
        collegeList.add(new College("DMPC", "Titwala"));
        collegeList.add(new College("GPT", "Thane"));
        collegeList.add(new College("KJ Somaiya", "Vidyavihar"));
        collegeList.add(new College("SPIT", "Andheri"));
        collegeList.add(new College("RAIT", "Nerul"));
        collegeList.add(new College("VJTI", "Matunga"));
        collegeList.add(new College("Xavier Institute", "Marine Lines"));
        collegeList.add(new College("Thakur College", "Kandivali"));
        collegeList.add(new College("Bhavan's College", "Andheri"));


        adapter = new CollegeAdapter(this, collegeList);
        recyclerView.setAdapter(adapter);

        button.setOnClickListener(v -> {
            String name = nameET.getText().toString().trim();
            String location = locationEt.getText().toString().trim();
            Toast.makeText(MainActivity.this, "Adding" + name + " - " + location, Toast.LENGTH_SHORT).show();


            if (!name.isEmpty() && !location.isEmpty()) {
                collegeList.add(new College(name, location));
                adapter.notifyItemInserted(collegeList.size() - 1);
                nameET.setText("");
                locationEt.setText("");

            } else {
                Toast.makeText(MainActivity.this, "Please enter both name and location", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

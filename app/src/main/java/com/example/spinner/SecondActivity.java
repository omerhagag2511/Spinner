package com.example.spinner;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Spinner spinner = findViewById(R.id.spinner);
        TextView infoText = findViewById(R.id.infoText);
        Button backButton = findViewById(R.id.backButton);

        long start = getIntent().getLongExtra("start", 0);
        long step = getIntent().getLongExtra("step", 1);
        int base = getIntent().getIntExtra("base", 10);

        ArrayList<Long> numbers = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        labels.add("Choose a number");

        for (int i = 0; i < 20; i++) {
            long number = start + step * i;
            numbers.add(number);
            labels.add(Long.toString(number, base).toUpperCase());
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        //2nd commit

    }
}
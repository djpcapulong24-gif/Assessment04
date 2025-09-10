package com.example.assessment04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etName, etBirthdate;
    Spinner spinnerSex;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etBirthdate = findViewById(R.id.etBirthdate);
        spinnerSex = findViewById(R.id.spinnerSex);
        btnNext = findViewById(R.id.btnNext);

        // Setup dropdown items
        String[] sexes = {"Male", "Female"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sexes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSex.setAdapter(adapter);

        // On button click → pass data to next activity
        btnNext.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String birthdate = etBirthdate.getText().toString();
            String sex = spinnerSex.getSelectedItem().toString();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("birthdate", birthdate);
            intent.putExtra("sex", sex);
            startActivity(intent);
        });
    }
}
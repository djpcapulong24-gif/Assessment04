package com.example.assessment04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class SecondActivity extends AppCompatActivity {
    TextView tvGreeting, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        // Get data from MainActivity
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String birthdate = intent.getStringExtra("birthdate");
        String sex = intent.getStringExtra("sex");

        // Prefix Mr. or Ms.
        String prefix = sex.equals("Male") ? "Mr. " : "Ms. ";
        tvGreeting.setText("Hi " + prefix + name);

        // Calculate age
        int age = calculateAge(birthdate);
        tvAge.setText("Your Age is: " + age);

        // Back button
        btnBack.setOnClickListener(v -> finish());
    }

    // Helper: Calculate Age from birthdate
    private int calculateAge(String birthdate) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date birthDate = sdf.parse(birthdate);
            Calendar dob = Calendar.getInstance();
            dob.setTime(birthDate);

            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
            if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }
            return age;
        } catch (Exception e) {
            return 0; // if invalid date
        }
    }
}
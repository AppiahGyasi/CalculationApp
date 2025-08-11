package com.example.calculationapp;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.calculationapp.R;

public class MainActivity2 extends AppCompatActivity {

    private EditText etHeight, etWeight;
    private Button btnCalculate;
    private TextView lblAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Initialize views
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        lblAnswer = findViewById(R.id.lblanswer);

        // Set up the calculate button click listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        try {
            // Get input values
            String heightStr = etHeight.getText().toString();
            String weightStr = etWeight.getText().toString();

            // Validate inputs
            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                lblAnswer.setText("Please enter both height and weight");
                return;
            }

            // Convert strings to numbers
            float height = Float.parseFloat(heightStr);
            float weight = Float.parseFloat(weightStr);

            // Validate positive numbers
            if (height <= 0 || weight <= 0) {
                lblAnswer.setText("Please enter valid measurements");
                return;
            }

            // Calculate BMI (weight in kg / height in meters squared)
            float bmi = weight / ((height / 100) * (height / 100));

            // Display result with one decimal place
            lblAnswer.setText(String.format("BMI: %.1f", bmi));

        } catch (NumberFormatException e) {
            lblAnswer.setText("Please enter valid numbers");
        }
    }
}
package com.example.devopsdemo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * A simple Android app for DevOps CI/CD pipeline training.
 * This app serves as a sample target for building, testing, and deployment pipelines.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView welcomeText = findViewById(R.id.welcomeText);
        welcomeText.setText("Welcome to DevOps Demo!\n\n" +
                "This app is used to practice\n" +
                "CI/CD pipelines for Android.\n\n" +
                "Build → Test → Deploy 🚀");
    }
}

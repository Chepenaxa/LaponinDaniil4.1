package com.example.laponindaniil4;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView textView = findViewById(R.id.textView);

        User user = getIntent().getParcelableExtra("user");

        if (user != null) {
            String info = "User Info:\n" +
                    "Name: " + user.getName() + "\n" +
                    "Company: " + user.getCompany() + "\n" +
                    "Age: " + user.getAge();
            textView.setText(info);
        }
    }
}
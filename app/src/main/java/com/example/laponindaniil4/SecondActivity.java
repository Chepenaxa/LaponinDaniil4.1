package com.example.laponindaniil4;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView textViewInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewInfo = findViewById(R.id.textViewInfo);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String age = extras.getString("age");
            String name = extras.getString("name");
            String company = extras.getString("company");

            String info = "Name: " + name + "\n" +
                    "Company: " + company + "\n" +
                    "Age: " + age;
            textViewInfo.setText(info);
        }
    }

    public void onAllowAccess(View view) {
        sendMessage("Доступ разрешен");
    }

    public void onDenyAccess(View view) {
        sendMessage("Доступ запрещен");
    }

    public void onCancel(View view) {
        setResult(RESULT_CANCELED);
        finish();
    }

    private void sendMessage(String message) {
        Intent data = new Intent();
        data.putExtra(MainActivity.ACCESS_MESSAGE, message);
        setResult(RESULT_OK, data);
        finish();
    }
}
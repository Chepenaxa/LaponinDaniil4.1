package com.example.laponindaniil4;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    public static final String AGE_KEY = "AGE_KEY";
    public static final String ACCESS_MESSAGE = "ACCESS_MESSAGE";

    private EditText editTextAge, editTextName, editTextCompany;
    private TextView textViewResult;

    ActivityResultLauncher<Intent> mStartForResult = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent intent = result.getData();
                        if (intent != null) {
                            String message = intent.getStringExtra(ACCESS_MESSAGE);
                            textViewResult.setText(message);
                        }
                    } else {
                        textViewResult.setText("Ошибка доступа");
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextAge = findViewById(R.id.editTextAge);
        editTextName = findViewById(R.id.editTextName);
        editTextCompany = findViewById(R.id.editTextCompany);
        textViewResult = findViewById(R.id.textViewResult);
    }

    public void goToSecondActivity(View view) {
        String age = editTextAge.getText().toString();
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("age", age);
        intent.putExtra("name", editTextName.getText().toString());
        intent.putExtra("company", editTextCompany.getText().toString());
        startActivity(intent);
    }

    public void goToSecondForResult(View view) {
        String age = editTextAge.getText().toString();
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(AGE_KEY, age);
        mStartForResult.launch(intent);
    }

    public void goToThirdActivity(View view) {
        String name = editTextName.getText().toString();
        String company = editTextCompany.getText().toString();
        int age = Integer.parseInt(editTextAge.getText().toString());
        User user = new User(name, company, age);
        Intent intent = new Intent(this, ThirdActivity.class);
        intent.putExtra("user", user);
        startActivity(intent);
    }

    public void goToFourthActivity(View view) {
        Intent intent = new Intent(this, FourthActivity.class);
        startActivity(intent);
    }

    public void goToFragmentActivity(View view) {
        Intent intent = new Intent(this, FragmentActivity.class);
        startActivity(intent);
    }
}
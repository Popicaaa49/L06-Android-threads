package com.example.lab06;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnThread = findViewById(R.id.btnThread);
        Button btnAsync = findViewById(R.id.btnAsync);

        btnThread.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            startActivity(intent);
        });

        btnAsync.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, AsyncGalleryActivity.class);
            startActivity(intent);
        });
    }
}

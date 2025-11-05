package com.example.lab06;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView textView;

    private int[] images = {
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5
    };

    private String[] descriptions = {
            "Imaginea 1",
            "Imaginea 2",
            "Imaginea 3",
            "Imaginea 4",
            "Imaginea 5"
    };

    private int index = 0;
    private boolean running = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView);

        Thread thread = new Thread(() -> {
            while (running) {
                runOnUiThread(() -> {
                    imageView.setImageResource(images[index]);
                    textView.setText(descriptions[index]);
                });

                index = (index + 1) % images.length;

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        thread.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        running = false;
    }
}

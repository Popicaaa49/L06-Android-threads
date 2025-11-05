package com.example.lab06;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class AsyncGalleryActivity extends AppCompatActivity {

    private ImageView imageViewAsync;
    private TextView textViewAsync;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_async);

        imageViewAsync = findViewById(R.id.imageViewAsync);
        textViewAsync = findViewById(R.id.textViewAsync);

        new GalleryTask().execute();
    }

    private class GalleryTask extends AsyncTask<Void, Integer, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            textViewAsync.setText("Începem prezentarea...");
        }

        @Override
        protected Void doInBackground(Void... voids) {
            for (int i = 0; i < images.length; i++) {
                publishProgress(i);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return null;
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            int i = values[0];
            imageViewAsync.setImageResource(images[i]);
            textViewAsync.setText(descriptions[i]);
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            textViewAsync.setText("Galerie terminată!");
        }
    }
}

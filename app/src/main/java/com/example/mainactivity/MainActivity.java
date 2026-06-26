package com.example.mainactivity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    ImageView catImage;
    ProgressBar progressBar;
    Bitmap currentBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        catImage = findViewById(R.id.catImage);
        progressBar = findViewById(R.id.progressBar);

        new CatImages().execute();
    }

    class CatImages extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            while (true) {
                try {
                    URL url = new URL("https://cataas.com/cat");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setConnectTimeout(10000);
                    connection.setReadTimeout(10000);

                    InputStream inputStream = connection.getInputStream();
                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

                    currentBitmap = bitmap;

                    publishProgress(0);

                    for (int i = 0; i < 100; i++) {
                        publishProgress(i);
                        Thread.sleep(50);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            progressBar.setProgress(values[0]);

            if (currentBitmap != null) {
                catImage.setImageBitmap(currentBitmap);
            }
        }
    }
}
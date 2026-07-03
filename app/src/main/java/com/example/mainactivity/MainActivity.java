package com.example.mainactivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private CharacterAdapter adapter;

    private ArrayList<com.example.mainactivity.Character> characters = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        adapter = new CharacterAdapter(this, characters);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            com.example.mainactivity.Character selectedCharacter = characters.get(position);

            Bundle bundle = new Bundle();
            bundle.putString("name", selectedCharacter.name);
            bundle.putString("height", selectedCharacter.height);
            bundle.putString("mass", selectedCharacter.mass);
            bundle.putString("hair", selectedCharacter.hair);

            FrameLayout frameLayout =
                    findViewById(R.id.detailsFrame);

            if(frameLayout == null)
            {
                // Phone

                Intent intent =
                        new Intent(MainActivity.this,
                                EmptyActivity.class);

                intent.putExtras(bundle);

                startActivity(intent);
            }
            else
            {
                // Tablet

                DetailsFragment fragment =
                        new DetailsFragment();

                fragment.setArguments(bundle);

                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.detailsFrame,
                                fragment)
                        .commit();
            }
        });

        new StarWarsTask().execute();
    }

    private class StarWarsTask extends AsyncTask<Void, Void, Void>
    {

        @Override
        protected Void doInBackground(Void... voids)
        {
            try
            {
                URL url = new URL(
                        "https://swapi.dev/api/people/?format=json");

                HttpURLConnection connection =
                        (HttpURLConnection)
                                url.openConnection();

                InputStream inputStream =
                        connection.getInputStream();

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(inputStream));

                StringBuilder response =
                        new StringBuilder();

                String line;

                while((line = reader.readLine()) != null)
                {
                    response.append(line);
                }

                JSONObject object =
                        new JSONObject(response.toString());

                JSONArray results =
                        object.getJSONArray("results");

                for(int i = 0; i < results.length(); i++)
                {
                    JSONObject person =
                            results.getJSONObject(i);

                    characters.add(
                            new Character(
                                    person.getString("name"),
                                    person.getString("height"),
                                    person.getString("mass"),
                                    person.getString("hair_color")
                            )
                    );
                }
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }

            return null;
        }

        @Override
        protected void onPostExecute(Void unused)
        {
            adapter.notifyDataSetChanged();
        }
    }
}
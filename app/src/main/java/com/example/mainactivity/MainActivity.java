
package com.example.mainactivity;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    EditText editText;
    Switch switchUrgent;
    Button buttonAdd;

    ArrayList<Todo> list = new ArrayList<>();
    TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        editText = findViewById(R.id.editText);
        switchUrgent = findViewById(R.id.switchUrgent);
        buttonAdd = findViewById(R.id.buttonAdd);

        adapter = new TodoAdapter();
        listView.setAdapter(adapter);

        // ✅ ADD BUTTON CLICK
        buttonAdd.setOnClickListener(v -> {

            String text = editText.getText().toString();

            if (!text.isEmpty()) {
                boolean urgent = switchUrgent.isChecked();

                list.add(new Todo(text, urgent));

                editText.setText(""); // clear input
                adapter.notifyDataSetChanged();
            }
        });

        // ✅ LONG CLICK DELETE
        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle(getString(R.string.delete_title))
                    .setMessage(getString(R.string.delete_msg) + position)
                    .setPositiveButton("Yes", (dialog, which) -> {
                        list.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();

            return true;
        });
    }

    // ✅ ADAPTER CLASS
    class TodoAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return list.size();
        }

        @Override
        public Object getItem(int position) {
            return list.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            if (convertView == null) {
                convertView = getLayoutInflater().inflate(R.layout.todo_item, parent, false);
            }

            TextView textView = convertView.findViewById(R.id.textTodo);
            Todo todo = list.get(position);

            textView.setText(todo.text);

            if (todo.urgent) {
                convertView.setBackgroundColor(Color.RED);
                textView.setTextColor(Color.WHITE);
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
                textView.setTextColor(Color.BLACK);
            }

            return convertView;
        }
    }
}


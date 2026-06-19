
package com.example.mainactivity;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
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

    TodoDbHelper dbHelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        editText = findViewById(R.id.editText);
        switchUrgent = findViewById(R.id.switchUrgent);
        buttonAdd = findViewById(R.id.buttonAdd);

        dbHelper = new TodoDbHelper(this);
        db = dbHelper.getWritableDatabase();

        adapter = new TodoAdapter();
        listView.setAdapter(adapter);

        loadTodos();

        buttonAdd.setOnClickListener(v -> {

            String text = editText.getText().toString();

            if (!text.isEmpty()) {
                boolean urgent = switchUrgent.isChecked();

                ContentValues values = new ContentValues();
                values.put(TodoDbHelper.COL_TEXT, text);
                values.put(TodoDbHelper.COL_URGENCY, String.valueOf(urgent));
                db.insert(TodoDbHelper.TABLE_NAME, null, values);
                list.add(new Todo(text, urgent));
                adapter.notifyDataSetChanged();

                editText.setText("");
            }
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle(getString(R.string.delete_title))
                    .setMessage(getString(R.string.delete_msg))
                    .setPositiveButton("Yes", (dialog, which) -> {

                        Todo todo = list.get(position);

                        db.delete(
                                TodoDbHelper.TABLE_NAME,
                                TodoDbHelper.COL_TEXT + "=?",
                                new String[]{todo.text}
                        );

                        list.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();

            return true;
        });
    }

    public void loadTodos() {
        Cursor cursor = db.query(
                TodoDbHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        printCursor(cursor);

        while (cursor.moveToNext()) {
            String text = cursor.getString(
                    cursor.getColumnIndexOrThrow(TodoDbHelper.COL_TEXT));
            String urgency = cursor.getString(
                    cursor.getColumnIndexOrThrow(TodoDbHelper.COL_URGENCY));

            boolean urgent = urgency.equals("true");

            list.add(new Todo(text, urgent));
        }

        cursor.close();
    }

    public void printCursor(Cursor c) {

        Log.i("DB_VERSION", "Version: " + db.getVersion());
        Log.i("CURSOR", "Column count: " + c.getColumnCount());

        for (String name : c.getColumnNames()) {
            Log.i("COLUMN_NAME", name);
        }

        Log.i("CURSOR", "Row count: " + c.getCount());

        c.moveToPosition(-1);

        while (c.moveToNext()) {
            StringBuilder row = new StringBuilder();

            for (int i = 0; i < c.getColumnCount(); i++) {
                row.append(c.getColumnName(i))
                        .append("=")
                        .append(c.getString(i))
                        .append(" ");
            }

            Log.i("ROW_DATA", row.toString());
        }

        c.moveToPosition(-1);
    }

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
                convertView = getLayoutInflater()
                        .inflate(R.layout.todo_item, parent, false);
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

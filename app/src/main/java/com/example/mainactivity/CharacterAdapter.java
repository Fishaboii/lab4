package com.example.mainactivity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class CharacterAdapter extends BaseAdapter {

    Context context;
    ArrayList<com.example.mainactivity.Character> characters;

    public CharacterAdapter(Context context,
                            ArrayList<Character> characters)
    {
        this.context = context;
        this.characters = characters;
    }

    @Override
    public int getCount() {
        return characters.size();
    }

    @Override
    public Object getItem(int position) {
        return characters.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent)
    {
        TextView tv = new TextView(context);

        tv.setPadding(20,20,20,20);

        tv.setText(characters.get(position).name);

        tv.setTextSize(20);

        return tv;
    }
}
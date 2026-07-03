package com.example.mainactivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {

    public DetailsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState)
    {
        View view = inflater.inflate(
                R.layout.fragment_details,
                container,
                false);

        Bundle args = getArguments();

        if(args != null)
        {
            ((TextView)view.findViewById(R.id.nameText))
                    .setText(args.getString("name"));

            ((TextView)view.findViewById(R.id.heightText))
                    .setText(args.getString("height"));

            ((TextView)view.findViewById(R.id.massText))
                    .setText(args.getString("mass"));

            ((TextView)view.findViewById(R.id.hairText))
                    .setText(args.getString("hair"));
        }

        return view;
    }
}
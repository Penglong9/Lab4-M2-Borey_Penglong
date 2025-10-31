package com.example.mymapproject.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.mymapproject.R;

public class HomeFragment extends Fragment {
    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState){
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        TextView tv = root.findViewById(R.id.tvHomeLastExpense);
        tv.setText("My last expense was 0"); // static default, update later if you persist
        return root;
    }
}
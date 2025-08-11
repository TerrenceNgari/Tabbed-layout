package com.example.tabbedlayout;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

public class SportsFragment extends Fragment {
    public SportsFragment() {
        // Empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        // Layout inflater for this fragment
        return inflater.inflate(R.layout.fragment_sports, container, false);
    }

}

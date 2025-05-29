package com.example.hyvinvointi;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.navigation.Navigation;



public class MenuFragment extends Fragment {

    public MenuFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menu, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnSleep = view.findViewById(R.id.btnSleep);
        Button btnExercise = view.findViewById(R.id.btnExercise);
        Button btnViewEntries = view.findViewById(R.id.btnViewEntries);

        btnSleep.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_sleep)
        );

        btnExercise.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_exercise)
        );

        btnViewEntries.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_entries)
        );
    }
}

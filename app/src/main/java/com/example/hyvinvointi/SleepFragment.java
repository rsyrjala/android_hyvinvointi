package com.example.hyvinvointi;


import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SleepFragment extends Fragment {

    private EditText sleepHoursInput;
    private NumberPicker moodPicker;
    private EditText noteInput;

    public SleepFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sleep, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sleepHoursInput = view.findViewById(R.id.editTextSleepHours);
        moodPicker = view.findViewById(R.id.moodPicker);
        noteInput = view.findViewById(R.id.editTextNote);
        Button saveButton = view.findViewById(R.id.buttonSaveSleep);

        moodPicker.setMinValue(1);
        moodPicker.setMaxValue(5);

        saveButton.setOnClickListener(v -> {
            String sleepStr = sleepHoursInput.getText().toString().trim();
            String note = noteInput.getText().toString().trim();
            int mood = moodPicker.getValue();

            if (TextUtils.isEmpty(sleepStr)) {
                Toast.makeText(getContext(), "Syötä unen määrä.", Toast.LENGTH_SHORT).show();
                return;
            }

            double sleepHours;
            try {
                sleepHours = Double.parseDouble(sleepStr);
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Unen määrän pitää olla numero.", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Tallenna tiedot Room-tietokantaan
            Toast.makeText(getContext(), "Tallennettu: " + sleepHours + "h, fiilis: " + mood, Toast.LENGTH_SHORT).show();

            // Tyhjennä kentät
            sleepHoursInput.setText("");
            noteInput.setText("");
            moodPicker.setValue(3);
        });
    }
}

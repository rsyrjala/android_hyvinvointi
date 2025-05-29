package com.example.hyvinvointi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.room.Room;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class EntryFragment extends Fragment {

    private AppDatabase db;
    private WellbeingEntryDAO dao;

    private EditText sleepInput, moodInput, notesInput;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_entry, container, false);

        // UI-elementit
        sleepInput = view.findViewById(R.id.editTextSleep);
        moodInput = view.findViewById(R.id.editTextMood);
        notesInput = view.findViewById(R.id.editTextNotes);
        Button saveButton = view.findViewById(R.id.buttonSave);

        // Room DB
        db = Room.databaseBuilder(requireContext(),
                AppDatabase.class, "hyvinvointi-db").allowMainThreadQueries().build();
        // dao = db.wellbeingEntryDao();

        saveButton.setOnClickListener(v -> saveEntry());

        return view;
    }

    private void saveEntry() {
        try {
            float sleep = Float.parseFloat(sleepInput.getText().toString());
            int mood = Integer.parseInt(moodInput.getText().toString());
            String notes = notesInput.getText().toString();

            // Päivämäärä merkkijonona
            String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            WellbeingEntry entry = new WellbeingEntry(date, sleep, mood, notes);
            dao.insert(entry);

            Toast.makeText(getContext(), "Tallennettu!", Toast.LENGTH_SHORT).show();
            sleepInput.setText("");
            moodInput.setText("");
            notesInput.setText("");

        } catch (Exception e) {
            Toast.makeText(getContext(), "Tarkista syötteet", Toast.LENGTH_SHORT).show();
        }
    }
}


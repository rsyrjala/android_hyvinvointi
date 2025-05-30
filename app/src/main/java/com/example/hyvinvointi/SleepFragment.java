package com.example.hyvinvointi;


import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Fragmentti unitietueen lisäämiseksi
 */
public class SleepFragment extends Fragment {

    private TextView tvDate;
    private Calendar selectedDate;
    private EditText editTextSleepHours;
    private RatingBar ratingBarSleep;

    private Button buttonCancelSleep, buttonSaveSleep;

    /**
     * oletuskonstruktori
     */
    public SleepFragment() {

    }

    /**
     * Luo fragmentin näkymän
     *
     * @param inflater The LayoutInflater object that can be used to inflate
     * any views in the fragment,
     * @param container If non-null, this is the parent view that the fragment's
     * UI should be attached to.  The fragment should not add the view itself,
     * but this can be used to generate the LayoutParams of the view.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     *
     * @return luotu näkymä
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sleep, container, false);
    }

    /**
     * Asettaa näkymän kuuntelijat ja alustaa komponentit
     *
     * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvDate = view.findViewById(R.id.tvDate);
        buttonCancelSleep = view.findViewById(R.id.buttonCancelSleep);
        buttonSaveSleep = view.findViewById(R.id.buttonSaveSleep);
        selectedDate = Calendar.getInstance();
        editTextSleepHours = view.findViewById(R.id.editTextSleepHours);
        ratingBarSleep = view.findViewById(R.id.ratingBarSleep);


        updateDateText();


        tvDate.setOnClickListener(v -> {
            int year = selectedDate.get(Calendar.YEAR);
            int month = selectedDate.get(Calendar.MONTH);
            int day = selectedDate.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                    (DatePicker view1, int y, int m, int d) -> {
                        selectedDate.set(Calendar.YEAR, y);
                        selectedDate.set(Calendar.MONTH, m);
                        selectedDate.set(Calendar.DAY_OF_MONTH, d);
                        updateDateText();
                    }, year, month, day);

            datePickerDialog.show();
        });


        buttonCancelSleep.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.menuFragment);
        });

        buttonSaveSleep.setOnClickListener(v -> {
            String durationStr = editTextSleepHours.getText().toString();
            float quality = ratingBarSleep.getRating();
            String dateStr = tvDate.getText().toString();

            if (durationStr.isEmpty()) {
                Toast.makeText(getContext(), "Syötä unen kesto", Toast.LENGTH_SHORT).show();
                return;
            }

            float duration;
            try {
                duration = Float.parseFloat(durationStr);
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Virheellinen unen kesto", Toast.LENGTH_SHORT).show();
                return;
            }

            long dateMillis = convertDateStringToMillis(dateStr);

            SleepEntry entry = new SleepEntry();
            entry.setSleepDuration(duration);
            entry.setSleepQuality(quality);
            entry.setDate(dateMillis);

            new Thread(() -> {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                db.sleepEntryDao().insert(entry);
            }).start();

            Toast.makeText(getContext(), "Unimerkintä tallennettu", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(v).navigate(R.id.menuFragment);
        });

    }


    /**
     * Päivittää päivänmäärän valitun päivänmäärän mukaan
     */
    private void updateDateText() {
        int year = selectedDate.get(Calendar.YEAR);
        int month = selectedDate.get(Calendar.MONTH) + 1; // Kuukaudet 0-11
        int day = selectedDate.get(Calendar.DAY_OF_MONTH);
        String dateStr = String.format("%02d.%02d.%d", day, month, year);
        tvDate.setText(dateStr);
    }

    /**
     * Muuttaa päivänmäärämerkkijonon millisekunneiksi
     * @param dateStr päivänmäärä muodossa dd.mm.yyyy
     * @return päivänmäärä millisekunteina
     */
    private long convertDateStringToMillis(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
            Date date = sdf.parse(dateStr);
            return date != null ? date.getTime() : 0;
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }
}


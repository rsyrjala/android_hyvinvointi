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
import android.widget.TextView;

import java.util.Calendar;

public class SleepFragment extends Fragment {

    private TextView tvDate;
    private Calendar selectedDate;
    private Button buttonCancelSleep;

    public SleepFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sleep, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvDate = view.findViewById(R.id.tvDate);
        buttonCancelSleep = view.findViewById(R.id.buttonCancelSleep);
        selectedDate = Calendar.getInstance();

        updateDateText();

        // Kun käyttäjä klikkaa päivämäärää, avataan DatePickerDialog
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

        // Peruuta-napin toiminto: Navigoi takaisin valikkoon (tai haluamaasi)
        buttonCancelSleep.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.menuFragment);
        });

        // TODO: Lisää tähän uni- ja fiilis-kenttien käsittely ja tallennus
    }

    private void updateDateText() {
        int year = selectedDate.get(Calendar.YEAR);
        int month = selectedDate.get(Calendar.MONTH) + 1; // Kuukaudet 0-11
        int day = selectedDate.get(Calendar.DAY_OF_MONTH);
        String dateStr = String.format("%02d.%02d.%d", day, month, year);
        tvDate.setText(dateStr);
    }
}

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

import java.util.Calendar;

/**
 * Fragmentti, joka vastaa liikuntatiedon lisäämisestä.
 */
public class ExerciseFragment extends Fragment {

    private TextView tvDate;
    private EditText etExerciseType, etDuration;
    private RatingBar rbFeeling;
    private Button buttonSaveExercise;
    private Button buttonCancelExercise;
    private Calendar selectedDate;

    /**
     * Oletuskonstruktori
     */
    public ExerciseFragment() {
    }

    /**
     * Luo ja palauttaa fragmentin näkymän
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
        return inflater.inflate(R.layout.fragment_exercise, container, false);
    }

    /**
     * Kutsutaan kun näkymä luotu. Alustaa käyttöliittymän komponentit
     *
     * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvDate = view.findViewById(R.id.tvDateExercise);
        etExerciseType = view.findViewById(R.id.editExerciseType);
        etDuration = view.findViewById(R.id.editExerciseDuration);
        rbFeeling = view.findViewById(R.id.ratingExerciseFeeling);
        buttonCancelExercise = view.findViewById(R.id.buttonCancelExercise);

        selectedDate = Calendar.getInstance();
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

        buttonSaveExercise = view.findViewById(R.id.buttonSaveExercise);

        buttonSaveExercise.setOnClickListener(v -> {
            String type = etExerciseType.getText().toString();
            String durationStr = etDuration.getText().toString();
            float feeling = rbFeeling.getRating();

            if (type.isEmpty() || durationStr.isEmpty()) {

                return;
            }

            double duration = Double.parseDouble(durationStr);
            long date = selectedDate.getTimeInMillis();

            ExerciseEntry entry = new ExerciseEntry();
            entry.setType(type);
            entry.setDuration(duration);
            entry.setFeeling(feeling);
            entry.setDate(date);


            new Thread(() -> {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                db.exerciseDao().insert(entry);
            }).start();


            Navigation.findNavController(v).navigate(R.id.menuFragment);
        });

        buttonCancelExercise.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.menuFragment);
        });
    }

    /**
     * Päivittää päivämäärätekstin valitun päivän mukaan
     */
    private void updateDateText() {
        int day = selectedDate.get(Calendar.DAY_OF_MONTH);
        int month = selectedDate.get(Calendar.MONTH) + 1;
        int year = selectedDate.get(Calendar.YEAR);
        tvDate.setText(day + "." + month + "." + year);
    }
}

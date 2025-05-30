package com.example.hyvinvointi;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.Calendar;
import java.util.List;

/**
 * Fragmentti, joka näyttää käyttäjän tämän viikon merkinnät.
 * Näyttää myös yhteenvedon: harjoitusten kokonaiskesto, keskimääräinen fiilis, unen kesto ja laatu.
 */
public class EntryListFragment extends Fragment {

    private RecyclerView recyclerView;
    private ExerciseAdapter adapter;
    private TextView tvTotalDuration, tvAverageFeeling, tvAverageSleepDuration, tvAverageSleepQuality;
    private ExerciseViewModel viewModel;

    /**
     * Oletuskonstruktori
     */
    public EntryListFragment() {}

    /**
     * Luo fragmentin ulkoasun
     *
     * @param inflater The LayoutInflater object that can be used to inflate
     * any views in the fragment,
     * @param container If non-null, this is the parent view that the fragment's
     * UI should be attached to.  The fragment should not add the view itself,
     * but this can be used to generate the LayoutParams of the view.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     *
     * @return
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_entry_list, container, false);
    }

    /**
     * Kutsutaan kun näkymä on luotu. Alustetaan komponentit ja asetetaan tarkkailijat
     *
     * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        recyclerView = view.findViewById(R.id.recyclerEntries);
        tvTotalDuration = view.findViewById(R.id.tvTotalDuration);
        tvAverageFeeling = view.findViewById(R.id.tvAverageFeeling);
        tvAverageSleepDuration = view.findViewById(R.id.tvAverageSleepDuration);
        tvAverageSleepQuality = view.findViewById(R.id.tvAverageSleepQuality);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ExerciseAdapter();
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(ExerciseViewModel.class);
        SleepViewModel sleepViewModel = new ViewModelProvider(this,
                ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().getApplication()))
                .get(SleepViewModel.class);


        long startOfWeek = getStartOfWeekMillis();
        long endOfWeek = getEndOfWeekMillis();

        viewModel.getExercisesBetween(startOfWeek, endOfWeek).observe(getViewLifecycleOwner(), new Observer<List<ExerciseEntry>>() {
            @Override
            public void onChanged(List<ExerciseEntry> entries) {
                adapter.submitList(entries);

                double totalHours = 0;
                double totalFeeling = 0;

                for (ExerciseEntry entry : entries) {
                    totalHours += entry.getDuration();
                    totalFeeling += entry.getFeeling();
                }

                tvTotalDuration.setText(getString(R.string.updated_label_total_duration, totalHours));

                if (!entries.isEmpty()) {
                    double avgFeeling = totalFeeling / entries.size();
                    tvAverageFeeling.setText(getString(R.string.updated_label_average_feeling, avgFeeling));
                } else {
                    tvAverageFeeling.setText(getString(R.string.updated_label_average_feeling));
                }
            }
        });

        sleepViewModel.getEntriesBetween(startOfWeek, endOfWeek).observe(getViewLifecycleOwner(), sleepEntries -> {
            double totalSleep = 0;
            double totalQuality = 0;

            for (SleepEntry entry : sleepEntries) {
                totalSleep += entry.getSleepDuration();
                totalQuality += entry.getSleepQuality();
            }

            if (!sleepEntries.isEmpty()) {
                double avgSleep = totalSleep / sleepEntries.size();
                double avgQuality = totalQuality / sleepEntries.size();

                tvAverageSleepDuration.setText(getString(R.string.label_average_sleep, avgSleep));
                tvAverageSleepQuality.setText(getString(R.string.label_average_quality, avgQuality));
            } else {
                tvAverageSleepDuration.setText(getString(R.string.label_average_sleep));
                tvAverageSleepQuality.setText(getString(R.string.label_average_quality));
            }
        });
    }

    /**
     * Palautaa kuluvan viikon alun
     * @return viikon alku
     */
    private long getStartOfWeekMillis() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    /**
     * Palauttaa kuluvan viikon lopun
     * @return viikon loppu
     */
    private long getEndOfWeekMillis() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        cal.add(Calendar.DAY_OF_WEEK, 7);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTimeInMillis();
    }
}

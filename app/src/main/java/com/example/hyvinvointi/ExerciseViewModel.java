package com.example.hyvinvointi;


import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

/**
 * ViewModel, joka toimii liikuntatietojen välitäjänä
 */
public class ExerciseViewModel extends AndroidViewModel {

    private final ExerciseRepository repository;
    private final LiveData<List<ExerciseEntry>> allEntries;

    public ExerciseViewModel(@NonNull Application application) {
        super(application);
        repository = new ExerciseRepository(application);
        allEntries = repository.getAllEntries();
    }

    /**
     * Palauttaa kaikki liikuntaentryt LiveData-muodossa
     * @return kaikki tietueet
     */
    public LiveData<List<ExerciseEntry>> getAllEntries() {
        return allEntries;
    }

    /**
     * Lisää liikuntatietueen
     * @param entry lisättävä liikuntatietue
     */
    public void insert(ExerciseEntry entry) {
        repository.insert(entry);
    }

    /**
     * Poistaa liikuntatietueen
     * @param entry poistettava liikuntatietue
     */
    public void delete(ExerciseEntry entry) {
        repository.delete(entry);
    }

    /**
     * Hakee liikuntatietueen aikaväliltä
     * @param start aikavälin alku
     * @param end aikavälin loppu
     * @return LiveData-lista valitulla aikavälillä
     */
    public LiveData<List<ExerciseEntry>> getExercisesBetween(long start, long end) {
        return repository.getExercisesBetween(start, end);
    }

}


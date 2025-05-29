package com.example.hyvinvointi;


import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class ExerciseViewModel extends AndroidViewModel {

    private final ExerciseRepository repository;
    private final LiveData<List<ExerciseEntry>> allEntries;

    public ExerciseViewModel(@NonNull Application application) {
        super(application);
        repository = new ExerciseRepository(application);
        allEntries = repository.getAllEntries();
    }

    public LiveData<List<ExerciseEntry>> getAllEntries() {
        return allEntries;
    }

    public void insert(ExerciseEntry entry) {
        repository.insert(entry);
    }

    public void delete(ExerciseEntry entry) {
        repository.delete(entry);
    }
    public LiveData<List<ExerciseEntry>> getExercisesBetween(long start, long end) {
        return repository.getExercisesBetween(start, end);
    }

}


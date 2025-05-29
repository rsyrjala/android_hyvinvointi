package com.example.hyvinvointi;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class ExerciseRepository {
    private final ExerciseEntryDAO exerciseDao;
    private final LiveData<List<ExerciseEntry>> allEntries;

    public ExerciseRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        exerciseDao = db.exerciseDao();
        allEntries = exerciseDao.getAllEntries();
    }

    public LiveData<List<ExerciseEntry>> getAllEntries() {
        return allEntries;
    }

    public void insert(ExerciseEntry entry) {
        AppDatabase.databaseWriteExecutor.execute(() -> exerciseDao.insert(entry));
    }

    public void delete(ExerciseEntry entry) {
        AppDatabase.databaseWriteExecutor.execute(() -> exerciseDao.delete(entry));
    }
    public LiveData<List<ExerciseEntry>> getExercisesBetween(long start, long end) {
        return exerciseDao.getEntriesBetween(start, end);
    }

}

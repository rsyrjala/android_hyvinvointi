package com.example.hyvinvointi;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class SleepRepository {
    private SleepEntryDAO dao;

    public SleepRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        dao = db.sleepEntryDao();
    }

    public LiveData<List<SleepEntry>> getEntriesBetween(long start, long end) {
        return dao.getEntriesBetween(start, end);
    }
}


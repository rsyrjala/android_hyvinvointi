package com.example.hyvinvointi;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface SleepEntryDAO {
    @Insert
    void insert(SleepEntry entry);

    @Query("SELECT * FROM sleep_entries WHERE date BETWEEN :start AND :end")
    LiveData<List<SleepEntry>> getEntriesBetween(long start, long end);
}


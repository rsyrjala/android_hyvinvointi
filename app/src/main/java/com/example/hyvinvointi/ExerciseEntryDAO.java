package com.example.hyvinvointi;



import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ExerciseEntryDAO {
    @Insert
    void insert(ExerciseEntry entry);

    @Delete
    void delete(ExerciseEntry entry);

    @Query("SELECT * FROM exercise_entries ORDER BY date ASC")
    LiveData<List<ExerciseEntry>> getAllEntries();

    @Query("SELECT * FROM exercise_entries WHERE date BETWEEN :start AND :end ORDER BY date ASC")
    LiveData<List<ExerciseEntry>> getEntriesBetween(long start, long end);


}

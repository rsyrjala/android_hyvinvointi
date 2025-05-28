package com.example.hyvinvointi;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;


import java.util.List;

@Dao
public interface WellbeingEntryDAO {

    @Insert
    void insert(WellbeingEntry entry);

    @Query("SELECT * FROM wellbeing_entries ORDER BY date DESC")
    List<WellbeingEntry> getAllEntries();

    @Query("DELETE FROM wellbeing_entries")
    void deleteAll();
}

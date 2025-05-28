package com.example.hyvinvointi;

import androidx.room.Database;
import androidx.room.RoomDatabase;



@Database(entities = {WellbeingEntry.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract WellbeingEntryDAO wellbeingEntryDao();
}

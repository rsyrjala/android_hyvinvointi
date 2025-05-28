package com.example.hyvinvointi;

import androidx.room.Entity;
import androidx.room.PrimaryKey;



    @Entity(tableName = "wellbeing_entries")
    public class WellbeingEntry {

        @PrimaryKey(autoGenerate = true)
        public int id;

        public String date;       // esim. "2025-05-28"
        public float sleepHours;  // unen määrä tunneissa
        public int mood;          // fiilis 1-5
        public String notes;      // päiväkirjamerkintä

        public WellbeingEntry(String date, float sleepHours, int mood, String notes) {
            this.date = date;
            this.sleepHours = sleepHours;
            this.mood = mood;
            this.notes = notes;
        }
    }



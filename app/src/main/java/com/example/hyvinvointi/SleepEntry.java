package com.example.hyvinvointi;

package com.example.hyvinvointi;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sleep_entries")
public class SleepEntry {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long date;
    private float sleepDuration; // tuntia
    private float sleepQuality;  // asteikolla 1–5

    // Getterit ja setterit
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getDate() { return date; }
    public void setDate(long date) { this.date = date; }

    public float getSleepDuration() { return sleepDuration; }
    public void setSleepDuration(float sleepDuration) { this.sleepDuration = sleepDuration; }

    public float getSleepQuality() { return sleepQuality; }
    public void setSleepQuality(float sleepQuality) { this.sleepQuality = sleepQuality; }
}


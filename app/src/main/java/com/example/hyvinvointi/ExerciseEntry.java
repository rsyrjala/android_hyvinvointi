package com.example.hyvinvointi;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "exercise_entries")
public class ExerciseEntry {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String type;
    private double duration;
    private float feeling;
    private long date;

    // GETTERIT JA SETTERIT
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public float getFeeling() {
        return feeling;
    }

    public void setFeeling(float feeling) {
        this.feeling = feeling;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }
}


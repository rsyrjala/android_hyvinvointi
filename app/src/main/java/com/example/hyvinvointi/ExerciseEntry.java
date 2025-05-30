package com.example.hyvinvointi;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entiteetti, joka edustaa yksittäisiä liikuntamerkintöjä tietokannassa.
 * Syötteet tallennetaan "exercise_entries" tauluun
 */
@Entity(tableName = "exercise_entries")
public class ExerciseEntry {

    /**
     * Yksilöllinen ID
     */
    @PrimaryKey(autoGenerate = true)
    private long id;

    /**
     * Suorituksen tyyppi (juoksu, koripallo jne.)
     */
    private String type;
    /**
     * Suorituksen kesto tunteina
     */
    private double duration;
    /**
     * Käyttäjän tunne suorituksen jälkeen asteikolla 1-5
     */
    private float feeling;
    /**
     * Suorituksen päivänmäärä
     */
    private long date;


    /**
     * Getteri ID:lle
     * @return id
     */
    public long getId() {
        return id;
    }

    /**
     * Setteri ID:lle
     * @param id
     */
    public void setId(long id) {
        this.id = id;
    }

    /**
     * Getteri suorituksen tyypille
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * Setteri tyypille
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Getteri kestolle
     * @return duration
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Setteri kestolle
     * @param duration
     */
    public void setDuration(double duration) {
        this.duration = duration;
    }

    /**
     * Getteri fiilikselle
     * @return feeling
     */
    public float getFeeling() {
        return feeling;
    }

    /**
     * Setteri fiilikselle
     * @param feeling
     */
    public void setFeeling(float feeling) {
        this.feeling = feeling;
    }

    /**
     * Getteri päivälle
     * @return date
     */
    public long getDate() {
        return date;
    }

    /**
     * Setteri päivälle
     * @param date
     */
    public void setDate(long date) {
        this.date = date;
    }
}


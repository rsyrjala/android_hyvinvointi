package com.example.hyvinvointi;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entity, unitietue tietokannassa
 * Tietueet tallennetaan "sleep_entries"-tauluun
 */
@Entity(tableName = "sleep_entries")
public class SleepEntry {
    /**
     * Unimerkinnän yksilöllinen id
     */
    @PrimaryKey(autoGenerate = true)
    private long id;

    /**
     * Unimerkinnän päivänmäärä
     */
    private long date;

    /**
     * Unen kesto tunteina
     */
    private float sleepDuration;

    /**
     * Käyttäjän arvio unen laadusta asteikolla 1-5
     */
    private float sleepQuality;  // asteikolla 1–5

    /**
     * getteri ID:lle
     * @return tietueen ID
     */
    public long getId() { return id; }

    /**
     * Setteri ID:lle
     * @param id tietueen id
     */
    public void setId(long id) { this.id = id; }

    /**
     * getteri päivänmäärälle
     * @return tietueen päivänmäärä
     */
    public long getDate() { return date; }

    /**
     * Setteri päivänmäärälle
     * @param date tietueen päivänmäärä
     */
    public void setDate(long date) { this.date = date; }

    /**
     * getteri unen kestolle
     * @return unen kesto desimaalilukuna
     */
    public float getSleepDuration() { return sleepDuration; }

    /**
     * Setteri unen kestolle
     * @param sleepDuration unen kesto desimaalilukuna
     */
    public void setSleepDuration(float sleepDuration) { this.sleepDuration = sleepDuration; }

    /**
     * Getteri unen laadulle
     * @return unen laatu desimaalilukuna
     */
    public float getSleepQuality() { return sleepQuality; }

    /**
     * Setteri unen laadulle
     * @param sleepQuality unen laatu desimaalilukuna
     */
    public void setSleepQuality(float sleepQuality) { this.sleepQuality = sleepQuality; }
}


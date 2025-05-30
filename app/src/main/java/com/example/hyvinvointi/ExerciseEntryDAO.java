package com.example.hyvinvointi;



import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

/**
 * DAO-rajapinta liikuntamerkintöjen käsittelyyn tietokannassa.
 * Määrittelee SQL kyselyt ja tietokantaoperaatiot
 */
@Dao
public interface ExerciseEntryDAO {

    /**
     * Lisää uuden liikuntasuorituksen tietokantaan
     * @param entry Lisättävä liikuntamerkintä
     */
    @Insert
    void insert(ExerciseEntry entry);

    /**
     * Poistaa tietokantamerkinnän (EI käytössä)
     * @param entry Poistettava merkintä
     */
    @Delete
    void delete(ExerciseEntry entry);

    /**
     * Hakee kaikki merkinnät aikajärjestyksessä
     * @return Palauttaa LiveData-listan kaikista merkinnöistä
     */
    @Query("SELECT * FROM exercise_entries ORDER BY date ASC")
    LiveData<List<ExerciseEntry>> getAllEntries();

    /**
     * Hakee kaikki merkinnät tietyn aikavälin sisältä (tässä ohjelmassa viikon sisältä)
     * @param start Alkuajankohta
     * @param end Loppuajankohta
     * @return LiveData-lista markinnöistä aikavälillä
     */
    @Query("SELECT * FROM exercise_entries WHERE date BETWEEN :start AND :end ORDER BY date ASC")
    LiveData<List<ExerciseEntry>> getEntriesBetween(long start, long end);


}

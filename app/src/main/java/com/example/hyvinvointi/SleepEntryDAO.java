package com.example.hyvinvointi;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

/**
 * DAO-rajapinta unimerkintöjen käsittelyyn tietokannassa
 */
@Dao
public interface SleepEntryDAO {
    /**
     * Lisää uuden unimerkinnän tietokantaan
     * @param entry lisättävä unimerkintä
     */
    @Insert
    void insert(SleepEntry entry);

    /**
     * Hakee unimerkinnät määritetyltä aikaväliltä
     * @param start aikavälin alku
     * @param end aikavälin loppu
     * @return LiveData-lista aikavälin unitietueista
     */
    @Query("SELECT * FROM sleep_entries WHERE date BETWEEN :start AND :end")
    LiveData<List<SleepEntry>> getEntriesBetween(long start, long end);
}


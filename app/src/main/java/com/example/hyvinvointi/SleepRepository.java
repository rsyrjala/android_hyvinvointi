package com.example.hyvinvointi;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

/**
 * Repository-luokka, joka huolehtii unimerkintöjen tietokantaoperaatioista
 */
public class SleepRepository {
    private SleepEntryDAO dao;

    /**
     * Luo uuden SleepRepository-olion
     * @param application sovelluksen konteksti
     */
    public SleepRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        dao = db.sleepEntryDao();
    }

    /**
     * Hakee unimerkinnät valitulta aikaväliltä
     * @param start aikavälin alku
     * @param end aikavälin loppu
     * @return LiveData-lista unimerkinnöistä haetulta aikaväliltä
     */
    public LiveData<List<SleepEntry>> getEntriesBetween(long start, long end) {
        return dao.getEntriesBetween(start, end);
    }
}


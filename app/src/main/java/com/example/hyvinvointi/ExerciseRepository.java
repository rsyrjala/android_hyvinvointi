package com.example.hyvinvointi;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

/**
 * Toimii välittäjänä tietokannan ja ViewModelin välillä.
 * Tarjoaa metodit tietueiden hakemiseen
 */
public class ExerciseRepository {
    private final ExerciseEntryDAO exerciseDao;
    private final LiveData<List<ExerciseEntry>> allEntries;

    /**
     * Rakentaja
     *
     * @param application Sovelluksen Application-olio. Käytetään tietokannan instanssin hakemiseen
     */
    public ExerciseRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        exerciseDao = db.exerciseDao();
        allEntries = exerciseDao.getAllEntries();
    }

    /**
     * Palautta LiveData-olio. joka sisältää kaikki liikuntatiedot. Päivittyy automaattisesti
     * kun tietokanta muuttuu.
     * @return LiveData-lista kaikista harjoitusolioista
     */
    public LiveData<List<ExerciseEntry>> getAllEntries() {
        return allEntries;
    }

    /**
     * Lisää uuden liikuntatietueen tietokantaan. Tapahtuu erillisessä säikeessä
     * @param entry lisättävä liikuntatietue
     */
    public void insert(ExerciseEntry entry) {
        AppDatabase.databaseWriteExecutor.execute(() -> exerciseDao.insert(entry));
    }

    /**
     * Poistaa annetun liikuntatietueen (EI käytössä)
     * @param entry poistettava tietue
     */
    public void delete(ExerciseEntry entry) {
        AppDatabase.databaseWriteExecutor.execute(() -> exerciseDao.delete(entry));
    }

    /**
     * Hakee liikuntatietueet anetulta aikaväliltä.
     * Palauttaa LiveData-listan tietueista
     * @param start aikavälin alku
     * @param end aikavälin loppu
     * @return LiveData-lista tietueista
     */
    public LiveData<List<ExerciseEntry>> getExercisesBetween(long start, long end) {
        return exerciseDao.getEntriesBetween(start, end);
    }

}

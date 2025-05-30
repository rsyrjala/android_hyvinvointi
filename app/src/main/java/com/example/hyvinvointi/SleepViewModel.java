package com.example.hyvinvointi;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

/**
 * ViewHolder-luokka toimii käyttöliittymän ja SleepRepositoryn välissä
 */
public class SleepViewModel extends AndroidViewModel {
    private SleepRepository repository;

    /**
     * Konstruktori, jossa repository alustetaan
     * @param application sovelluksen konteksti
     */
    public SleepViewModel(@NonNull Application application) {
        super(application);
        repository = new SleepRepository(application);
    }

    /**
     * Hakee unimerkinnät valitulta aikaväliltä
     * @param start aikävalin alku
     * @param end aikavälin loppu
     * @return LiveData-lista aikaväliltä
     */
    public LiveData<List<SleepEntry>> getEntriesBetween(long start, long end) {
        return repository.getEntriesBetween(start, end);
    }
}


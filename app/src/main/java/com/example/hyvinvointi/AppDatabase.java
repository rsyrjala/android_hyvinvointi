package com.example.hyvinvointi;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Room-tietokanta.
 */
@Database(entities = {ExerciseEntry.class, SleepEntry.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    /**
     * Palauttaa harjoitusmerkintöjen DAO-rajapinnan
     * @return ExerciseEntryDAO
     */
    public abstract  ExerciseEntryDAO exerciseDao();

    /**
     * Palauttaa unimerkintöjen DAO-rajapinnan
     * @return SleepEntryDAO
     */
    public abstract SleepEntryDAO sleepEntryDao();

    private static final int NUMBER_OF_THREADS = 4;

    /**
     * Säikeitä tietokantaoperaatioiden suorittamiseen
     */
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    /**
     * Palauttaa singleton-instanssin Room-tietokannasta.
     * Alustetaan vain kerran
     *
     * @param context Sovelluksen konteksti
     * @return AppDatabase-instanssi
     */
    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "hyvinvointi_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}


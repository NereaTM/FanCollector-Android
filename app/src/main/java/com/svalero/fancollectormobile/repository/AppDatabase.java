package com.svalero.fancollectormobile.repository;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(
        entities = {ColeccionFavoritaEntity.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ColeccionFavoritaDao coleccionFavoritaDao();
}

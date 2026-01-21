package com.svalero.fancollectormobile.repository;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ColeccionFavoritaDao {

    @Query("SELECT * FROM colecciones_favoritas ORDER BY fechaGuardado DESC")
    List<ColeccionFavoritaEntity> findAll();

    @Query("SELECT * FROM colecciones_favoritas WHERE coleccionId = :coleccionId LIMIT 1")
    ColeccionFavoritaEntity findByColeccionId(long coleccionId);

    @Insert
    long insert(ColeccionFavoritaEntity coleccion);

    @Update
    int update(ColeccionFavoritaEntity coleccion);

    @Delete
    int delete(ColeccionFavoritaEntity coleccion);

    @Query("DELETE FROM colecciones_favoritas WHERE coleccionId = :coleccionId")
    int deleteByColeccionId(long coleccionId);
}

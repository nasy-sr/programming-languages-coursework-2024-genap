package com.example.mapsapi_2354;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LocationDao {
    @Insert
    void insert(LocationEntity location);

    @Query("SELECT * FROM LocationEntity")

    List<LocationEntity> getAllLocations();
}




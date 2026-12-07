//dao data access object; ii zice agendei ce sa faca
package com.example.seminar10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PozaDao {

    //adauga un preparat nou in agenda
    @Insert
    void insert(Poza poza);

    //afis toate obj
    @Query("SELECT * FROM preparate")
    List<Poza> getAll();

    //ii dau un crit
    @Query("SELECT * FROM preparate WHERE descriere LIKE :criteriu LIMIT 1")
    Poza getByDescriere(String criteriu);

    @Update
    void update(Poza poza);
    @Delete
    void delete(Poza poza);

    @Query("DELETE FROM preparate WHERE descriere = :nume")
    void deleteByDescriere(String nume);
}
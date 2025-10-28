package com.example.controlefinanceiro;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;
@Dao
public interface GastoDAO {
    //CRUD
    @Insert
    void insertGasto(Gasto gssto);
    @Query("SELECT * FROM gastos")
    List<Gasto> buscarTodosGastos();
    @Delete
    void excluirGasto(Gasto gasto);
    @Query("SELECT * FROM gastos ORDER BY id DESC Limit 1")
    Gasto buscarUltimoGasto();
}

package com.example.controlefinanceiro;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(entities = Gasto.class, version = 1)
public  abstract class BancoDados extends RoomDatabase {
    public abstract  GastoDAO gastoDAO();
}

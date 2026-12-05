package com.mgonzalz.basicapp.db;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SqliteManager extends SQLiteOpenHelper {
    //Clase abstracta que declara métodos abstractos, hay que darle a Import Methods para cargarlos sobre la línea de arriba.
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crea la base de datos, definir tablas de la BBDD y la relación entre las diferentes tablas, se ejecuta una vez durante el ciclo de vida, al arrancar al prierma vez lo ejecuta.
        // Va a crear la BBDD.


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Cuando cambiamso de versión de BBDD, modificar la base de datos sin borrar los datos.
        // Actualizar la BBDD cuando la versión es menor. Se comprueba la versión actual con las que necesitan actualización.
        // oldVersion la que se tiene en local, y new con la que trabaja la app
        /* if (oldVersion < 2) {
            // Actualizaciones de forma incremental. Aquí se pone como se actualiza
        }
        if (oldVersion < 3) {

        }/*
        // Si hubiera v4 ahora añadir otro if, para que sea INCREMENTAL.
        // En develop se suele hacer de la siguiente manera:
         */
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_TAREAS);
        onCreate(db); // Recrear BBDD con una única tabla. Habitual en desarrollo. Primero se borra y luego se crea.
    }
}

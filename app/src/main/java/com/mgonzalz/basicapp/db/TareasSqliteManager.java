package com.mgonzalz.basicapp.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.mgonzalz.basicapp.model.Tarea;

import java.util.ArrayList;
import java.util.List;

public class TareasSqliteManager extends SQLiteOpenHelper {

    private static TareasSqliteManager bdManager; // Singleton para acceder a la BBDD desde cualquier parte de la app.
    private static final String DB_NAME = "tareas.db";
    private static final int DB_VERSION = 1;
    private static final String TABLA_TAREAS = "tareas";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITULO = "titulo";
    private static final String COLUMN_DESCRIPCION = "descripcion";

    private interface SQLQueries {
        String CREATE_TABLE_TAREAS = "CREATE TABLE " + TABLA_TAREAS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITULO + " TEXT NOT NULL, " +
                COLUMN_DESCRIPCION + " TEXT)";
        String SELECT_TAREAS = "SELECT * FROM " + TABLA_TAREAS;

    } // Así ya no hace falta lo anterior

    /*
    public static TareasSqliteManager getBdManager(Context context) {
        if (bdManager == null) {
            bdManager = new TareasSqliteManager(context);
        }
        return bdManager;
    } // La primera vez que un objeto lo carga y en las siguientes lo reutiliza.
    */

    // Declarar el constructor con la superclase
    private TareasSqliteManager(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    } // Le damos los datos a la superclase para que pueda crear la BBDD. pRIMERO mira si existe, sino hace onCreate, en caso de que existe hace onUpgrade y compara con la versión que pasamos
    // en caso de que no haya que hacer ninguna de esas, no hace nada más.


    //Clase abstracta que declara métodos abstractos, hay que darle a Import Methods para cargarlos sobre la línea de arriba.
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crea la base de datos, definir tablas de la BBDD y la relación entre las diferentes tablas, se ejecuta una vez durante el ciclo de vida, al arrancar al prierma vez lo ejecuta.
        // Va a crear la BBDD.
        db.execSQL(SQLQueries.CREATE_TABLE_TAREAS);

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

    public void addTarea(Tarea tarea) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues(); // crea un objeto que funciona como un contenedor de pares clave-valro. clave Clave: nombre de la columna de la base de datos; Valor: información que queremos guardar en esa columna.
        values.put(COLUMN_TITULO, tarea.getTitulo());
        values.put(COLUMN_DESCRIPCION, tarea.getDescripcion());
        long id = db.insert(TABLA_TAREAS, null, values);
        tarea.setId((int) id);
        db.close();
    }

    // recuperar todas las tareas
    public List<Tarea> getAllTareas(){
        List<Tarea> tareasList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(SQLQueries.SELECT_TAREAS, null);
        if (cursor.moveToFirst()) {
            do {
                Tarea tarea = new Tarea(cursor.getLong(0), cursor.getString(1), cursor.getString(2));
                tareasList.add(tarea);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return tareasList;
    }

    public Tarea getTarea(long id) {
        Tarea returnTarea = null;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLA_TAREAS, new String[]{COLUMN_ID, COLUMN_TITULO, COLUMN_DESCRIPCION}, COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);
        if (cursor.moveToFirst()){
            returnTarea = new Tarea(cursor.getLong(0), cursor.getString(1), cursor.getString(2));
        }
        cursor.close();
        return returnTarea;
    }

    public int updateTarea(Tarea tarea) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, tarea.getTitulo());
        values.put(COLUMN_DESCRIPCION, tarea.getDescripcion());
        return db.update(TABLA_TAREAS, values, COLUMN_ID + "=?", new String[]{String.valueOf(tarea.getId())});
    }

    /*public void deleteTarea(Tarea tarea) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_TAREAS, COLUMN_ID + "=?", new String[]{String.valueOf(tarea.getId())});
        db.close();
    // PARA PASAR LA TAREA, ABAJO SE VE SI SE HACE CON IDENTIFICADOR, OTRA OPCIÓN:
    }*/

    public void deleteTarea(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_TAREAS, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
}
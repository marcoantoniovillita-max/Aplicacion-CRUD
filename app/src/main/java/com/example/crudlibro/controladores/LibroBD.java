package com.example.crudlibro.controladores;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import com.example.crudlibro.modelos.Libro;
import java.util.ArrayList;

public class LibroBD extends SQLiteOpenHelper implements ILibroBD {

    private static final String NOMBRE_TABLA = "libros";

    public LibroBD(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + NOMBRE_TABLA + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titulo TEXT, subtitulo TEXT, autor TEXT, isbn TEXT, " +
                "anio INTEGER, precio REAL)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + NOMBRE_TABLA);
        onCreate(db);
    }

    @Override
    public void agregar(Libro libro) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("titulo", libro.getTitulo());
        valores.put("subtitulo", libro.getSubtitulo());
        valores.put("autor", libro.getAutor());
        valores.put("isbn", libro.getIsbn());
        valores.put("anio", libro.getAnioPublicacion());
        valores.put("precio", libro.getPrecio());
        db.insert(NOMBRE_TABLA, null, valores);
        db.close();
    }

    @Override
    public void actualizar(int id, Libro libro) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("titulo", libro.getTitulo());
        valores.put("subtitulo", libro.getSubtitulo());
        valores.put("autor", libro.getAutor());
        valores.put("isbn", libro.getIsbn());
        valores.put("anio", libro.getAnioPublicacion());
        valores.put("precio", libro.getPrecio());
        db.update(NOMBRE_TABLA, valores, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    @Override
    public void borrar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(NOMBRE_TABLA, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    @Override
    public ArrayList<Libro> listarTodos() {
        ArrayList<Libro> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + NOMBRE_TABLA, null);

        if (cursor.moveToFirst()) {
            do {
                Libro libro = new Libro();
                libro.setId(cursor.getInt(0));
                libro.setTitulo(cursor.getString(1));
                libro.setSubtitulo(cursor.getString(2));
                libro.setAutor(cursor.getString(3));
                libro.setIsbn(cursor.getString(4));
                libro.setAnioPublicacion(cursor.getInt(5));
                libro.setPrecio(cursor.getDouble(6));
                lista.add(libro);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
}
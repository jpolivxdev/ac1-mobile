package com.example.ac1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;


public class DBHelper extends SQLiteOpenHelper {


    public DBHelper(Context context) {
        super(context, "banco.db", null, 1);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tarefas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT," +
                "disciplina TEXT," +
                "data TEXT," +
                "prioridade TEXT," +
                "descricao TEXT," +
                "concluida INTEGER)");
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS tarefas");
        onCreate(db);
    }


    public void inserir(Tarefa t) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("titulo", t.titulo);
        cv.put("disciplina", t.disciplina);
        cv.put("data", t.data);
        cv.put("prioridade", t.prioridade);
        cv.put("descricao", t.descricao);
        cv.put("concluida", t.concluida ? 1 : 0);

        db.insert("tarefas", null, cv);
    }


    public ArrayList<Tarefa> listar() {
        ArrayList<Tarefa> lista = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM tarefas", null);

        while (c.moveToNext()) {
            Tarefa t = new Tarefa();

            t.id = c.getInt(0);
            t.titulo = c.getString(1);
            t.disciplina = c.getString(2);
            t.data = c.getString(3);
            t.prioridade = c.getString(4);
            t.descricao = c.getString(5);
            t.concluida = c.getInt(6) == 1;

            lista.add(t);
        }

        return lista;
    }


    public void excluir(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("tarefas", "id=?", new String[]{String.valueOf(id)});
    }

    
    public void atualizar(Tarefa t) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("titulo", t.titulo);
        cv.put("disciplina", t.disciplina);
        cv.put("data", t.data);
        cv.put("prioridade", t.prioridade);
        cv.put("descricao", t.descricao);
        cv.put("concluida", t.concluida ? 1 : 0);

        db.update("tarefas", cv, "id=?", new String[]{String.valueOf(t.id)});
    }
}

package com.example.electricitybillapp;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context c) {
        super(c, "ElectricDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE bill(id INTEGER PRIMARY KEY AUTOINCREMENT, month TEXT, unit INT, total REAL, rebate INT, final REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void insert(String m, int u, double t, int r, double f){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("month", m);
        cv.put("unit", u);
        cv.put("total", t);
        cv.put("rebate", r);
        cv.put("final", f);
        db.insert("bill", null, cv);
    }

    public Cursor getAll(){
        return getReadableDatabase().rawQuery("SELECT * FROM bill", null);
    }

    // ✅ VERY IMPORTANT (get record by ID)
    public Cursor getById(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM bill WHERE id=?",
                new String[]{String.valueOf(id)});
    }

    public void deleteData(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("bill", "id=?", new String[]{String.valueOf(id)});
    }

    public void updateData(int id, String m, int u, double t, int r, double f){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("month", m);
        cv.put("unit", u);
        cv.put("total", t);
        cv.put("rebate", r);
        cv.put("final", f);

        db.update("bill", cv, "id=?", new String[]{String.valueOf(id)});
    }
}

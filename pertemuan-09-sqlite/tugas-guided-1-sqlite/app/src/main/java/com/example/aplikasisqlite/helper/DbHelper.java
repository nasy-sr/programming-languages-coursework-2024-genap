package com.example.aplikasisqlite.helper;

import android.content.Context;
import android.database.sqlite.*;
import android.database.Cursor;
import android.content.ContentValues;

import com.example.aplikasisqlite.model.Data;
import java.util.*;

public class DbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "db_contact";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "contact";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, alamat TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void insert(String nama, String alamat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nama", nama);
        values.put("alamat", alamat);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public List<Data> getAllData() {
        List<Data> dataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                Data data = new Data();
                data.setId(cursor.getString(0));
                data.setNama(cursor.getString(1));
                data.setAlamat(cursor.getString(2));
                dataList.add(data);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return dataList;
    }

    public void update(String id, String nama, String alamat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nama", nama);
        values.put("alamat", alamat);
        db.update(TABLE_NAME, values, "id=?", new String[]{id});
        db.close();
    }

    public void delete(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{id});
        db.close();
    }
}

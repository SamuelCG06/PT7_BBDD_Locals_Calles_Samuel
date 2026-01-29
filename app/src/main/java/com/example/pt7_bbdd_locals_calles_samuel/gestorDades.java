package com.example.pt7_bbdd_locals_calles_samuel;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class gestorDades extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "parking_db";
    private static final String TABLE_VEHICLES = "vehicles";

    private static final String KEY_ID = "id";
    private static final String KEY_NOM = "nom";
    private static final String KEY_COGNOMS = "cognoms";
    private static final String KEY_TELEFON = "telefon";
    private static final String KEY_MARCA = "marca";
    private static final String KEY_MODEL = "model";
    private static final String KEY_MATRICULA = "matricula";

    public gestorDades(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_VEHICLES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_NOM + " TEXT, "
                + KEY_COGNOMS + " TEXT, "
                + KEY_TELEFON + " TEXT, "
                + KEY_MARCA + " TEXT, "
                + KEY_MODEL + " TEXT, "
                + KEY_MATRICULA + " TEXT UNIQUE" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VEHICLES);
        onCreate(db);
    }

    public boolean checkMatriculaExists(String matricula) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_VEHICLES, new String[]{KEY_ID},
                KEY_MATRICULA + "=?",
                new String[]{matricula}, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    public Vehicle getOwnerByMatricula(String matricula) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_VEHICLES, null,
                KEY_MATRICULA + "=?",
                new String[]{matricula}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Vehicle v = new Vehicle();
            v.setNom(cursor.getString(1));
            v.setCognoms(cursor.getString(2));
            v.setTelefon(cursor.getString(3));
            cursor.close();
            return v;
        }
        return null;
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (checkMatriculaExists(vehicle.getMatricula())) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, vehicle.getNom());
        values.put(KEY_COGNOMS, vehicle.getCognoms());
        values.put(KEY_TELEFON, vehicle.getTelefon());
        values.put(KEY_MARCA, vehicle.getMarca());
        values.put(KEY_MODEL, vehicle.getModel());
        values.put(KEY_MATRICULA, vehicle.getMatricula());

        db.insert(TABLE_VEHICLES, null, values);
        db.close();
        return true;
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_VEHICLES;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Vehicle v = new Vehicle();
                v.setId(Integer.parseInt(cursor.getString(0)));
                v.setNom(cursor.getString(1));
                v.setCognoms(cursor.getString(2));
                v.setTelefon(cursor.getString(3));
                v.setMarca(cursor.getString(4));
                v.setModel(cursor.getString(5));
                v.setMatricula(cursor.getString(6));
                list.add(v);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void deleteVehicle(Vehicle v) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_VEHICLES, KEY_ID + " = ?", new String[]{String.valueOf(v.getId())});
        db.close();
    }
}

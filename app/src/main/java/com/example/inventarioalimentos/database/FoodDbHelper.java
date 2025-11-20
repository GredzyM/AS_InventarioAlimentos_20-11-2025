package com.example.inventarioalimentos.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class FoodDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "food_inventory.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_FOOD = "foods";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_QUANTITY = "quantity";
    public static final String COLUMN_EXPIRATION = "expiration";
    public static final String COLUMN_CATEGORY = "category";

    private static final String SQL_CREATE_TABLE = "CREATE TABLE " + TABLE_FOOD + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NAME + " TEXT NOT NULL, " +
            COLUMN_QUANTITY + " INTEGER NOT NULL, " +
            COLUMN_EXPIRATION + " TEXT NOT NULL, " +
            COLUMN_CATEGORY + " TEXT" +
            ");";

    public FoodDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOOD);
        onCreate(db);
    }

    public long insertFood(FoodItem item) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_QUANTITY, item.getQuantity());
        values.put(COLUMN_EXPIRATION, item.getExpirationDate());
        values.put(COLUMN_CATEGORY, item.getCategory());
        return db.insert(TABLE_FOOD, null, values);
    }

    public List<FoodItem> getAllFoods() {
        List<FoodItem> items = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_FOOD, null, null, null, null, null, COLUMN_EXPIRATION + " ASC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY));
                String expiration = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EXPIRATION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                items.add(new FoodItem(id, name, quantity, expiration, category));
            }
            cursor.close();
        }
        return items;
    }

    public int updateFood(FoodItem item) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_QUANTITY, item.getQuantity());
        values.put(COLUMN_EXPIRATION, item.getExpirationDate());
        values.put(COLUMN_CATEGORY, item.getCategory());
        return db.update(TABLE_FOOD, values, COLUMN_ID + "=?", new String[]{String.valueOf(item.getId())});
    }

    public int deleteFood(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_FOOD, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }
}

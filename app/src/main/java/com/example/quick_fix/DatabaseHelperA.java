package com.example.quick_fix;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.annotation.Nullable;

import java.io.ByteArrayOutputStream;

public class DatabaseHelperA extends SQLiteOpenHelper {

    public static final String databaseName = "ReportsDM.db";
    public static final String TABLE_NAME = "reports";

    public DatabaseHelperA(@Nullable Context context) {
        super(context, "ReportsDM.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDatabaseA) {
        MyDatabaseA.execSQL("CREATE TABLE reports(job_id INTEGER PRIMARY KEY AUTOINCREMENT, account TEXT, type TEXT, state TEXT, description TEXT, employee TEXT, lat TEXT, lng TEXT, imageBytes BLOB)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDatabaseA, int i, int i1) {
        MyDatabaseA.execSQL("DROP TABLE IF EXISTS reports");
        onCreate(MyDatabaseA);
    }

    public Boolean insertDta(String account, String type, String state, String description, String employee, String lat, String lng, byte[] imageBytes) {
        SQLiteDatabase MyDatabaseA = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("account", account);
        contentValues.put("type", type);
        contentValues.put("state", state);
        contentValues.put("description", description);
        contentValues.put("employee", employee);
        contentValues.put("lat", lat);
        contentValues.put("lng", lng);
        contentValues.put("imageBytes", imageBytes);
        long result = MyDatabaseA.insert("reports", null, contentValues);
        return result != -1;
    }

    public Cursor Showdata() {
        SQLiteDatabase Signup1 = this.getWritableDatabase();
        return Signup1.rawQuery("SELECT * FROM reports", null);
    }

    public boolean updateLatLng(int job_id, String lat, String lng) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("lat", lat);
        values.put("lng", lng);
        int result = db.update(TABLE_NAME, values, "job_id = ?", new String[]{String.valueOf(job_id)});
        return result > 0;
    }

    // ✅ NEW: Update profile image
    public boolean updateProfileImage(int account, byte[] imageBytes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("imageBytes", imageBytes);
        int rowsAffected = db.update(TABLE_NAME, values, "account = ?", new String[]{String.valueOf(account)});
        return rowsAffected > 0;
    }

    // ✅ OPTIONAL: Retrieve image by job ID
    public byte[] getImageByJobId(String jobId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT imageBytes FROM reports WHERE job_id = ?", new String[]{jobId});

        if (cursor.moveToFirst()) {
            byte[] imageBytes = cursor.getBlob(0);
            cursor.close();
            return imageBytes;
        }
        cursor.close();
        return null;
    }

    public boolean updateState(int job_id, String state) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("state", state);
        int result = db.update(TABLE_NAME, values, "job_id = ?", new String[]{String.valueOf(job_id)});
        return result > 0;
    }

    public Boolean checkEmail(String account) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM reports WHERE account = ?", new String[]{account});
        return cursor.getCount() > 0;
    }

    public Boolean checkEmailPassword(String account, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM reports WHERE account = ? AND password = ?", new String[]{account, description});
        return cursor.getCount() > 0;
    }

    public String checkId(String account) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT job_id FROM reports WHERE account = ?", new String[]{account});
        if (cursor.moveToFirst()) {
            String job_id = cursor.getString(0);
            cursor.close();
            return job_id;
        } else {
            cursor.close();
            return "Invalid account";
        }
    }

    public String checkjob(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT account FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String account = cursor.getString(0);
            cursor.close();
            return account;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checktype(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT type FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String type = cursor.getString(0);
            cursor.close();
            return type;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checkdes(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT description FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String description = cursor.getString(0);
            cursor.close();
            return description;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checkState(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT state FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String state = cursor.getString(0);
            cursor.close();
            return state;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checkemp(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT employee FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String employee = cursor.getString(0);
            cursor.close();
            return employee;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checkLat(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT lat FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String lat = cursor.getString(0);
            cursor.close();
            return lat;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }

    public String checkLng(String job_id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT lng FROM reports WHERE job_id = ?", new String[]{job_id});
        if (cursor.moveToFirst()) {
            String lng = cursor.getString(0);
            cursor.close();
            return lng;
        } else {
            cursor.close();
            return "Invalid ID";
        }
    }



    public String checkname(String account) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name FROM reports WHERE account = ?", new String[]{account});
        if (cursor.moveToFirst()) {
            String name = cursor.getString(0);
            cursor.close();
            return name.equals("") ? "User" : name;
        } else {
            cursor.close();
            return "User";
        }
    }
}

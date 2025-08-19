package com.example.quick_fix;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public  static final String databaseName ="SignupEmp.db";
    public static final String TABLE_NAME = "allusers";

    public DatabaseHelper(@Nullable Context context) {
        super(context, "SignupEmp.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDatabase) {
        MyDatabase.execSQL("create Table allusers(email TEXT primary key,name TEXT , password TEXT ,job TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDatabase, int i, int i1) {

        MyDatabase.execSQL("drop Table if exists allusers");

    }
    public Boolean insertDta (String email,String name ,String password ,String job){
        SQLiteDatabase MyDatabase =this.getWritableDatabase();
        ContentValues contentValues =new ContentValues();
        contentValues.put("email",email);
        contentValues.put("name",name);
        contentValues.put("password",password);
        contentValues.put("job",job);
        long result = MyDatabase.insert("allusers",null,contentValues);

        if (result==-1){
            return false;
        }
        else
            return true;


    }

    public Cursor Showdata(){
        SQLiteDatabase Signup1 = this.getWritableDatabase();
        Cursor cursor =Signup1.rawQuery("select * from alluser ",null);
        return cursor;
    }

    public Boolean checkEmail (String email){
        SQLiteDatabase MyDatabase =this.getWritableDatabase();
        Cursor cursor =MyDatabase.rawQuery("select * from allusers where email = ?",new String[]{email});


        if (cursor.getCount()>0){
            return  true;
        }
        else
            return false;

        }
    public Boolean checkEmailPassword(String email,String password) {

        SQLiteDatabase MyDatabase =this.getWritableDatabase();
        Cursor cursor =MyDatabase.rawQuery("select * from allusers where email = ? and password =?",new String[]{email , password});



        if (cursor.getCount()>0){
            return  true;
        }
        else
            return false;

    }

    public String checkjob(String email) {
        SQLiteDatabase MyDatabase = this.getReadableDatabase();
        Cursor cursor = MyDatabase.rawQuery("SELECT job FROM allusers WHERE email = ?", new String[]{email});

        if (cursor.moveToFirst()) {
            String job = cursor.getString(0);
            cursor.close();


            if(job.equals("Consumer Coordinator")){
                return "cc";
                }
            else if (job.equals("Electrical Superintendent")) {
                return "es";

            } else if (job.equals("Technician")) {
                return "tc";

            } else
                return "User";


        } else {
            cursor.close();
            return "User";
        }
    }


    public String checkname(String email) {
        SQLiteDatabase MyDatabase = this.getReadableDatabase();
        Cursor cursor = MyDatabase.rawQuery("SELECT name FROM allusers WHERE email = ?", new String[]{email});

        if (cursor.moveToFirst()) {// Get the job column value
            String name =cursor.getString(0);

            cursor.close();


            if(name.equals("")){
                return name;
            }
           else
                return name;


        } else {
            cursor.close();
            return "User";
        }
    }




}

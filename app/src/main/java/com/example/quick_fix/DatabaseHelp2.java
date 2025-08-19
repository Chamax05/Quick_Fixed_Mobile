package com.example.quick_fix;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelp2 extends SQLiteOpenHelper {

    public static final String DATABASE_NAME ="QFData.db";
    public static final String TABLE_NAME ="Report_Table";

    public static final String COL_1 ="ID";
    public static final String COL_2 ="ACCOUNT_NO";

    public static final String COL_3 ="DEFECTIVE_TYPE";

    public static final String COL_4 ="DESCRIPTION";
    public static final String COL_5 ="EMPLOYEE";
    public static final String COL_6 ="LATITUDE";
    public static final String COL_7 ="LONGITUDE";


    public DatabaseHelp2(Context context) {
        super(context, DATABASE_NAME, null, 1);
       // SQLiteDatabase db = this.getReadableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("create table "+ TABLE_NAME + "(ACCOUNT_NO TEXT PRIMARY KEY  , DEFECTIVE_TYPE TEXT ,DESCRIPTION TEXT,EMPLOYEE TEXT,LATITUDE TEXT,LONGITUDE TEXT)");


    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS" + TABLE_NAME);
        onCreate(sqLiteDatabase);




    }

    public boolean insertData(String name ,String course ,String marks,String employee,String latitude,String longitude ){
        SQLiteDatabase db = this.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2,name);
        contentValues.put(COL_3,course);
        contentValues.put(COL_4,marks);
        contentValues.put(COL_5,employee);
        contentValues.put(COL_6,latitude);
        contentValues.put(COL_7,longitude);

        long results = db.insert(TABLE_NAME,null,contentValues);

        if (results==-1)
            return  false;
        else
            return  true;

    }
}

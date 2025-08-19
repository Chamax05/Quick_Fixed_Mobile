package com.example.quick_fix;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class user_table extends AppCompatActivity {
    TableLayout tableLayout;
    DatabaseHelper dbHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_table);

        tableLayout = findViewById(R.id.tableLayout);
        dbHelper = new DatabaseHelper(this);

        showTableData();
    }

    private void showTableData() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT email,name, job  FROM " + DatabaseHelper.TABLE_NAME, null);

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
            return;
        }

        // === Add Header Row ===
        String[] headers = {"EPF", "Name", "Designation"};
        TableRow headerRow = new TableRow(this);

        for (String title : headers) {
            TextView tv = new TextView(this);
            tv.setText(title);
            tv.setPadding(10, 10, 8, 10);
            tv.setTextSize(12);
            tv.setTypeface(null, android.graphics.Typeface.BOLD); // Make text bold
            headerRow.addView(tv);
        }

        tableLayout.addView(headerRow); // Add header row to table layout

        // === Loop through cursor and add data rows ===
        while (cursor.moveToNext()) {
            TableRow row = new TableRow(this);

            for (int i = 0; i < 3; i++) {
                TextView tv = new TextView(this);
                tv.setText(cursor.getString(i));
                tv.setPadding(10, 10, 8, 10);
                tv.setTextSize(12);
                row.addView(tv);
            }

            tableLayout.addView(row);
        }

        cursor.close();
    }

}
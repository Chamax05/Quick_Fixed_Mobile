package com.example.quick_fix;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TechnicianDB extends AppCompatActivity {
    TextView roleTextView ,nameUser;
    Button gotoprofilrT ,navigateReport ,viewtable,updateImage,users;;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_technician_db);



        gotoprofilrT=findViewById(R.id.goToProfileT);
        viewtable=findViewById(R.id.viewTable);
        updateImage=findViewById(R.id.updateSI);
        users=findViewById(R.id.viewUsers);


        // Receive intent and data
        Intent intentname = getIntent();
        String receivedRole = intentname.getStringExtra("email");

        String allName =intentname.getStringExtra("name");




        gotoprofilrT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(TechnicianDB.this, ProfileActivity.class);
                intentname.putExtra("email", receivedRole);
                intentname.putExtra("name", allName);
                intentname.putExtra("role", "Technician");
                startActivity(intentname);
            }
        });



        users.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(TechnicianDB.this, user_table.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);
            }
        });


        viewtable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(TechnicianDB.this, Report_table.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);
            }
        });

        updateImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(TechnicianDB.this,ViewR.class);


                startActivity(intentepf);
            }
        });








    }
}
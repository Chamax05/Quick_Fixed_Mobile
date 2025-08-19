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

public class ElectricalSuperintentDB extends AppCompatActivity {
    TextView roleTextView ,nameUser;
    Button navigation1,viewtable ,gotoprofile,updateS,updateImage,users;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_electrical_superintent_db);


        navigation1 =findViewById(R.id.navigation1);
        updateS =findViewById(R.id.updateS);
        viewtable=findViewById(R.id.viewTable);
        updateImage=findViewById(R.id.updateSI);
        users=findViewById(R.id.viewUsers);

        gotoprofile=findViewById(R.id.goToProfileS);

        // Receive intent and data
        Intent intentname = getIntent();
        String receivedRole = intentname.getStringExtra("email");
        String allName =intentname.getStringExtra("name");

       gotoprofile.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent intentname = new Intent(ElectricalSuperintentDB.this, ProfileActivity.class);
               intentname.putExtra("email", receivedRole);
               intentname.putExtra("name", allName);
               intentname.putExtra("role", "Electrical Superintendent");
               startActivity(intentname);

           }
       });


        navigation1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(ElectricalSuperintentDB.this, AddR.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);

            }
        });



        viewtable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(ElectricalSuperintentDB.this, Report_table.class);
                intentepf.putExtra("email", receivedRole);

                startActivity(intentepf);
            }
        });

        users.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(ElectricalSuperintentDB.this, user_table.class);
                intentepf.putExtra("email", receivedRole);

                startActivity(intentepf);
            }
        });

        updateS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(ElectricalSuperintentDB.this, State.class);
                intentepf.putExtra("email", receivedRole);

                startActivity(intentepf);
            }
        });

        updateImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(ElectricalSuperintentDB.this,ViewR.class);


                startActivity(intentepf);
            }
        });










    }



}

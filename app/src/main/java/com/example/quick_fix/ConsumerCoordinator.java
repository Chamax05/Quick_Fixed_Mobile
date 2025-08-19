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

public class ConsumerCoordinator extends AppCompatActivity {

    TextView roleTextView ,nameUser;

    Button addReport,GoToProfile,updateS,viewtable,updateImage,users;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_consumer_coordinator);




        addReport=findViewById(R.id.addreportC);
        GoToProfile=findViewById(R.id.goToProfileC);
        viewtable=findViewById(R.id.viewTable);
        updateImage=findViewById(R.id.updateSI);
        users=findViewById(R.id.viewUsers);



        Intent intentname = getIntent();
        String receivedRole = intentname.getStringExtra("email");
        String allName =intentname.getStringExtra("name");




        GoToProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(ConsumerCoordinator.this, ProfileActivity.class);
                intentname.putExtra("email", receivedRole);
                intentname.putExtra("name", allName);
                intentname.putExtra("role", "Consumer Coordinator");
                startActivity(intentname);

            }
        });


        addReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(ConsumerCoordinator.this, AddR.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);
            }
        });



        users.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(ConsumerCoordinator.this, user_table.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);
            }
        });


        viewtable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentname = new Intent(ConsumerCoordinator.this, Report_table.class);
                intentname.putExtra("email", receivedRole);
                startActivity(intentname);
            }
        });

        updateImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentepf = new Intent(ConsumerCoordinator.this,ViewR.class);


                startActivity(intentepf);
            }
        });



    }










}
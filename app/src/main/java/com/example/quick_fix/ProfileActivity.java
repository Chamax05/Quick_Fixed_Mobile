package com.example.quick_fix;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class ProfileActivity extends AppCompatActivity {

    TextView nameU,epfU,roleU;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        nameU=findViewById(R.id.nameU);
        epfU=findViewById(R.id.epfU);
        roleU =findViewById(R.id.roleU);




        Intent intentname = getIntent();
        String receivedRole = intentname.getStringExtra("email");
        String allName =intentname.getStringExtra("name");
        String role =intentname.getStringExtra("role");

        nameU.setText(allName);
        epfU.setText(receivedRole);
        roleU.setText(role);






    }
}
package com.example.quick_fix;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quick_fix.databinding.ActivitySignupBinding;

import java.util.ArrayList;

public class SignupActivity extends AppCompatActivity {

    ActivitySignupBinding binding;
    DatabaseHelper databaseHelper;
    ListView listdata1;
    ArrayList list;
    ArrayAdapter adapter;

    Button showdata;




    String job;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding =ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);


        binding.signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = binding.signupEmail.getText().toString();
                String name = binding.signupName.getText().toString();
                String password = binding.signupPassword.getText().toString();
                String confirmPassword = binding.signupConform.getText().toString();
                RadioButton tc =findViewById(R.id.technician);
                RadioButton cc =findViewById(R.id.coordinator);
                RadioButton es =findViewById(R.id.superintendent);



                if(tc.isChecked()){
                    job =tc.getText().toString();
                } else if (es.isChecked()) {
                    job =es.getText().toString();
                } else if (cc.isChecked()) {
                    job =cc.getText().toString();
                }


                if (email.equals("") || name.equals("") || password.equals("") || confirmPassword.equals("") || job.equals(""))
                    Toast.makeText(SignupActivity.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {
                    if (password.equals(confirmPassword)){
                        boolean checkUseEmail = databaseHelper.checkEmail(email);

                        if (checkUseEmail==false){
                            boolean insert = databaseHelper.insertDta(email,name,password,job);

                            if (insert == true){
                                Toast.makeText(SignupActivity.this, "Signup Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent =new Intent(getApplicationContext(),LoginActivity.class);
                                startActivity(intent);}
                            else {
                                Toast.makeText(SignupActivity.this, "Signup Failed", Toast.LENGTH_SHORT).show();
                            }


                        }
                        else {
                            Toast.makeText(SignupActivity.this, "User already exists ", Toast.LENGTH_SHORT).show();
                        }

                    }
                    else {
                        Toast.makeText(SignupActivity.this, "Invalid Password", Toast.LENGTH_SHORT).show();
                    }
                }


            }
        });

        binding.loginRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =new Intent(getApplicationContext(),LoginActivity.class);
                startActivity(intent);

            }
        });




    }





}
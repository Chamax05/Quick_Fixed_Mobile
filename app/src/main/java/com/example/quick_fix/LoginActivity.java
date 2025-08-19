package com.example.quick_fix;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quick_fix.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    ActivityLoginBinding binding;
    DatabaseHelper databaseHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding =ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email =binding.loginEmail.getText().toString();
                String password =binding.loginPassword.getText().toString();

                if(email.equals("") || password.equals(""))
                    Toast.makeText(LoginActivity.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {
                    boolean checkCredentials = databaseHelper.checkEmailPassword(email,password);
                    String checkjobrole =databaseHelper.checkjob(email);
                    String checknameAll = databaseHelper.checkname(email);

                    if(checkCredentials==true) {
                        Toast.makeText(LoginActivity.this, "Login Successfully", Toast.LENGTH_SHORT).show();
                        if(checkjobrole.equals("cc")){


                            Intent intentname = new Intent(LoginActivity.this, ConsumerCoordinator.class);
                            intentname.putExtra("email", email);
                            intentname.putExtra("name", checknameAll);
                            startActivity(intentname);

                        } else if (checkjobrole.equals("tc")) {
                            Intent intentname = new Intent(LoginActivity.this, TechnicianDB.class);
                            intentname.putExtra("email", email);
                            intentname.putExtra("name", checknameAll);
                            startActivity(intentname);

                        }
                        else if (checkjobrole.equals("es")) {
                            Intent intentname = new Intent(LoginActivity.this, ElectricalSuperintentDB.class);
                            intentname.putExtra("email", email);
                            intentname.putExtra("name", checknameAll);
                            startActivity(intentname);


                        }


                        else {
                            Intent intent =new Intent(getApplicationContext(),ProfileActivity.class);
                            startActivity(intent);
                        }
                    }
                    else {
                        Toast.makeText(LoginActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();

                    }

                }


            }
        });

        binding.signupRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(LoginActivity.this,SignupActivity.class);
                startActivity(intent);

            }
        });


    }
}
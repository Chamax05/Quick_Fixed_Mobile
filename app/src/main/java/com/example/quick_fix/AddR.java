package com.example.quick_fix;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quick_fix.databinding.ActivityAddRBinding;
import com.example.quick_fix.databinding.ActivitySignupBinding;

import java.util.ArrayList;
import java.io.ByteArrayOutputStream;
public class AddR extends AppCompatActivity {

    ActivityAddRBinding binding;
    DatabaseHelperA databaseHelperA;

    TextView epfR1 ,selectedText2,selectedText;

    Spinner mySpinner;







    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddRBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mySpinner = findViewById(R.id.mySpinner);


        String[] items = {"Select Defective Type", "Meter Stopped", "Unauthorised Connection","Cut Out Seals Missing", "Services Wire Damaged", "Meter Damaged","Meter Exposed To Rain"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        mySpinner.setAdapter(adapter);


        mySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String typee = parent.getItemAtPosition(position).toString();
                binding.selectedText.setText(typee);
                selectedText2=findViewById(R.id.selectedText2);
                selectedText=findViewById(R.id.selectedText);






            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });





        databaseHelperA = new DatabaseHelperA(this);


        Intent intenepf = getIntent();



        String employee = intenepf.getStringExtra("email");
        binding.epfR.setText(employee);



        binding.submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String account = binding.account.getText().toString();
                String description = binding.description.getText().toString();
                String type =binding.selectedText.getText().toString();
                String lat = binding.latR.getText().toString();
                String lng = binding.lngR.getText().toString();
                String state ="Not Fixed";

                byte[] imageBytes = getDefaultImageBytes();










                if (account.equals("") || type.equals("") || type.equals("Select Defective Type") || description.equals("") || employee.equals("") || state.equals(""))
                    Toast.makeText(AddR.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();

                else {

                    if (account.length() != 10) {
                        Toast.makeText(AddR.this, "Invalid Account Number", Toast.LENGTH_SHORT).show();
                    } else {

                        boolean checkUseEmail = databaseHelperA.checkEmail(account);

                        if (checkUseEmail == false) {
                            boolean insert = databaseHelperA.insertDta(account, type, state, description, employee, lat, lng, imageBytes);

                            if (insert == true) {
                                Toast.makeText(AddR.this, "Added Successfully", Toast.LENGTH_SHORT).show();

                                Intent intent = new Intent(getApplicationContext(), AddLocation.class);
                                intent.putExtra("account", account);
                                startActivity(intent);
                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                finish();

                            } else {
                                Toast.makeText(AddR.this, "Failed", Toast.LENGTH_SHORT).show();
                            }


                        } else {
                            Toast.makeText(AddR.this, "User already exists ", Toast.LENGTH_SHORT).show();
                        }


                    }
                }


            }
        });





    }
    private byte[] getDefaultImageBytes() {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.bt3); // Put your default_profile.png in res/drawable
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }




}
package com.example.quick_fix;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class TechnicianDB extends AppCompatActivity implements SensorEventListener {

    TextView roleTextView, nameUser;
    private TextView tempText,tempState;
    private SensorManager sensorManager;
    private Sensor tempSensor;
    Button gotoprofilrT, navigateReport, viewtable, updateImage, users;

    private String receivedRole, allName;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_technician_db);

        gotoprofilrT = findViewById(R.id.goToProfileT);
        viewtable = findViewById(R.id.viewTable);
        updateImage = findViewById(R.id.updateSI);
        users = findViewById(R.id.viewUsers);
        tempText = findViewById(R.id.tempText);
        tempState = findViewById(R.id.tempStateCc);

        // Setup sensor manager
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null) {
            tempSensor = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
        }

        if (tempSensor == null) {
            tempText.setText("No temperature sensor");
            tempState.setText("Invalid Temperature ");
            Toast.makeText(this, "Temperature sensor not available", Toast.LENGTH_LONG).show();
        }

        // Receive intent data
        Intent intentname = getIntent();
        receivedRole = intentname.getStringExtra("email");
        allName = intentname.getStringExtra("name");

        // Button listeners
        gotoprofilrT.setOnClickListener(v -> {
            Intent i = new Intent(TechnicianDB.this, ProfileActivity.class);
            i.putExtra("email", receivedRole);
            i.putExtra("name", allName);
            i.putExtra("role", "Technician");
            startActivity(i);
        });

        users.setOnClickListener(v -> {
            Intent i = new Intent(TechnicianDB.this, user_table.class);
            i.putExtra("email", receivedRole);
            startActivity(i);
        });

        viewtable.setOnClickListener(v -> {
            Intent i = new Intent(TechnicianDB.this, Report_table.class);
            i.putExtra("email", receivedRole);
            startActivity(i);
        });

        updateImage.setOnClickListener(v -> {
            Intent i = new Intent(TechnicianDB.this, ViewR.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (tempSensor != null) {
            sensorManager.registerListener(this, tempSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (tempSensor != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_AMBIENT_TEMPERATURE) {
            float temp = event.values[0]; // temperature in °C
            tempText.setText("Temperature: " + temp + " °C");

            if (temp > 0 && temp < 10) {
                tempState.setText("Very Cold Day");
            } else if (temp >= 10 && temp < 20) {
                tempState.setText("Cool Day");
            } else if (temp >= 20 && temp < 25) {
                tempState.setText("Normal Day");
            } else if (temp >= 25 && temp < 30) {
                tempState.setText("Warm Day" );
            } else if (temp >= 30 && temp < 35) {
                tempState.setText("Hot Day");
            } else if (temp >= 35) {
                tempState.setText("Very Hot Day");
            } else {
                tempState.setText("Invalid"); // For temp <= 0
            }

        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}

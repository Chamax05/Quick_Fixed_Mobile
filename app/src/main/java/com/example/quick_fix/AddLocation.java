package com.example.quick_fix;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

public class AddLocation extends AppCompatActivity implements OnMapReadyCallback {

    private final int FINE_PERMISSION_CODE = 1;
    private GoogleMap myMap;
    android.location.Location currentLocation;

    FusedLocationProviderClient fusedLocationProviderClient;
    TextView locationTextl, locationTextg, userepf;
    Button buttonInsert,refreshMap;
    DatabaseHelperA databaseHelperA;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_location);

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
        databaseHelperA = new DatabaseHelperA(this); // ✅ initialize DB

        buttonInsert = findViewById(R.id.buttonInsert);
        refreshMap =findViewById(R.id.refreshMap);
        locationTextl = findViewById(R.id.myLovationTextl);
        locationTextg = findViewById(R.id.myLovationTextg);
        userepf = findViewById(R.id.userepf);





        refreshMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                refreshMap();
            }
        });




        // Optional: Get the job_id from intent
        Intent intent = getIntent();
        String account = intent.getStringExtra("account");

        int jobId = intent.getIntExtra("job_id", -1); // Use this to dynamically get ID
        String receivedRole = intent.getStringExtra("email");
        userepf.setText(receivedRole);

        getLastLocation();

        buttonInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String lat = locationTextl.getText().toString();
                String lng = locationTextg.getText().toString();

                String jobId =databaseHelperA.checkId(account);

                boolean checkUseEmail = databaseHelperA.checkEmail(account);


                boolean success = databaseHelperA.updateLatLng(Integer.parseInt(jobId), lat, lng);

                if (success) {
                    Toast.makeText(AddLocation.this, "Location updated successfully", Toast.LENGTH_SHORT).show();
                    Intent intent =new Intent(getApplicationContext(),MainActivity.class);
                    intent.putExtra("account", account);
                    startActivity(intent);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    finish();


                } else {
                    Toast.makeText(AddLocation.this, "Update failed: job ID not found", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void getLastLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, FINE_PERMISSION_CODE);
            return;
        }

        Task<android.location.Location> task = fusedLocationProviderClient.getLastLocation();
        task.addOnSuccessListener(new OnSuccessListener<android.location.Location>() {
            @Override
            public void onSuccess(android.location.Location location) {
                if (location != null) {
                    currentLocation = location;
                    SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
                    mapFragment.getMapAsync(AddLocation.this);
                }
            }
        });
    }



    private void refreshMap() {
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(AddLocation.this); // or simply 'this' if inside the same activity
        }
    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;
        LatLng myLocation = new LatLng(currentLocation.getLatitude(), currentLocation.getLongitude());
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(myLocation, 18.0f));

        MarkerOptions options = new MarkerOptions().position(myLocation).title("My Location");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.getUiSettings().setZoomControlsEnabled(true);
        myMap.addMarker(options);

        double latitude = myLocation.latitude;
        double longitude = myLocation.longitude;

        locationTextl.setText(String.valueOf(latitude));
        locationTextg.setText(String.valueOf(longitude));
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);
        if (requestCode == FINE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getLastLocation();
            } else {
                Toast.makeText(this, "Location permission is denied. Please allow it.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}

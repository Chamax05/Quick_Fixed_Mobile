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


public class Location extends AppCompatActivity implements OnMapReadyCallback {

    private final int FINE_PERMISSION_CODE = 1;
    private GoogleMap myMap;

    android.location.Location currentLocation;

    FusedLocationProviderClient fusedLocationProviderClient;

    TextView locationTextl,locationTextg,userepf;
    Button locationButton;

    DatabaseHelp2 myDb;
    EditText editName ,editCourse,editMarks;

    Button btnAddData ;






    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_location);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);


        myDb = new DatabaseHelp2(this);

        editName = findViewById(R.id.editName);
        editCourse = findViewById(R.id.editCourse);
        editMarks = findViewById(R.id.editMarks);
        btnAddData = findViewById(R.id.buttonInsert);
        locationTextl=findViewById(R.id.myLovationTextl);
        locationTextg=findViewById(R.id.myLovationTextg);
        userepf= findViewById(R.id.userepf);

        Intent intentname = getIntent();
        String receivedRole = intentname.getStringExtra("email");
        userepf.setText(receivedRole);


        addData();


        getLastLocation();











    }

    private void getLastLocation(){
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
         ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION},FINE_PERMISSION_CODE);
            return;
        }
        Task<android.location.Location> task = fusedLocationProviderClient.getLastLocation();
        task.addOnSuccessListener(new OnSuccessListener<android.location.Location>() {
            @Override
            public void onSuccess(android.location.Location location) {

                if(location != null){

                    currentLocation = location;
                    SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
                    mapFragment.getMapAsync(Location.this);

                }
            }
        });


    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        myMap =googleMap;
        LatLng myLocation = new LatLng(currentLocation.getLatitude(),currentLocation.getLongitude());

        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(myLocation,18.0f));

        MarkerOptions options = new MarkerOptions().position(myLocation).title("My Location");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.getUiSettings().setZoomControlsEnabled(true);
        myMap.addMarker(options);



        double latitude = myLocation.latitude;
        double longitude = myLocation.longitude;


        String locationText1 = "Latitude: " + latitude + "\nLongitude: " + longitude;
        String latidude =String.valueOf(latitude);
        locationTextl.setText(latidude);
        String Longitude =String.valueOf(longitude);
        locationTextg.setText(Longitude);







    }

    @Override
    public void onRequestPermissionsResult (int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);
        if(requestCode==FINE_PERMISSION_CODE){
            if(grantResults.length>0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                getLastLocation();
            }
            else {
                Toast.makeText(this, "Location permission is denied,Plese allow the permission", Toast.LENGTH_SHORT).show();
            }
        }


    }



    public void addData() {
        btnAddData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String account = editName.getText().toString().trim();
                String type = editCourse.getText().toString().trim();
                String dicription = editMarks.getText().toString().trim();
                String employee =userepf.getText().toString();
                String lat = locationTextl.getText().toString().trim();
                String lng = locationTextg.getText().toString().trim();


                // Validation check
                if (account.isEmpty() || type.isEmpty() || dicription.isEmpty() ||lat.isEmpty() ||lng.isEmpty() || employee.isEmpty()) {
                    Toast.makeText(Location.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                    return; // stop here if validation fails
                }

                // Insert into database
                boolean isDataInserted = myDb.insertData(account, type, dicription,employee,lat, lng);

                if (isDataInserted) {
                    Toast.makeText(Location.this, "Data inserted properly", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(Location.this, "Data already exists ", Toast.LENGTH_LONG).show();
                }
            }
        });
    }




}
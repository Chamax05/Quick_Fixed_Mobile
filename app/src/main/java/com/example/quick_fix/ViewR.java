package com.example.quick_fix;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quick_fix.databinding.ActivityLoginBinding;
import com.example.quick_fix.databinding.ActivityViewRBinding;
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

public class ViewR extends  AppCompatActivity implements OnMapReadyCallback {

    private final int FINE_PERMISSION_CODE = 1;

    ActivityViewRBinding binding;
    DatabaseHelperA databaseHelperA;

    FusedLocationProviderClient fusedLocationProviderClient;
    private GoogleMap myMap;
    android.location.Location currentLocation;
    private EditText editStart;
    private EditText editEnd;

    TextView locationTextl, locationTextg;

    Button image,location;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewRBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);

        databaseHelperA = new DatabaseHelperA(this);

        binding.find.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String job_id =binding.jobId.getText().toString();


                if(job_id.equals(""))
                    Toast.makeText(ViewR.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {

                    String checkaccount =databaseHelperA.checkjob(job_id);
                    String checktype =databaseHelperA.checktype(job_id);
                    String checkdes =databaseHelperA.checkdes(job_id);
                    String checkemp =databaseHelperA.checkemp(job_id);
                    String checkstate =databaseHelperA.checkState(job_id);


                    binding.accountN.setText(checkaccount);
                    binding.typeV.setText(checktype);
                    binding.descriptionV.setText(checkdes);
                    binding.employeeV.setText(checkemp);
                    binding.ststeV.setText(checkstate);


                    locationTextl = findViewById(R.id.locationTextl);
                    locationTextg = findViewById(R.id.locationTextg);
                    image =findViewById(R.id.btnFind);
                    location=findViewById(R.id.findImage);

                    image.setVisibility(View.VISIBLE);
                    location.setVisibility(View.VISIBLE);



                    Toast.makeText(ViewR.this, "View Successfully", Toast.LENGTH_SHORT).show();

                    }





            }
        });

        getLastLocation();

        binding.findImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String job_id =binding.jobId.getText().toString();
                Intent intent = new Intent(ViewR.this, ViewImageActivity.class);
                intent.putExtra("job_id", job_id); // pass job_id here
                startActivity(intent);
            }
        });

        binding.btnFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String job_id =binding.jobId.getText().toString();

                String stlat = locationTextl.getText().toString().trim();
                String stlng = locationTextg.getText().toString().trim();
                String lat =databaseHelperA.checkLat(job_id);
                String lng =databaseHelperA.checkLng(job_id);





                if(lat.equals("") || lng.equals("") || stlat.equals("") || stlng.equals("")){
                    Toast.makeText(ViewR.this, "please enter starting location and direction ", Toast.LENGTH_SHORT).show();
                }
                else {

                    getPath(stlat,stlng,lat,lng);

                }
            }
        });




    }

    private void getPath (String stlat, String stlng, String lat, String lng){

        String origin = stlat + "," + stlng;
        String destination = lat + "," + lng;

        try {
            Uri uri= Uri.parse("https://www.google.com/maps/dir/"+origin+"/"+destination);
            Intent intent = new Intent(Intent.ACTION_VIEW,uri);
            intent.setPackage("com.google.android.apps.maps");
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

        }
        catch (ActivityNotFoundException exception){
            Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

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

        binding.locationTextl.setText(String.valueOf(latitude));
        binding.locationTextg.setText(String.valueOf(longitude));


    }




    private void getLastLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},FINE_PERMISSION_CODE);
            return;
        }

        Task<Location> task = fusedLocationProviderClient.getLastLocation();
        task.addOnSuccessListener(new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(android.location.Location location) {
                if (location != null) {
                    currentLocation = location;
                    SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
                    mapFragment.getMapAsync(ViewR.this);
                }
            }
        });
    }
}
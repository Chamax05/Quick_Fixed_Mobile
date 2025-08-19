package com.example.quick_fix;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewImageActivity extends AppCompatActivity {

    DatabaseHelperA databaseHelperA;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_image);


        imageView = findViewById(R.id.imageViewOnly);
        databaseHelperA = new DatabaseHelperA(this);

        // Get job_id passed via Intent
        String jobId = getIntent().getStringExtra("job_id");
        if (jobId == null || jobId.isEmpty()) {
            Toast.makeText(this, "Job ID missing", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Fetch image bytes from DB
        byte[] imageBytes = databaseHelperA.getImageByJobId(jobId);
        if (imageBytes != null && imageBytes.length > 0) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                Toast.makeText(this, "Failed to decode image", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No image found for this job", Toast.LENGTH_SHORT).show();
        }
    }
}

package com.example.gallery;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Gallery extends AppCompatActivity {

    private int currentImageIndex = 4;

    private ImageView imageView;

    private int[] imageResources;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gallery);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.galleryView), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views and buttons
        imageView = findViewById(R.id.imageView);
        Button leftButton = findViewById(R.id.leftButton);
        Button rightButton = findViewById(R.id.rightButton);

        imageResources = new int[]{
                R.drawable.image_1,
                R.drawable.image_2,
                R.drawable.image_3,
                R.drawable.image_4,
                R.drawable.image_5,
                R.drawable.image_6,
        };

        // Show first image
        displayImage();

        // Set button click listeners
        leftButton.setOnClickListener(v -> showPreviousImage());
        rightButton.setOnClickListener(v -> showNextImage());
    }

    private void displayImage() {
        imageView.setImageResource(imageResources[currentImageIndex]);
    }

    private void showNextImage() {
        // Avoid overflow
        if (currentImageIndex + 1 > imageResources.length - 1) {
            currentImageIndex = 0;
        } else {
            currentImageIndex++;
        }
        displayImage();
    }

    private void showPreviousImage() {
        // Avoid underflow
        if (currentImageIndex - 1 < 0) {
            currentImageIndex = imageResources.length - 1;
        } else {
            currentImageIndex--;
        }
        displayImage();
    }
}
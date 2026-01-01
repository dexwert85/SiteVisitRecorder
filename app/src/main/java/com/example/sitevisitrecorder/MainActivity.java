package com.example.sitevisitrecorder;

import android.app.ComponentCaller;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Spinner spinner;
    private EditText etNotes;
    private Button btnCapture, btnSubmit;
    private ImageView imageView;
    private Bitmap bitmap;

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data, @NonNull ComponentCaller caller) {
        super.onActivityResult(requestCode, resultCode, data, caller);

        if (requestCode == 0) {
            if (resultCode == RESULT_OK) {
                bitmap = (Bitmap)data.getExtras().get("data");
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        etNotes = findViewById(R.id.visit_notes);
        btnCapture = findViewById(R.id.capture);
        btnSubmit = findViewById(R.id.submit);
        imageView = findViewById(R.id.imageView);

        String[] placeTypes = {
            "Restaurant",
            "Retail Store",
            "Park",
            "Museum",
            "Hotel",
            "Gym",
            "Library",
            "Pharmacy",
            "Movie Theater",
            "Gas Station"
        };

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, placeTypes);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(arrayAdapter);

        btnCapture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 0);
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, DataShow.class);
                intent.putExtra("TYPE", spinner.getSelectedItem().toString());
                intent.putExtra("NOTES", etNotes.getText().toString());
                intent.putExtra("IMAGE", bitmap);

                startActivity(intent);
                finish();
            }
        });
    }
}
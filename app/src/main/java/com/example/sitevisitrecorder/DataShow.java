package com.example.sitevisitrecorder;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DataShow extends AppCompatActivity {
    private TextView tvType, tvNotes;
    private ImageView imageView;
    private Button btnBack;
    private Bitmap bitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_show);

        tvType = findViewById(R.id.site_type);
        tvNotes = findViewById(R.id.visit_notes);
        imageView = findViewById(R.id.imageView);
        btnBack = findViewById(R.id.back);

        Intent get = getIntent();
        String type, notes;
        type = get.getStringExtra("TYPE");
        notes = get.getStringExtra("NOTES");
        bitmap = get.getParcelableExtra("IMAGE");

        tvType.setText(type);
        tvNotes.setText(notes);
        imageView.setImageBitmap(bitmap);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DataShow.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
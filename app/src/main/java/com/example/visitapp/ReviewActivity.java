package com.example.visitapp;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ReviewActivity extends AppCompatActivity {

    private TextView typeResult;
    private TextView notesResult;
    private ImageView finalImageView;
    private Button btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

                typeResult = findViewById(R.id.typeResult);
                 notesResult = findViewById(R.id.notesResult);
                 finalImageView = findViewById(R.id.finalImageView);
                 btnBack = findViewById(R.id.btnBack);


                String type = getIntent().getStringExtra("SITE_TYPE");
                String notes = getIntent().getStringExtra("NOTES");
                Bitmap photo = getIntent().getParcelableExtra("PHOTO");


                typeResult.setText(type);
                notesResult.setText(notes);
                if (photo != null) {
                    finalImageView.setImageBitmap(photo);
                }


                btnBack.setOnClickListener(v -> finish());
            }
        }


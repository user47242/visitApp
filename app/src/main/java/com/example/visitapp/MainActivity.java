package com.example.visitapp;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Spinner siteTypeSpinner;
    private EditText notesEditText;
    private ImageView photoImageView;
    private Bitmap capturedBitmap = null;
    private Button btnCapture,btnSubmit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


                siteTypeSpinner = findViewById(R.id.siteTypeSpinner);
                notesEditText = findViewById(R.id.notesEditText);
                photoImageView = findViewById(R.id.photoImageView);
                 btnCapture = findViewById(R.id.btnCapture);
                 btnSubmit = findViewById(R.id.btnSubmit);


                String[] siteTypes = {"متجر", "موقع بناء", "مكتبة", "مستودع"};
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, siteTypes);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                siteTypeSpinner.setAdapter(adapter);


                ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
                        new ActivityResultContracts.StartActivityForResult(),
                        result -> {
                            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                                Bundle extras = result.getData().getExtras();
                                capturedBitmap = (Bitmap) extras.get("data");
                                photoImageView.setImageBitmap(capturedBitmap);
                            }
                        }
                );

                btnCapture.setOnClickListener(v -> {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    cameraLauncher.launch(intent);
                });

                btnSubmit.setOnClickListener(v -> validateAndSend());
            }

            private void validateAndSend() {
                String notes = notesEditText.getText().toString().trim();
                String selectedType = siteTypeSpinner.getSelectedItem().toString();


                if (notes.isEmpty()) {
                    Toast.makeText(this, "يرجى إدخال ملاحظات الزيارة", Toast.LENGTH_SHORT).show();
                    return;
                }


                if (capturedBitmap == null) {
                    Toast.makeText(this, "يرجى التقاط صورة للموقع أولاً", Toast.LENGTH_SHORT).show();
                    return;
                }


                Intent intent = new Intent(MainActivity.this, ReviewActivity.class);
                intent.putExtra("SITE_TYPE", selectedType);
                intent.putExtra("NOTES", notes);
                intent.putExtra("PHOTO", capturedBitmap);
                startActivity(intent);
            }
        }


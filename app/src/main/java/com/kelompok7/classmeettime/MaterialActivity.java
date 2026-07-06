package com.kelompok7.classmeettime;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class MaterialActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_material);

        String subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        TextView tvTitle = findViewById(R.id.tvMaterialTitle);
        TextView tvContent = findViewById(R.id.tvMaterialContent);
        TextView tvPdfName = findViewById(R.id.tvPdfName);
        MaterialCardView cardVideo = findViewById(R.id.cardVideo);
        MaterialCardView cardPdf = findViewById(R.id.cardPdf);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        tvPdfName.setText("Modul_" + subjectName + ".pdf");

        // Query to get material for this subject
        String query = "SELECT title, content FROM materials m JOIN subjects s ON m.subject_id = s.id WHERE s.name = ?";
        Cursor cursor = db.rawQuery(query, new String[]{subjectName});

        if (cursor.moveToFirst()) {
            tvTitle.setText(cursor.getString(0));
            tvContent.setText(cursor.getString(1));
        } else {
            tvTitle.setText("Materi Belum Tersedia");
            tvContent.setText("Belum ada modul yang diunggah untuk mata pelajaran " + subjectName);
        }
        cursor.close();

        cardVideo.setOnClickListener(v -> {
            Toast.makeText(this, "Memutar Video Pembelajaran: " + subjectName, Toast.LENGTH_LONG).show();
        });

        cardPdf.setOnClickListener(v -> {
            Toast.makeText(this, "Mendownload Modul PDF: Modul_" + subjectName + ".pdf", Toast.LENGTH_LONG).show();
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
package com.kelompok7.classmeettime;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class SubjectDetailActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_detail);

        dbHelper = new DatabaseHelper(this);
        String subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        
        TextView tvSubjectName = findViewById(R.id.tvSubjectName);
        tvSubjectName.setText(subjectName);

        MaterialCardView cardMateri = findViewById(R.id.cardMateri);
        MaterialCardView cardTugas = findViewById(R.id.cardTugas);
        MaterialCardView cardNilai = findViewById(R.id.cardNilai);
        MaterialButton btnBack = findViewById(R.id.btnBack);
        MaterialButton btnShare = findViewById(R.id.btnShare);

        cardMateri.setOnClickListener(v -> {
            Intent intent = new Intent(this, MaterialActivity.class);
            intent.putExtra("SUBJECT_NAME", subjectName);
            startActivity(intent);
        });

        cardTugas.setOnClickListener(v -> {
            Intent intent = new Intent(this, SubmissionActivity.class);
            intent.putExtra("SUBJECT_NAME", subjectName);
            startActivity(intent);
        });
        
        cardNilai.setOnClickListener(v -> {
            String grade = dbHelper.getGrade(subjectName);
            Toast.makeText(this, "Nilai Anda: " + grade, Toast.LENGTH_LONG).show();
        });

        btnBack.setOnClickListener(v -> finish());
        
        btnShare.setOnClickListener(v -> Toast.makeText(this, "Bagikan materi " + subjectName, Toast.LENGTH_SHORT).show());
    }
}
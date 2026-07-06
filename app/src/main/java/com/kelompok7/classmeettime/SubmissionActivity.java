package com.kelompok7.classmeettime;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class SubmissionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submission);

        String subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        TextView tvLabel = findViewById(R.id.tvSubjectLabel);
        tvLabel.setText("Mata Pelajaran: " + subjectName);

        MaterialCardView btnSelect = findViewById(R.id.btnSelectFile);
        MaterialButton btnSubmit = findViewById(R.id.btnSubmitTask);
        MaterialButton btnBack = findViewById(R.id.btnBack);
        TextView tvFileName = findViewById(R.id.tvFileName);
        EditText etNotes = findViewById(R.id.etNotes);

        btnSelect.setOnClickListener(v -> {
            String simulatedFileName = "tugas_" + subjectName.toLowerCase().replace(" ", "_") + "_final.pdf";
            tvFileName.setText(simulatedFileName);
            tvFileName.setTextColor(getResources().getColor(R.color.primary_green));
            Toast.makeText(this, "File " + simulatedFileName + " dipilih", Toast.LENGTH_SHORT).show();
        });

        btnSubmit.setOnClickListener(v -> {
            String currentFile = tvFileName.getText().toString();
            if (currentFile.endsWith(".pdf")) {
                String notes = etNotes.getText().toString();
                String message = "Tugas " + subjectName + " Berhasil Dikirim!";
                if (!notes.isEmpty()) {
                    message += "\nCatatan: " + notes;
                }
                Toast.makeText(this, message, Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(this, "Silakan pilih file PDF tugas Anda terlebih dahulu", Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
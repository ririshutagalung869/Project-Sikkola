package com.kelompok7.classmeettime;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerSubjects;
    private DatabaseHelper dbHelper;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        containerSubjects = findViewById(R.id.containerSubjects);
        etSearch = findViewById(R.id.etSearch);
        MaterialButton btnLogout = findViewById(R.id.btnLogout);
        MaterialButton btnProfile = findViewById(R.id.btnProfile);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        loadSubjects("");

        findViewById(R.id.btnChat).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ChatActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnCalendar).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CalendarActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnInfo).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InfoActivity.class);
            startActivity(intent);
        });

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            Toast.makeText(this, "Berhasil Keluar", Toast.LENGTH_SHORT).show();
        });

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddClassActivity.class);
            startActivityForResult(intent, 100);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadSubjects(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadSubjects(String query) {
        containerSubjects.removeAllViews();
        List<String> subjects = dbHelper.getAllSubjects();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (String subject : subjects) {
            if (query.isEmpty() || subject.toLowerCase().contains(query.toLowerCase())) {
                View card = inflater.inflate(R.layout.item_subject, containerSubjects, false);
                
                TextView tvName = card.findViewById(R.id.tvSubjectName);
                TextView tvProgress = card.findViewById(R.id.tvProgressLabel);
                ProgressBar pb = card.findViewById(R.id.pbSubject);

                tvName.setText(subject);
                
                // Random progress for demo
                int progress = (subject.length() * 7) % 100;
                tvProgress.setText("Progres: " + progress + "%");
                pb.setProgress(progress);

                card.setOnClickListener(v -> openSubjectDetail(subject));
                containerSubjects.addView(card);
            }
        }
    }

    private void openSubjectDetail(String subjectName) {
        Intent intent = new Intent(MainActivity.this, SubjectDetailActivity.class);
        intent.putExtra("SUBJECT_NAME", subjectName);
        startActivity(intent);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK) {
            loadSubjects("");
        }
    }
}
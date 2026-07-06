package com.kelompok7.classmeettime;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class InfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<String> subjects = dbHelper.getAllSubjects();

        TextView tvTotalSubjects = findViewById(R.id.tvTotalSubjects);
        tvTotalSubjects.setText(String.valueOf(subjects.size()));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        
        findViewById(R.id.btnContactSupport).setOnClickListener(v -> 
            Toast.makeText(this, "Menghubungi Admin Sekolah: 0812-3456-7890", Toast.LENGTH_LONG).show()
        );
    }
}
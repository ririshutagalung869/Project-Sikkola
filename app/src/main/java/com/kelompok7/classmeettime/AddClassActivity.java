package com.kelompok7.classmeettime;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class AddClassActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_class);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        EditText etClassName = findViewById(R.id.etClassName);
        MaterialButton btnSave = findViewById(R.id.btnSaveClass);
        MaterialButton btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v -> {
            String className = etClassName.getText().toString().trim();
            if (!className.isEmpty()) {
                dbHelper.addSubject(className);
                Toast.makeText(this, "Kelas " + className + " Berhasil Ditambahkan!", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Nama kelas tidak boleh kosong", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}
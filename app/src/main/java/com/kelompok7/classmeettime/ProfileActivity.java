package com.kelompok7.classmeettime;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        
        TextView tvName = findViewById(R.id.tvProfileName);
        TextView tvClass = findViewById(R.id.tvProfileClass);
        TextView tvNISN = findViewById(R.id.tvNISN);
        TextView tvEmail = findViewById(R.id.tvEmail);
        SwitchMaterial switchDarkMode = findViewById(R.id.switchDarkMode);

        // Fetch "admin" profile (static for now)
        Cursor cursor = dbHelper.getUserProfile("admin");
        if (cursor != null && cursor.moveToFirst()) {
            tvName.setText(cursor.getString(3)); // full_name
            tvClass.setText(cursor.getString(4)); // class_name
            tvNISN.setText(cursor.getString(5)); // nisn
            tvEmail.setText(cursor.getString(6)); // email
            cursor.close();
        }

        // Check current mode to set switch state
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            switchDarkMode.setChecked(true);
        }

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                Toast.makeText(this, "Mode Malam Aktif", Toast.LENGTH_SHORT).show();
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                Toast.makeText(this, "Mode Terang Aktif", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
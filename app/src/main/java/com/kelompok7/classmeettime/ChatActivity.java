package com.kelompok7.classmeettime;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {

    private ChatAdapter adapter;
    private List<ChatMessage> messages = new ArrayList<>();
    private DatabaseHelper dbHelper;
    private RecyclerView rvChat;
    private EditText etMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        dbHelper = new DatabaseHelper(this);
        rvChat = findViewById(R.id.rvChat);
        etMessage = findViewById(R.id.etMessage);
        FloatingActionButton btnSend = findViewById(R.id.btnSend);

        adapter = new ChatAdapter(messages);
        rvChat.setLayoutManager(new LinearLayoutManager(this));
        rvChat.setAdapter(adapter);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        loadMessages();

        btnSend.setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                String time = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
                dbHelper.addMessage(text, "student", time);
                etMessage.setText("");
                loadMessages();
            }
        });
    }

    private void loadMessages() {
        messages.clear();
        Cursor cursor = dbHelper.getAllMessages();
        if (cursor.moveToFirst()) {
            do {
                String text = cursor.getString(1);
                String sender = cursor.getString(2);
                String time = cursor.getString(3);
                messages.add(new ChatMessage(text, sender, time));
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.notifyDataSetChanged();
        rvChat.scrollToPosition(messages.size() - 1);
    }
}
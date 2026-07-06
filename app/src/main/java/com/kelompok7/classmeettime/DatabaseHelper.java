package com.kelompok7.classmeettime;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SikkolaDB";
    private static final int DATABASE_VERSION = 4;

    // Table Users
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_FULL_NAME = "full_name";
    private static final String COLUMN_CLASS = "class_name";
    private static final String COLUMN_NISN = "nisn";
    private static final String COLUMN_EMAIL = "email";

    // Table Subjects
    private static final String TABLE_SUBJECTS = "subjects";
    private static final String COLUMN_SUB_ID = "id";
    private static final String COLUMN_SUB_NAME = "name";

    // Table Materials
    private static final String TABLE_MATERIALS = "materials";
    private static final String COLUMN_MAT_ID = "id";
    private static final String COLUMN_MAT_SUB_ID = "subject_id";
    private static final String COLUMN_MAT_TITLE = "title";
    private static final String COLUMN_MAT_CONTENT = "content";

    // Table Submissions (Assignments)
    private static final String TABLE_SUBMISSIONS = "submissions";
    private static final String COLUMN_SUBM_ID = "id";
    private static final String COLUMN_SUBM_SUB_ID = "subject_id";
    private static final String COLUMN_SUBM_FILE = "file_name";
    private static final String COLUMN_SUBM_GRADE = "grade";

    // Table Messages (Chat)
    private static final String TABLE_MESSAGES = "messages";
    private static final String COLUMN_MSG_ID = "id";
    private static final String COLUMN_MSG_TEXT = "message";
    private static final String COLUMN_MSG_SENDER = "sender"; // "student" or "teacher"
    private static final String COLUMN_MSG_TIME = "timestamp";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + "(" 
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " 
                + COLUMN_USERNAME + " TEXT, " 
                + COLUMN_PASSWORD + " TEXT, "
                + COLUMN_FULL_NAME + " TEXT, "
                + COLUMN_CLASS + " TEXT, "
                + COLUMN_NISN + " TEXT, "
                + COLUMN_EMAIL + " TEXT)");
        
        db.execSQL("CREATE TABLE " + TABLE_SUBJECTS + "(" + COLUMN_SUB_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_SUB_NAME + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_MATERIALS + "(" + COLUMN_MAT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_MAT_SUB_ID + " INTEGER, " + COLUMN_MAT_TITLE + " TEXT, " + COLUMN_MAT_CONTENT + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_SUBMISSIONS + "(" + COLUMN_SUBM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_SUBM_SUB_ID + " INTEGER, " + COLUMN_SUBM_FILE + " TEXT, " + COLUMN_SUBM_GRADE + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_MESSAGES + "(" + COLUMN_MSG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_MSG_TEXT + " TEXT, " + COLUMN_MSG_SENDER + " TEXT, " + COLUMN_MSG_TIME + " TEXT)");

        seedData(db);
    }

    private void seedData(SQLiteDatabase db) {
        ContentValues user = new ContentValues();
        user.put(COLUMN_USERNAME, "admin");
        user.put(COLUMN_PASSWORD, "admin");
        user.put(COLUMN_FULL_NAME, "Admin Sikkola");
        user.put(COLUMN_CLASS, "XII RPL 1");
        user.put(COLUMN_NISN, "0012345678");
        user.put(COLUMN_EMAIL, "admin@sikkola.sch.id");
        db.insert(TABLE_USERS, null, user);

        String[] subjects = {"Pemrograman", "Multimedia", "Matematika"};
        for (String subject : subjects) {
            ContentValues sub = new ContentValues();
            sub.put(COLUMN_SUB_NAME, subject);
            long subId = db.insert(TABLE_SUBJECTS, null, sub);

            ContentValues mat = new ContentValues();
            mat.put(COLUMN_MAT_SUB_ID, subId);
            mat.put(COLUMN_MAT_TITLE, "Pengenalan " + subject);
            mat.put(COLUMN_MAT_CONTENT, "Materi dasar " + subject);
            db.insert(TABLE_MATERIALS, null, mat);
            
            ContentValues subm = new ContentValues();
            subm.put(COLUMN_SUBM_SUB_ID, subId);
            subm.put(COLUMN_SUBM_FILE, "tugas.pdf");
            subm.put(COLUMN_SUBM_GRADE, "85");
            db.insert(TABLE_SUBMISSIONS, null, subm);
        }

        // Seed some messages
        addInitialMessages(db);
    }

    private void addInitialMessages(SQLiteDatabase db) {
        ContentValues msg1 = new ContentValues();
        msg1.put(COLUMN_MSG_TEXT, "Halo! Ada yang bisa Bapak bantu?");
        msg1.put(COLUMN_MSG_SENDER, "teacher");
        msg1.put(COLUMN_MSG_TIME, "10:00");
        db.insert(TABLE_MESSAGES, null, msg1);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBJECTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MATERIALS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBMISSIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MESSAGES);
        onCreate(db);
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_USER_ID}, COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?", new String[]{username, password}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public Cursor getUserProfile(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_USERS, null, COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);
    }

    public void addSubject(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SUB_NAME, name);
        db.insert(TABLE_SUBJECTS, null, values);
    }

    public List<String> getAllSubjects() {
        List<String> subjects = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SUBJECTS, new String[]{COLUMN_SUB_NAME}, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                subjects.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return subjects;
    }

    public void addMessage(String text, String sender, String time) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MSG_TEXT, text);
        values.put(COLUMN_MSG_SENDER, sender);
        values.put(COLUMN_MSG_TIME, time);
        db.insert(TABLE_MESSAGES, null, values);
    }

    public Cursor getAllMessages() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_MESSAGES, null, null, null, null, null, COLUMN_MSG_ID + " ASC");
    }

    public String getGrade(String subjectName) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_SUBM_GRADE + " FROM " + TABLE_SUBMISSIONS + " sm JOIN " + TABLE_SUBJECTS + " s ON sm." + COLUMN_SUBM_SUB_ID + " = s." + COLUMN_SUB_ID + " WHERE s." + COLUMN_SUB_NAME + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{subjectName});
        String grade = "Belum Dinilai";
        if (cursor.moveToFirst()) {
            grade = cursor.getString(0);
        }
        cursor.close();
        return grade;
    }
}
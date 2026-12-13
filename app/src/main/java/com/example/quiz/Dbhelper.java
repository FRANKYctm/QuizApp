package com.example.quiz;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Dbhelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "registration.db";
    private static final int DATABASE_VERSION = 5;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_RESULTS = "results";

    public Dbhelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUserTable = "CREATE TABLE IF NOT EXISTS " + TABLE_USERS +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT, is_logged_in INTEGER DEFAULT 0)";
        String createResultsTable = "CREATE TABLE IF NOT EXISTS " + TABLE_RESULTS +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, score INTEGER)";
        String createAdminTable = "CREATE TABLE IF NOT EXISTS admins " +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)";
        String createSummaryTable = "CREATE TABLE IF NOT EXISTS quiz_summary (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "total_questions INTEGER, " +
                "correct_answers INTEGER, " +
                "score_percent INTEGER)";

        db.execSQL(createSummaryTable);
        db.execSQL(createUserTable);
        db.execSQL(createResultsTable);
        db.execSQL(createAdminTable);

        ContentValues admin = new ContentValues();
        admin.put("username", "Collin");
        admin.put("password", "abc123");
        db.insert("admins", null, admin);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS results");
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS admins");
        db.execSQL("DROP TABLE IF EXISTS quiz_summary");
        onCreate(db);
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN is_logged_in INTEGER DEFAULT 0");
        }
    }
    public Cursor getAllQuizSummaries() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT username, total_questions, correct_answers, score_percent FROM quiz_summary", null);
    }

    public boolean validateAdmin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT 1 FROM admins WHERE username = ? AND password = ?", new String[]{username, password});
        boolean valid = (cursor.getCount() > 0);
        cursor.close();
        return valid;
    }
    public long insertQuizSummary(String username, int totalQuestions, int correctAnswers, int scorePercent) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("total_questions", totalQuestions);
        values.put("correct_answers", correctAnswers);
        values.put("score_percent", scorePercent);
        return db.insert("quiz_summary", null, values);
    }



    public long insertUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        values.put("is_logged_in", 0);
        return db.insert(TABLE_USERS, null, values);
    }

    // New method to avoid duplicate 0-score entries
    public long insertOrUpdateResult(String username, int score) {
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_RESULTS + " WHERE username = ?", new String[]{username});
        if (cursor.getCount() > 0) {
            // Update existing result
            ContentValues values = new ContentValues();
            values.put("score", score);
            int rows = db.update(TABLE_RESULTS, values, "username = ?", new String[]{username});
            cursor.close();
            return rows;
        } else {
            // Insert new result
            ContentValues values = new ContentValues();
            values.put("username", username);
            values.put("score", score);
            long id = db.insert(TABLE_RESULTS, null, values);
            cursor.close();
            return id;
        }
    }

    public boolean isUsernameTaken(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE username = ?", new String[]{username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean validateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT 1 FROM " + TABLE_USERS + " WHERE username = ? AND password = ?", new String[]{username, password});
        boolean valid = (cursor.getCount() > 0);
        cursor.close();
        return valid;
    }

    public void logoutAllUsers() {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("is_logged_in", 0);
        db.update(TABLE_USERS, cv, null, null);
    }

    public void loginUser(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("is_logged_in", 1);
        db.update(TABLE_USERS, cv, "username = ?", new String[]{username});
    }

    public String getLoggedInUsername() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT username FROM " + TABLE_USERS + " WHERE is_logged_in = 1 LIMIT 1", null);
        String username = null;
        if (cursor.moveToFirst()) {
            username = cursor.getString(0);
        }
        cursor.close();
        return username;
    }

    public Cursor getResultsForLoggedInUser() {
        String username = getLoggedInUsername();
        if (username == null) {
            return null;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT username, score FROM " + TABLE_RESULTS + " WHERE username = ?", new String[]{username});
    }
    public int getTotalUsers()
    {
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT COUNT(*) FROM users",
                        null);

        int total = 0;

        if(cursor.moveToFirst())
        {
            total = cursor.getInt(0);
        }

        cursor.close();

        return total;
    }

    public int getHighestScore()
    {
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT MAX(score_percent) FROM quiz_summary",
                        null);

        int highest = 0;

        if(cursor.moveToFirst())
        {
            highest = cursor.getInt(0);
        }

        cursor.close();

        return highest;
    }

    public int getAverageScore()
    {
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT AVG(score_percent) FROM quiz_summary",
                        null);

        int average = 0;

        if(cursor.moveToFirst())
        {
            average = cursor.getInt(0);
        }

        cursor.close();

        return average;
    }
    public int getPredictedScore(String username)
    {
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT score_percent FROM quiz_summary WHERE username = ?",
                new String[]{username});

        int n = 0;

        double sumX = 0;
        double sumY = 0;
        double sumXY = 0;
        double sumX2 = 0;

        while(cursor.moveToNext())
        {
            n++;

            double x = n;

            double y =
                    cursor.getInt(0);

            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
        }

        cursor.close();

        if(n < 2)
        {
            return 0;
        }

        double slope =
                ((n * sumXY) -
                        (sumX * sumY))
                        /
                        ((n * sumX2) -
                                (sumX * sumX));

        double intercept =
                (sumY -
                        (slope * sumX))
                        / n;

        double predictedScore =
                intercept +
                        slope * (n + 1);

        if(predictedScore > 100)
        {
            predictedScore = 100;
        }

        if(predictedScore < 0)
        {
            predictedScore = 0;
        }

        return (int) predictedScore;
    }

}
package com.example.toolrentalapp01;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "ToolRentalApp.db";

    public static final String ADMIN_TABLE = "admin";
    public static final String ORDER_TABLE = "orders";
    public static final String PAYMENT_TABLE = "payments"; // ✅ Added

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Admin table
        db.execSQL("CREATE TABLE IF NOT EXISTS " + ADMIN_TABLE + " (" +
                "username TEXT PRIMARY KEY, " +
                "password TEXT)");

        // Insert default admin
        db.execSQL("INSERT OR IGNORE INTO " + ADMIN_TABLE + " (username, password) VALUES ('admin', 'admin123')");

        // Orders table
        db.execSQL("CREATE TABLE IF NOT EXISTS " + ORDER_TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tool_name TEXT, " +
                "user_name TEXT, " +
                "rental_date TEXT, " +
                "return_date TEXT)");

        // ✅ Payment table
        db.execSQL("CREATE TABLE IF NOT EXISTS " + PAYMENT_TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "amount TEXT, " +
                "method TEXT, " +
                "reference TEXT, " +
                "date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + ADMIN_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + ORDER_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + PAYMENT_TABLE); // ✅ Drop payment table if upgrading
        onCreate(db);
    }

    // Admin login
    public boolean checkAdminCredentials(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + ADMIN_TABLE + " WHERE username=? AND password=?",
                new String[]{username, password});
        boolean result = cursor.getCount() > 0;
        cursor.close();
        return result;
    }

    // Register new admin
    public boolean registerAdmin(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + ADMIN_TABLE + " WHERE username=?", new String[]{username});
        if (cursor.getCount() > 0) {
            cursor.close();
            return false;
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        long result = db.insert(ADMIN_TABLE, null, values);
        return result != -1;
    }

    // Insert order
    public boolean insertOrder(String toolName, String userName, String rentalDate, String returnDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tool_name", toolName);
        values.put("user_name", userName);
        values.put("rental_date", rentalDate);
        values.put("return_date", returnDate);
        long result = db.insert(ORDER_TABLE, null, values);
        return result != -1;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        List<Order> orderList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + ORDER_TABLE, null);

        if (cursor.moveToFirst()) {
            do {
                String toolName = cursor.getString(cursor.getColumnIndexOrThrow("tool_name"));
                String userName = cursor.getString(cursor.getColumnIndexOrThrow("user_name"));
                String rentalDate = cursor.getString(cursor.getColumnIndexOrThrow("rental_date"));
                String returnDate = cursor.getString(cursor.getColumnIndexOrThrow("return_date"));

                orderList.add(new Order(toolName, userName, rentalDate, returnDate));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return orderList;
    }

    // ✅ Insert payment
    public boolean insertPayment(String amount, String method, String reference, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", amount);
        values.put("method", method);
        values.put("reference", reference);
        values.put("date", date);
        long result = db.insert(PAYMENT_TABLE, null, values);
        return result != -1;
    }

    // ✅ Get all payments
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + PAYMENT_TABLE, null);

        if (cursor.moveToFirst()) {
            do {
                String amount = cursor.getString(cursor.getColumnIndexOrThrow("amount"));
                String method = cursor.getString(cursor.getColumnIndexOrThrow("method"));
                String reference = cursor.getString(cursor.getColumnIndexOrThrow("reference"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

                payments.add(new Payment(amount, method, reference, date));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return payments;
    }
}

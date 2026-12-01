package com.example.amna_northwindapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "northwind.db";
    private final Context myContext;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, 1);
        this.myContext = context;
        copyDatabaseIfNotExists();
    }

    private void copyDatabaseIfNotExists() {
        String dbPath = myContext.getDatabasePath(DB_NAME).getPath();
        java.io.File dbFile = new java.io.File(dbPath);
        if (!dbFile.exists()) {
            try {
                InputStream is = myContext.getAssets().open(DB_NAME);
                OutputStream os = new FileOutputStream(dbPath);
                byte[] buffer = new byte[1024];
                int length;
                while ((length = is.read(buffer)) > 0) {
                    os.write(buffer, 0, length);
                }
                os.flush();
                os.close();
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override public void onCreate(SQLiteDatabase db) {}
    @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {}

    // H1: Bericht sortiert nach Telefon
    public Cursor getReport1() {
        return getReadableDatabase().rawQuery(
                "SELECT ContactName, CompanyName, ContactTitle, Phone FROM Customers ORDER BY Phone", null);
    }

    // H2: Kunden ohne Faxnummer
    public Cursor getReport2() {
        return getReadableDatabase().rawQuery(
                "SELECT ContactName, CompanyName, Fax FROM Customers WHERE Fax IS NULL OR Fax = '' ORDER BY ContactName", null);
    }

    // H3: Suche nach Ländern
    public Cursor searchCountries(String input) {
        // Zerlegt "UK, USA" in ['UK', 'USA']
        String[] countries = input.split(",");
        StringBuilder whereClause = new StringBuilder("Country IN (");
        for (int i = 0; i < countries.length; i++) {
            whereClause.append("'").append(countries[i].trim()).append("'");
            if (i < countries.length - 1) whereClause.append(",");
        }
        whereClause.append(")");

        return getReadableDatabase().rawQuery(
                "SELECT ContactName, CompanyName, City, Country FROM Customers WHERE " + whereClause.toString(), null);
    }
}

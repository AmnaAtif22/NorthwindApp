package com.example.amna_northwindapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private TextView txtDisplay;
    private EditText editSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Name der App im Code/Titel setzen (Aufgabe: Erste 6 Buchstaben deines Namens)
        setTitle("DeinNaNorthwind");

        dbHelper = new DatabaseHelper(this);
        txtDisplay = findViewById(R.id.txtDisplay);
        editSearch = findViewById(R.id.editSearch);

        // Automatische Anzeige beim Start (Handlungsschritt 1)
        showH1();

        // Button H1: Anzeige + Editorzeile löschen
        findViewById(R.id.btnH1).setOnClickListener(v -> {
            editSearch.setText("");
            showH1();
        });

        // Button H2: Kunden ohne Fax
        findViewById(R.id.btnH2).setOnClickListener(v -> {
            Cursor c = dbHelper.getReport2();
            displayCursor(c, new String[]{"ContactName", "CompanyName", "Fax"});
        });

        // Button H3: Suche
        findViewById(R.id.btnH3).setOnClickListener(v -> {
            String input = editSearch.getText().toString();
            if (!input.isEmpty()) {
                Cursor c = dbHelper.searchCountries(input);
                displayCursor(c, new String[]{"ContactName", "CompanyName", "City", "Country"});
            }
        });
    }

    private void showH1() {
        Cursor c = dbHelper.getReport1();
        displayCursor(c, new String[]{"ContactName", "CompanyName", "ContactTitle", "Phone"});
    }

    private void displayCursor(Cursor c, String[] columns) {
        StringBuilder sb = new StringBuilder();
        if (c.moveToFirst()) {
            do {
                for (String col : columns) {
                    String val = c.getString(c.getColumnIndexOrThrow(col));
                    sb.append(col).append(": ").append(val != null ? val : "N/A").append("\n");
                }
                sb.append("----------------------------\n");
            } while (c.moveToNext());
        } else {
            sb.append("Keine Einträge gefunden.");
        }
        c.close();
        txtDisplay.setText(sb.toString());
    }
}
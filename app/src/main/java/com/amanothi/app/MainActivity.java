package com.amanothi.app;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color; 

public class MainActivity extends Activity {

    private EditText noteInput;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("amanothi", MODE_PRIVATE);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor (Color.parseColor("#C8E6C9"));
        layout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Amanothi Ami");
        title.setTextSize(28);
        layout.addView(title);

        noteInput = new EditText(this);
        noteInput.setHint("Bhala inothi yakho lapha...");
        noteInput.setMinLines(8);
        noteInput.setText(prefs.getString("note", ""));
        layout.addView(noteInput);

        Button saveButton = new Button(this);
        saveButton.setText("GCINA INOTHI");
        saveButton.setOnClickListener(v -> {
            prefs.edit().putString("note", noteInput.getText().toString()).apply();
            Toast.makeText(this, "Inothi igciniwe", Toast.LENGTH_SHORT).show();
        });
        layout.addView(saveButton);

        setContentView(layout);
    }
}

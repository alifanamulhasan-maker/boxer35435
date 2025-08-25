package com.b2g.online.ui;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.b2g.online.R;
import com.b2g.online.util.LessonsRepo;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button a1 = findViewById(R.id.btnA1);
        Button a2 = findViewById(R.id.btnA2);
        Button b1 = findViewById(R.id.btnB1);
        Button goethe = findViewById(R.id.btnGoethe);

        a1.setOnClickListener(v -> openLevel("A1"));
        a2.setOnClickListener(v -> openLevel("A2"));
        b1.setOnClickListener(v -> openLevel("B1"));
        goethe.setOnClickListener(v -> openLevel("GOETHE_B1"));

        AsyncTask.execute(() -> {
            try {
                LessonsRepo.getInstance(this).ensureDataLoaded();
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Using offline lessons", Toast.LENGTH_SHORT).show());
            }
        });
    }

    void openLevel(String level) {
        Intent i = new Intent(this, LevelActivity.class);
        i.putExtra("level", level);
        startActivity(i);
    }
}
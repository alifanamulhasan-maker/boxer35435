package com.b2g.online.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.b2g.online.R;
import com.b2g.online.util.LessonsRepo;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class LevelActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level);

        String level = getIntent().getStringExtra("level");
        setTitle(level + " Lessons");

        ListView lv = findViewById(R.id.listLessons);

        ArrayList<String> titles = new ArrayList<>();
        ArrayList<String> bodies = new ArrayList<>();
        try {
            JSONArray arr = LessonsRepo.getInstance(this).getLessonsFor(level);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                titles.add(o.optString("title", "Lesson " + (i+1)));
                bodies.add(o.optString("body", ""));
            }
        } catch (Exception e) {
            titles.add("No data");
            bodies.add("Failed to load lessons");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(this, LessonDetailActivity.class);
            i.putExtra("title", titles.get(position));
            i.putExtra("body", bodies.get(position));
            startActivity(i);
        });
    }
}
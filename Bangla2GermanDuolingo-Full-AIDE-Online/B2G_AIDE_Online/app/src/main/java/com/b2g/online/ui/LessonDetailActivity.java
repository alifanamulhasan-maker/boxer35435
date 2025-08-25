package com.b2g.online.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.b2g.online.R;

public class LessonDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String title = getIntent().getStringExtra("title");
        String body = getIntent().getStringExtra("body");

        ((TextView)findViewById(R.id.tvLessonTitle)).setText(title);
        ((TextView)findViewById(R.id.tvLessonBody)).setText(body);
    }
}
package com.example.programs;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class NextActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.next_activity);

        Bundle extras = getIntent().getExtras();
        String message = extras.getString("message");
        
        TextView nextText = (TextView) findViewById(R.id.nextTextView);
        nextText.setText(message);
    }
}
package com.example.programs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import android.content.Intent;
import android.widget.ImageButton;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton nextButton = (ImageButton) findViewById(R.id.Programbutton);
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent nextScreen = new Intent(getApplicationContext(), ProgramActivity.class);
                nextScreen.putExtra("message", "Hello from MainActivity");
                startActivity(nextScreen);
            }
        });
        ImageButton NewsButton = (ImageButton)findViewById(R.id.Newsbutton);
        NewsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                FileDownloader news = new FileDownloader("https://www.computingsystems.me/etcapp/news/news.xml", MainActivity.this);
                news.setOnResultsListener(new AsyncResponse() {

                    public void processFinish(String output) {
                        Intent news = new Intent(getApplicationContext(), NewsActivity.class);
                        news.putExtra("xmlData", output);
                        startActivity(news);
                    }
                });
                news.execute();
            }
        });

        ImageButton scheduleButton = (ImageButton) findViewById(R.id.Schedulebutton);
        scheduleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent nextScreen = new Intent(getApplicationContext(), SpinnersActivity.class);
                nextScreen.putExtra("message", "Hello from MainActivity");
                startActivity(nextScreen);
            }
        });

        ImageButton metrobusButton = (ImageButton) findViewById(R.id.Metrobusbutton);
        metrobusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent webIntent = new Intent(getApplicationContext(), WebIntent.class);
                webIntent.putExtra("url", "https://metrobus.com/home/");
                startActivity(webIntent);

            }
        });

        ImageButton contactsButton = (ImageButton) findViewById(R.id.Contactsbutton);
        contactsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent nextScreen = new Intent(getApplicationContext(), ContactsActivity.class);
                nextScreen.putExtra("message", "Hello from MainActivity");
                startActivity(nextScreen);
            }
        });

        ImageButton calendarButton = (ImageButton) findViewById(R.id.Calendarbutton);
        calendarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent nextScreen = new Intent(getApplicationContext(), CalendarActivity.class);
                nextScreen.putExtra("message", "Hello from MainActivity");
                startActivity(nextScreen);
            }
        });




    }

}
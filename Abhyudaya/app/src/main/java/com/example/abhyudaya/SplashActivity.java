package com.example.abhyudaya;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Required only first time to insert records into UserInfo table
        //MyDBHelper dbHelper = new MyDBHelper(this);
        //dbHelper.addUserInfo();

        Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
        //Intent intent = new Intent(SplashActivity.this, SummaryActivity.class);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                startActivity(intent);
                finish();
            }
        }, 3000);
    }


}
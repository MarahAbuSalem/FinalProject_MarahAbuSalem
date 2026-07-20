package com.example.finalproject.activities;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;

public class SplashScreen extends AppCompatActivity {
    ImageView logo;
    TextView tvAppName,tvTagline;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        tvAppName = findViewById(R.id.tvAppName);
        tvTagline = findViewById(R.id.tvTagline);
        logo = findViewById(R.id.imgLogo);

        Animation animation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.scale);

        logo.startAnimation(animation);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i = new Intent(SplashScreen.this, OrderSuccessActivity.class);
                startActivity(i);
                finish();
            }
        }, 5000);

    }
}
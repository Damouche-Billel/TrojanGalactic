package com.billeldamouche.trojangalactic;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.billeldamouche.trojangalactic.audio.BackgroundMusicManager;

public class MainActivity extends AppCompatActivity {

    private BackgroundMusicManager musicManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Explicitly hide Action Bar if it exists
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Enable fullscreen and hide system UI for immersive experience
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        // Hide navigation and status bars for true fullscreen
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize background music
        musicManager = BackgroundMusicManager.getInstance();
        musicManager.startBackgroundMusic(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Resume background music when app comes to foreground
        if (musicManager != null) {
            musicManager.resumeBackgroundMusic();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pause background music when app goes to background
        if (musicManager != null) {
            musicManager.pauseBackgroundMusic();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up music resources when app is destroyed
        if (musicManager != null) {
            musicManager.stopBackgroundMusic();
        }
    }
}
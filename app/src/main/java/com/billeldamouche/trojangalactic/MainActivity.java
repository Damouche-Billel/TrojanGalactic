package com.billeldamouche.trojangalactic;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.billeldamouche.trojangalactic.audio.BackgroundMusicManager;

/**
 * MainActivity serves as the entry point for the application.
 * It manages the fullscreen UI and background music playback.
 */
public class MainActivity extends AppCompatActivity {

    private BackgroundMusicManager musicManager;

    // Implementation of Activity lifecycle methods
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

    // Resume background music when app comes to foreground
    @Override
    protected void onResume() {
        super.onResume();
        if (musicManager != null) {
            musicManager.resumeBackgroundMusic();
        }
    }

    // Pause background music when app goes to background
    @Override
    protected void onPause() {
        super.onPause();
        if (musicManager != null) {
            musicManager.pauseBackgroundMusic();
        }
    }

    // Clean up music resources when app is destroyed
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (musicManager != null) {
            musicManager.stopBackgroundMusic();
        }
    }
}
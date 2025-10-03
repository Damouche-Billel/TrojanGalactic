package com.billeldamouche.trojangalactic.audio;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import com.billeldamouche.trojangalactic.R;

public class BackgroundMusicManager {
    private static BackgroundMusicManager instance;
    private MediaPlayer mediaPlayer;
    private boolean isMusicEnabled = true;
    private float volume = 0.6f;
    private Context applicationContext;
    private boolean isEmulator = false;

    // Private constructor for singleton
    private BackgroundMusicManager() {
        detectEmulator();
    }

    // Detect if running on an emulator
    private void detectEmulator() {
        isEmulator = Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || "google_sdk".equals(Build.PRODUCT);
    }

    // Singleton instance retrieval
    public static BackgroundMusicManager getInstance() {
        if (instance == null) {
            instance = new BackgroundMusicManager();
        }
        return instance;
    }

    // Start or resume background music
    public void startBackgroundMusic(Context context) {
        if (!isMusicEnabled) return;

        try {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(context.getApplicationContext(), R.raw.background_loop);

                if (mediaPlayer != null) {
                    if (isEmulator) {
                        mediaPlayer.setVolume(0.2f, 0.2f);

                        try {
                            AudioManager audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
                            if (audioManager != null) {
                                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC,
                                        audioManager.getStreamVolume(AudioManager.STREAM_MUSIC) / 2, 0);
                            }
                        } catch (Exception e) {
                            // Ignored
                        }
                    } else {
                        mediaPlayer.setVolume(volume, volume);
                    }

                    mediaPlayer.setLooping(true);
                    mediaPlayer.start();
                }
            } else if (!mediaPlayer.isPlaying() && isMusicEnabled) {
                mediaPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Try to recreate if there's an error
            stopBackgroundMusic();
            try {
                mediaPlayer = MediaPlayer.create(context.getApplicationContext(), R.raw.background_loop);
                if (mediaPlayer != null) {
                    if (isEmulator) {
                        mediaPlayer.setVolume(0.2f, 0.2f);
                    } else {
                        mediaPlayer.setVolume(volume, volume);
                    }
                    mediaPlayer.setLooping(true);
                    mediaPlayer.start();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    // Pause background music
    public void pauseBackgroundMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    // Resume background music
    public void resumeBackgroundMusic() {
        if (mediaPlayer != null && isMusicEnabled) {
            try {
                mediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Stop and release background music
    public void stopBackgroundMusic() {
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                mediaPlayer = null;
            }
        }
    }

    // Enable or disable music
    public void setMusicEnabled(boolean enabled) {
        this.isMusicEnabled = enabled;
        if (!enabled) {
            pauseBackgroundMusic();
        } else {
            resumeBackgroundMusic();
        }
    }

    // Set volume with clamping
    public void setVolume(float volume) {
        // Clamp volume
        if (isEmulator) {
            this.volume = Math.max(0.0f, Math.min(0.3f, volume));
        } else {
            this.volume = Math.max(0.0f, Math.min(0.8f, volume));
        }

        if (mediaPlayer != null) {
            mediaPlayer.setVolume(this.volume, this.volume);
        }
    }

    // Get current volume
    public boolean isMusicEnabled() {
        return isMusicEnabled;
    }

    // Check if music is playing
    public boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    // Check if running on an emulator
    public boolean isRunningOnEmulator() {
        return isEmulator;
    }
}

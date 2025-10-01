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
    private float volume = 0.6f; // Increased to 60% for better audibility
    private Context applicationContext;
    private boolean isEmulator = false;

    private BackgroundMusicManager() {
        // Private constructor for singleton
        detectEmulator();
    }

    private void detectEmulator() {
        isEmulator = Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || "google_sdk".equals(Build.PRODUCT);
    }

    public static BackgroundMusicManager getInstance() {
        if (instance == null) {
            instance = new BackgroundMusicManager();
        }
        return instance;
    }

    public void startBackgroundMusic(Context context) {
        if (!isMusicEnabled) return;

        try {
            if (mediaPlayer == null) {
                // Use simpler MediaPlayer.create method for reliability
                mediaPlayer = MediaPlayer.create(context.getApplicationContext(), R.raw.background_loop);

                if (mediaPlayer != null) {
                    // Apply emulator-specific optimizations
                    if (isEmulator) {
                        // Reduce volume significantly for emulators to minimize static
                        mediaPlayer.setVolume(0.2f, 0.2f);

                        // Try to set audio session for better emulator handling
                        try {
                            AudioManager audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
                            if (audioManager != null) {
                                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC,
                                        audioManager.getStreamVolume(AudioManager.STREAM_MUSIC) / 2, 0);
                            }
                        } catch (Exception e) {
                            // Ignore audio manager errors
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

    public void pauseBackgroundMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    public void resumeBackgroundMusic() {
        if (mediaPlayer != null && isMusicEnabled) {
            try {
                mediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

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

    public void setMusicEnabled(boolean enabled) {
        this.isMusicEnabled = enabled;
        if (!enabled) {
            pauseBackgroundMusic();
        } else {
            resumeBackgroundMusic();
        }
    }

    public void setVolume(float volume) {
        // Clamp volume and apply emulator-specific limits
        if (isEmulator) {
            this.volume = Math.max(0.0f, Math.min(0.3f, volume)); // Max 30% for emulators
        } else {
            this.volume = Math.max(0.0f, Math.min(0.8f, volume)); // Max 80% for real devices
        }

        if (mediaPlayer != null) {
            mediaPlayer.setVolume(this.volume, this.volume);
        }
    }

    public boolean isMusicEnabled() {
        return isMusicEnabled;
    }

    public boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public boolean isRunningOnEmulator() {
        return isEmulator;
    }
}

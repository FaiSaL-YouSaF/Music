package com.faisalyousaf777.music.player;


import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class MusicPlayerManager {

    private static MusicPlayerManager instance;
    private MediaPlayer mediaPlayer;
    private boolean isPrepared = false;

    private final MutableLiveData<Boolean> isPlaying = new MutableLiveData<>(false);
    private final MutableLiveData<Integer> progress = new MutableLiveData<>(0);
    private final MutableLiveData<Integer> duration = new MutableLiveData<>(0);

    private MusicPlayerManager() {
    }

    public static synchronized MusicPlayerManager getInstance() {
        if (instance == null) {
            instance = new MusicPlayerManager();
        }
        return instance;
    }

    public void playSong(Context context, Uri uri) {
        release();

        mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(context, uri);
            mediaPlayer.prepareAsync();
        } catch (IOException ex) {
            Log.e("PlaySong", "playSong: error playing the song ", ex);
        }

        mediaPlayer.setOnPreparedListener(mp -> {
            isPrepared = true;
            duration.postValue(mediaPlayer.getDuration());
            mediaPlayer.start();
            isPlaying.postValue(true);
        });

        mediaPlayer.setOnCompletionListener(mp -> {
            isPlaying.postValue(false);
            progress.postValue(0);
        });
    }

    public void play() {
        if (isPrepared && mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
            isPlaying.postValue(true);
        }
    }

    public void pause() {
        if (isPrepared && mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPlaying.postValue(false);
        }
    }

    public void seekTo(int position) {
        if (isPrepared && mediaPlayer != null) {
            mediaPlayer.seekTo(position);
        }
    }

    public void updateProgress() {
        if (isPrepared && mediaPlayer != null && mediaPlayer.isPlaying()) {
            progress.postValue(mediaPlayer.getCurrentPosition());
        }
    }

    public LiveData<Boolean> isPlaying() {
        return isPlaying;
    }

    public LiveData<Integer> progress() {
        return progress;
    }

    public LiveData<Integer> duration() {
        return duration;
    }

    public void release() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
            isPrepared = false;
        }
    }

    public static String formatTime(int millis) {
        return String.format(Locale.US, "%02d:%02d",
                TimeUnit.MILLISECONDS.toMinutes(millis),
                TimeUnit.MILLISECONDS.toSeconds(millis) % 60);
    }
}


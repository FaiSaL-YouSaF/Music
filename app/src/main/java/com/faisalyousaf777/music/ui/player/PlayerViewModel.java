package com.faisalyousaf777.music.ui.player;

import android.app.Application;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.faisalyousaf777.music.player.MusicPlayerManager;

public class PlayerViewModel extends AndroidViewModel {

    private final MusicPlayerManager musicPlayerManager;

    public PlayerViewModel(@NonNull Application application) {
        super(application);
        musicPlayerManager = MusicPlayerManager.getInstance();
    }

    public void playSong(Uri uri) {
        musicPlayerManager.playSong(getApplication(), uri);
    }

    public void play() {
        musicPlayerManager.play();
    }

    public void pause() {
        musicPlayerManager.pause();
    }

    public void seekTo(int position) {
        musicPlayerManager.seekTo(position);
    }

    public void updateProgress() {
        musicPlayerManager.updateProgress();
    }

    public LiveData<Boolean> isPlaying() {
        return musicPlayerManager.isPlaying();
    }

    public LiveData<Integer> getProgress() {
        return musicPlayerManager.progress();
    }

    public LiveData<Integer> getDuration() {
        return musicPlayerManager.duration();
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        musicPlayerManager.release();
    }
}

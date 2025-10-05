package com.faisalyousaf777.music.ui.songs;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.faisalyousaf777.music.data.local.entity.Song;
import com.faisalyousaf777.music.data.repository.SongRepository;

import java.util.List;

public class SongsViewModel extends AndroidViewModel {

    private final SongRepository repository;
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public SongsViewModel(@NonNull Application application) {
        super(application);
        repository = new SongRepository(application);
    }

    public LiveData<List<Song>> getAllSongs() {
        return repository.getAllSongs();
    }

    public LiveData<Song> getSongById(long songId) {
        return repository.getSongById(songId);
    }

    public int getCount() {
        return repository.getCount();
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
}

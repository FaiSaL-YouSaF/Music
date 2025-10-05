package com.faisalyousaf777.music.data.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;

import com.faisalyousaf777.music.data.local.dao.SongDao;
import com.faisalyousaf777.music.data.local.db.AppDatabase;
import com.faisalyousaf777.music.data.local.entity.Song;
import com.faisalyousaf777.music.data.mediastore.MediaStoreHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SongRepository {

    private final SongDao songDao;
    private final ExecutorService executorService;

    public SongRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        songDao = db.songDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Song>> getAllSongs() {
        return songDao.getAllSongs();
    }

    public LiveData<Song> getSongById(long songId) {
        return songDao.getSongById(songId);
    }

    public void insertAll(List<Song> songs) {
        executorService.execute(() -> {
            List<Long> insertedSongIds = songDao.insertAll(songs);
            Log.d("InsertSongs", "insertAll: Inserted song IDs: " + insertedSongIds);
        });
    }

    public void deleteAll() {
        executorService.execute(() -> {
            int deletedCount = songDao.deleteAll();
            Log.d("DeleteSongs", "deleteAll: Deleted " + deletedCount + " songs");
        });
    }

    public LiveData<List<Song>> searchSongs(String query) {
        String searchQuery = "%" + query + "%";
        return songDao.searchSongs(searchQuery);
    }

    public void deleteById(long songId) {
        executorService.execute(() -> {
            int numberOfRowsDeleted = songDao.deleteById(songId);
            Log.d("DeleteSong", "deleteById: Deleted: " + numberOfRowsDeleted);
        });
    }

    public int getCount() {
        return songDao.getCount();
    }


    public void scanMedia(Context context, ScanCallback scanCallback) {
        executorService.execute(() -> {
            List<Song> scannedSongs = MediaStoreHelper.scanMediaFromLocalStorage(context);

            List<Song> dbSongs = songDao.getAllSongsList();

            Map<Long, Song> dbSongMap = new HashMap<>();
            for (Song dbSong : dbSongs) {
                dbSongMap.put(dbSong.getMediaStoreId(), dbSong);
            }

            List<Song> newSongs = new ArrayList<>();
            List<Song> updatedSongs = new ArrayList<>();

            for (Song scannedSong : scannedSongs) {
                Song song = dbSongMap.get(scannedSong.getMediaStoreId());
                if (song == null) {
                    newSongs.add(scannedSong);
                } else if (!song.equals(scannedSong)) {
                    updatedSongs.add(scannedSong);
                }
                dbSongMap.remove(scannedSong.getMediaStoreId());    // Remove compared songs
            }

            List<Long> deletedSongIds = new ArrayList<>(dbSongMap.keySet());

            // Update database efficiently
            if (!newSongs.isEmpty()) songDao.insertAll(newSongs);
            if (!updatedSongs.isEmpty()) songDao.updateAll(updatedSongs);
            if (!deletedSongIds.isEmpty()) songDao.deleteAllByIds(deletedSongIds);

            if (scanCallback != null) {
                scanCallback.onScanCompleted(scannedSongs.size(), dbSongs.size(), newSongs.size(), updatedSongs.size(), deletedSongIds.size());
            }
        });
    }

    public interface ScanCallback {
        void onScanCompleted(int scannedCount, int dbCount, int newCount, int updatedCount, int deletedCount);
    }

}

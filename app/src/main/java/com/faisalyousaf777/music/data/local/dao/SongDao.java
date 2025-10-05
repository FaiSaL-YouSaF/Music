package com.faisalyousaf777.music.data.local.dao;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.faisalyousaf777.music.data.local.entity.Song;

import java.util.List;

@Dao
public interface SongDao {

    @Query("SELECT * FROM songs_table ORDER BY title ASC")
    LiveData<List<Song>> getAllSongs();

    @Query("SELECT * FROM songs_table ORDER BY title ASC")
    List<Song> getAllSongsList();

    @Query("SELECT * FROM songs_table WHERE mediaStoreId = :mediaStoreId")
    LiveData<Song> getSongById(long mediaStoreId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Song song);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    List<Long> insertAll(List<Song> songs);

    @Update
    int updateAll(List<Song> songs);

    @Query("DELETE FROM songs_table WHERE mediaStoreId = :mediaStoreId")
    int deleteById(long mediaStoreId);

    @Query("DELETE FROM songs_table WHERE mediaStoreId IN (:mediaStoreIds)")
    int deleteAllByIds(List<Long> mediaStoreIds);

    @Query("DELETE FROM songs_table")
    int deleteAll();

    @Query("SELECT COUNT(*) FROM songs_table")
    int getCount();

    @Query("SELECT * FROM songs_table WHERE title LIKE :search OR artist LIKE :search ORDER BY title ASC")
    LiveData<List<Song>> searchSongs(String search);

}
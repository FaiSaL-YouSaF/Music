package com.faisalyousaf777.music.data.local.db;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.faisalyousaf777.music.data.local.dao.SongDao;
import com.faisalyousaf777.music.data.local.entity.Song;
import com.faisalyousaf777.music.data.mediastore.MediaStoreHelper;

import java.util.concurrent.Executors;

@Database(entities = {Song.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public static final String DATABASE_NAME = "music_db";
    private static volatile AppDatabase INSTANCE;

    public abstract SongDao songDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context, AppDatabase.class, DATABASE_NAME)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}

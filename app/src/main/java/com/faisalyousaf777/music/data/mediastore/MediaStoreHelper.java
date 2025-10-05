package com.faisalyousaf777.music.data.mediastore;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;

import com.faisalyousaf777.music.data.local.entity.Song;

import java.util.ArrayList;
import java.util.List;

public class MediaStoreHelper {
    public static List<Song> scanMediaFromLocalStorage(Context context) {
        List<Song> songs = new ArrayList<>();

        String[] projection = {
                MediaStore.Audio.Media._ID,
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.ALBUM,
                MediaStore.Audio.Media.DURATION,
                MediaStore.Audio.Media.SIZE,
                MediaStore.Audio.Media.MIME_TYPE,
                MediaStore.Audio.Media.CD_TRACK_NUMBER,
                MediaStore.Audio.Media.DISC_NUMBER,
                MediaStore.Audio.Media.YEAR,
                MediaStore.Audio.Media.ALBUM_ARTIST,
                MediaStore.Audio.Media.RELATIVE_PATH,
                MediaStore.Audio.Media.DATE_ADDED,
                MediaStore.Audio.Media.DATE_MODIFIED
        };

        String selection = MediaStore.Audio.Media.DURATION + " > ?";
        String[] selectionArgs = new String[]{"30000"}; // 30 seconds
        String sortOrder = MediaStore.Audio.Media.DISPLAY_NAME + " ASC";

        try (Cursor cursor = context.getContentResolver().query(
                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                projection,
                selection,
                selectionArgs,
                sortOrder
        )) {
            if (cursor != null && cursor.moveToFirst()) {
                int indexIdColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID);
                int indexTitleColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE);
                int indexArtistColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST);
                int indexAlbumColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM);
                int indexDurationColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION);
                int indexSizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.SIZE);
                int indexMimeTypeColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.MIME_TYPE);
                int indexTrackNumberColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.CD_TRACK_NUMBER);
                int indexDiscNumberColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DISC_NUMBER);
                int indexYearColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.YEAR);
                int indexAlbumArtistColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM_ARTIST);
                int indexRelativePathColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.RELATIVE_PATH);
                int indexDateAddedColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATE_ADDED);
                int indexDateModifiedColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATE_MODIFIED);

                try {
                    do {
                        long mediaStoreId = cursor.getLong(indexIdColumn);
                        String title = cursor.getString(indexTitleColumn);
                        String artist = cursor.getString(indexArtistColumn);
                        String album = cursor.getString(indexAlbumColumn);
                        long duration = cursor.getLong(indexDurationColumn);
                        long size = cursor.getLong(indexSizeColumn);
                        String mimeType = cursor.getString(indexMimeTypeColumn);
                        int trackNumber = cursor.getInt(indexTrackNumberColumn);
                        int discNumber = cursor.getInt(indexDiscNumberColumn);
                        int year = cursor.getInt(indexYearColumn);
                        String albumArtist = cursor.getString(indexAlbumArtistColumn);
                        String relativePath = cursor.getString(indexRelativePathColumn);
                        long dateAdded = cursor.getLong(indexDateAddedColumn);
                        long dateModified = cursor.getLong(indexDateModifiedColumn);
                        String contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI + "/" + mediaStoreId;

                        songs.add(new Song(
                                mediaStoreId,
                                contentUri,
                                title != null ? title : "Unknown",
                                artist != null ? artist : "Unknown",
                                album != null ? album : "Unknown",
                                "Unknown",
                                duration,
                                size,
                                mimeType != null ? mimeType : "audio/mpeg",
                                trackNumber,
                                discNumber,
                                year,
                                albumArtist,
                                relativePath,
                                dateAdded,
                                dateModified
                        ));
                    } while (cursor.moveToNext());
                } catch (Exception ex) {
                    Log.e("MediaStoreHelper", "scanMediaFromLocalStorage: Error reading from cursor", ex);
                }
            }
        }
        Log.d("SongCount", "scanMediaFromLocalStorage: Total songs fetched from local storage: " + songs.size());
        return songs;
    }
}

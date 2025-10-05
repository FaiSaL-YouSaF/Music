package com.faisalyousaf777.music.data.local.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Objects;

@Entity(tableName = "songs_table")
public class Song {

    @PrimaryKey
    private long mediaStoreId;
    private String contentUri;
    @NonNull
    private String title;
    private String artist;
    private String album;
    private String genre;

    private long duration; // duration in milliseconds
    private long size; // size in bytes
    private String mimeType;
    private int trackNumber;
    private int discNumber;
    private int year;

    private String albumArtUri;

    private String filePath;
    private long dateAdded; // timestamp
    private long dateModified; // timestamp

    // --- Constructor ---
    public Song(long mediaStoreId, String contentUri, @NonNull String title, String artist,
                String album, String genre, long duration, long size, String mimeType,
                int trackNumber, int discNumber, int year, String albumArtUri, String filePath,
                long dateAdded, long dateModified) {
        this.mediaStoreId = mediaStoreId;
        this.contentUri = contentUri;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.genre = genre;
        this.duration = duration;
        this.size = size;
        this.mimeType = mimeType;
        this.trackNumber = trackNumber;
        this.discNumber = discNumber;
        this.year = year;
        this.albumArtUri = albumArtUri;
        this.filePath = filePath;
        this.dateAdded = dateAdded;
        this.dateModified = dateModified;
    }

    public long getMediaStoreId() {
        return mediaStoreId;
    }

    public void setMediaStoreId(long mediaStoreId) {
        this.mediaStoreId = mediaStoreId;
    }

    public String getContentUri() {
        return contentUri;
    }

    public void setContentUri(String contentUri) {
        this.contentUri = contentUri;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    public void setTrackNumber(int trackNumber) {
        this.trackNumber = trackNumber;
    }

    public int getDiscNumber() {
        return discNumber;
    }

    public void setDiscNumber(int discNumber) {
        this.discNumber = discNumber;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getAlbumArtUri() {
        return albumArtUri;
    }

    public void setAlbumArtUri(String albumArtUri) {
        this.albumArtUri = albumArtUri;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public long getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(long dateAdded) {
        this.dateAdded = dateAdded;
    }

    public long getDateModified() {
        return dateModified;
    }

    public void setDateModified(long dateModified) {
        this.dateModified = dateModified;
    }


    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Song song)) return false;
        return mediaStoreId == song.mediaStoreId &&
                duration == song.duration &&
                size == song.size &&
                trackNumber == song.trackNumber &&
                discNumber == song.discNumber &&
                year == song.year &&
                dateAdded == song.dateAdded &&
                dateModified == song.dateModified &&
                Objects.equals(contentUri, song.contentUri) &&
                Objects.equals(title, song.title) &&
                Objects.equals(artist, song.artist) &&
                Objects.equals(album, song.album) &&
                Objects.equals(genre, song.genre) &&
                Objects.equals(mimeType, song.mimeType) &&
                Objects.equals(albumArtUri, song.albumArtUri) &&
                Objects.equals(filePath, song.filePath);

    }

    @Override
    public int hashCode() {
        return Objects.hash(mediaStoreId, contentUri, title, artist, album, genre, duration,
                size, mimeType, trackNumber, discNumber, year, albumArtUri, filePath,
                dateAdded, dateModified);
    }

    @NonNull
    @Override
    public String toString() {
        return "Song{" +
                "mediaStoreId=" + mediaStoreId +
                ", contentUri='" + contentUri + '\'' +
                ", title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", album='" + album + '\'' +
                ", genre='" + genre + '\'' +
                ", duration=" + duration +
                ", size=" + size +
                ", mimeType='" + mimeType + '\'' +
                ", trackNumber=" + trackNumber +
                ", discNumber=" + discNumber +
                ", year=" + year +
                ", albumArtUri='" + albumArtUri + '\'' +
                ", filePath='" + filePath + '\'' +
                ", dateAdded=" + dateAdded +
                ", dateModified=" + dateModified +
                '}';
    }
}

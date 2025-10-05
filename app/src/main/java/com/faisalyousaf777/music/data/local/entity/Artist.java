package com.faisalyousaf777.music.data.local.entity;

import androidx.room.Entity;

@Entity(tableName = "artists_table")
public class Artist {

    public long id;
    public String name;
    public int numberOfAlbums;
    public int numberOfTracks;
    public String image;
    public String sortName;

    public Artist(long id, String name, int numberOfAlbums, int numberOfTracks, String image, String sortName) {
        this.id = id;
        this.name = name;
        this.numberOfAlbums = numberOfAlbums;
        this.numberOfTracks = numberOfTracks;
        this.image = image;
        this.sortName = sortName;
    }

}

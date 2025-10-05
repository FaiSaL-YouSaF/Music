package com.faisalyousaf777.music.ui.songs;

import static com.faisalyousaf777.music.player.MusicPlayerManager.formatTime;
import static com.faisalyousaf777.music.ui.player.NowPlayingActivity.KEY_SONG_ID;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.faisalyousaf777.music.R;
import com.faisalyousaf777.music.data.local.entity.Song;
import com.faisalyousaf777.music.ui.player.NowPlayingActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SongsAdapter extends RecyclerView.Adapter<SongsAdapter.SongViewHolder> {

    private List<Song> songs = new ArrayList<>();

    public SongsAdapter() {
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SongsAdapter.SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_song, parent, false);
        return new SongViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull SongsAdapter.SongViewHolder holder, int position) {
        Song song = songs.get(position);
        holder.tvTitle.setText(song.getTitle());
        holder.tvArtist.setText(song.getArtist());
        holder.tvSize.setText(String.format(Locale.US, "%.2f MB", song.getSize() / (1024.0 * 1024.0)));
        holder.tvDuration.setText(formatTime((int) song.getDuration()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), NowPlayingActivity.class);
            intent.putExtra(KEY_SONG_ID, song.getMediaStoreId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return songs.size();
    }

    static class SongViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvArtist, tvDuration, tvSize;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_song_title);
            tvArtist = itemView.findViewById(R.id.tv_song_artist);
            tvDuration = itemView.findViewById(R.id.tv_total_duration);
            tvSize = itemView.findViewById(R.id.tv_song_size);
        }
    }
}

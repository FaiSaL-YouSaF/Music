package com.faisalyousaf777.music.ui.player;

import static com.faisalyousaf777.music.player.MusicPlayerManager.formatTime;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.faisalyousaf777.music.R;
import com.faisalyousaf777.music.ui.songs.SongsViewModel;
import com.faisalyousaf777.music.utils.CircularSeekBar;
import com.google.android.material.button.MaterialButton;

public class NowPlayingActivity extends AppCompatActivity {

    public static final String KEY_SONG_ID = "song_id";
    private CircularSeekBar circularSeekBar;
    private TextView tvTitle, tvCurrentDuration, tvTotalDuration;
    private ImageView ivAlbumArt;
    private MaterialButton btnPlayPause, btnNext, btnPrevious, btnSeekForward, btnSeekBackward, btnDelete, btnFavorite, btnShare;
    private PlayerViewModel playerViewModel;
    private final Handler handler = new Handler();
    private boolean isPlayingFlag = false;
    private final Runnable progressRunnable = new Runnable() {
        @Override
        public void run() {
            playerViewModel.updateProgress();
            handler.postDelayed(this, 1000);
        }
    };

    @SuppressWarnings("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_now_playing);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.now_playing_main_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Initialize UI components
        tvTitle = findViewById(R.id.tv_song_title);
        circularSeekBar = findViewById(R.id.seek_bar_music_progress);
        tvCurrentDuration = findViewById(R.id.tv_current_duration);
        tvTotalDuration = findViewById(R.id.tv_total_duration);
        ivAlbumArt = findViewById(R.id.iv_album_art);
        btnPlayPause = findViewById(R.id.btn_play_pause);
        btnNext = findViewById(R.id.btn_next);
        btnPrevious = findViewById(R.id.btn_previous);
        btnSeekForward = findViewById(R.id.btn_forward_5s);
        btnSeekBackward = findViewById(R.id.btn_rewind_5s);
        btnDelete = findViewById(R.id.btn_delete);
        btnFavorite = findViewById(R.id.btn_favorite);
        btnShare = findViewById(R.id.btn_share);

        tvTitle.setSelected(true); // Enable marquee effect

        SongsViewModel songsViewModel = new ViewModelProvider(this).get(SongsViewModel.class);
        playerViewModel = new ViewModelProvider(this).get(PlayerViewModel.class);

        long songId = getIntent().getLongExtra(KEY_SONG_ID, -1);

        if (songId != -1) {
            songsViewModel.getSongById(songId).observe(this, song -> {
                if (song != null) {
                    tvTitle.setText(song.getTitle());
                    playerViewModel.playSong(Uri.parse(song.getContentUri()));
                }
            });
        }

        circularSeekBar.setOnCircularSeekBarChangeListener((seekbar, progress, fromUser) -> {
            if (fromUser) {
                playerViewModel.seekTo(progress);
            }
        });
        observeViewModel();
        setupButtonListeners();
    }

    private void observeViewModel() {
        playerViewModel.isPlaying().observe(this, isPlaying -> {
            isPlayingFlag = isPlaying;
            if (isPlaying) {
                btnPlayPause.setIconResource(R.drawable.pause_24dp);
                handler.post(progressRunnable);
            } else {
                btnPlayPause.setIconResource(R.drawable.play_arrow_24dp);
                handler.removeCallbacks(progressRunnable);
            }
        });

        playerViewModel.getProgress().observe(this, progress -> {
            circularSeekBar.setProgress(progress);
            tvCurrentDuration.setText(formatTime(progress));
        });

        playerViewModel.getDuration().observe(this, duration -> {
            circularSeekBar.setMax(duration);
            tvTotalDuration.setText(formatTime(duration));
        });
    }

    private void setupButtonListeners() {
        btnPlayPause.setOnClickListener(v -> {
            if (isPlayingFlag) {
                playerViewModel.pause();
                btnPlayPause.setIconResource(R.drawable.play_arrow_24dp);
            } else {
                playerViewModel.play();
                btnPlayPause.setIconResource(R.drawable.pause_24dp);
            }
        });

        btnNext.setOnClickListener(v -> {
            // Handle next track action
        });

        btnPrevious.setOnClickListener(v -> {
            // Handle previous track action
        });

        btnSeekForward.setOnClickListener(v -> playerViewModel.seekTo(circularSeekBar.getProgress() + 5000));

        btnSeekBackward.setOnClickListener(v -> playerViewModel.seekTo(circularSeekBar.getProgress() - 5000));

        btnDelete.setOnClickListener(v ->

        {
            // Handle delete action
        });

        btnFavorite.setOnClickListener(v ->

        {
            // Handle favorite action
        });

        btnShare.setOnClickListener(v ->

        {
            // Handle share action
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(progressRunnable);
    }
}
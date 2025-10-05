package com.faisalyousaf777.music.ui.main;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.faisalyousaf777.music.R;
import com.faisalyousaf777.music.data.repository.SongRepository;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private SongRepository songRepository;
    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    scanMedia();
                } else {
                    Log.w("Permission", "READ_EXTERNAL_STORAGE permission denied.");
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Initialize views
        TabLayout tabLayout = findViewById(R.id.tab_layout_main);
        ViewPager2 viewPager2 = findViewById(R.id.view_pager_content);

        songRepository = new SongRepository(this);

        checkPermissionAndScanMedia();

        MainPagerAdapter pagerAdapter = new MainPagerAdapter(this);
        viewPager2.setAdapter(pagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager2, (tab, position) -> {
            switch (position) {
                case 0 -> tab.setText(R.string.tab_title_songs);
                case 1 -> tab.setText(R.string.tab_title_playlists);
                case 2 -> tab.setText(R.string.tab_title_folders);
                case 3 -> tab.setText(R.string.tab_title_albums);
                case 4 -> tab.setText(R.string.tab_title_artists);
            }
        }).attach();
    }

    public void checkPermissionAndScanMedia() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                scanMedia();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.READ_MEDIA_AUDIO);
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                scanMedia();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE);
            }
        }
    }

    public void scanMedia() {
        songRepository.scanMedia(this, (scannedCount, dbCount, insertedCount, updatedCount, deletedCount) ->
                Log.d("DB_Sync", "Scanned: " + scannedCount +
                        "\nIn DB: " + dbCount +
                        "\nInserted: " + insertedCount +
                        "\nUpdated: " + updatedCount +
                        "\nDeleted: " + deletedCount)
        );
    }
}
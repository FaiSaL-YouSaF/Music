package com.faisalyousaf777.music.ui.main;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.faisalyousaf777.music.ui.albums.AlbumsFragment;
import com.faisalyousaf777.music.ui.artists.ArtistsFragment;
import com.faisalyousaf777.music.ui.folders.FoldersFragment;
import com.faisalyousaf777.music.ui.playlists.PlaylistsFragment;
import com.faisalyousaf777.music.ui.songs.SongsFragment;

public class MainPagerAdapter extends FragmentStateAdapter {

    public static final int NUMBER_OF_TABS = 5;

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return switch (position) {
            case 0 -> SongsFragment.newInstance();
            case 1 -> PlaylistsFragment.newInstance();
            case 2 -> FoldersFragment.newInstance();
            case 3 -> AlbumsFragment.newInstance();
            case 4 -> ArtistsFragment.newInstance();
            default -> new Fragment();      // or create a custom "ErrorFragment"
        };
    }

    @Override
    public int getItemCount() {
        return NUMBER_OF_TABS;
    }
}

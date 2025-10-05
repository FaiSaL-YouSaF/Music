package com.faisalyousaf777.music.ui.songs;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.faisalyousaf777.music.R;


public class SongsFragment extends Fragment {

    public SongsFragment() {
        // Required empty public constructor
    }

    public static SongsFragment newInstance() {
        SongsFragment fragment = new SongsFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_songs, container, false);
        // Initialize RecyclerView and load songs here
        RecyclerView rvSongs = view.findViewById(R.id.rv_songs);
        rvSongs.setLayoutManager(new LinearLayoutManager(getContext()));
        SongsAdapter songsAdapter = new SongsAdapter();
        rvSongs.setAdapter(songsAdapter);

        SongsViewModel viewModel = new ViewModelProvider(this).get(SongsViewModel.class);
        viewModel.getAllSongs().observe(getViewLifecycleOwner(), songs -> {
            Log.d("SongCount", "onCreateView: Total songs in database: " + songs.size());
            songsAdapter.setSongs(songs);
        });

        return view;
    }
}
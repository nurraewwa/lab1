package com.example.lab1povt;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PlayerFragment extends Fragment {

    // Поля класса
    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;
    private int[] tracks = {R.raw.lake_sound, R.raw.nature_sound}; // два трека
    private int currentTrack = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_player, container, false);

        Button btnPlay = view.findViewById(R.id.btnPlay);
        Button btnNextTrack = view.findViewById(R.id.btnNextTrack);


        mediaPlayer = MediaPlayer.create(getContext(), tracks[currentTrack]);


        btnPlay.setOnClickListener(v -> {
            if (isPlaying) {
                mediaPlayer.pause();
                mediaPlayer.seekTo(0);
                btnPlay.setText("▶ Воспроизвести");
            } else {
                mediaPlayer.start();
                btnPlay.setText("■ Остановить");
            }
            isPlaying = !isPlaying;
        });


        btnNextTrack.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();

            currentTrack = (currentTrack + 1) % tracks.length; // переключаем на следующий трек
            mediaPlayer = MediaPlayer.create(getContext(), tracks[currentTrack]);
            isPlaying = false;
            btnPlay.setText("▶ Воспроизвести");
        });

        return view;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}

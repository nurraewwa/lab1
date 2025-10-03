package com.example.lab1povt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class GalleryFragment extends Fragment {

    private int[] images = {R.drawable.lake1, R.drawable.lake2, R.drawable.lake3};
    private int index = 0;
    private ImageView imageView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        imageView = view.findViewById(R.id.imageView);
        Button btnPrev = view.findViewById(R.id.btnPrev);
        Button btnNext = view.findViewById(R.id.btnNext);
        Button btnRandom = view.findViewById(R.id.btnRandom); // <- добавили кнопку

        imageView.setImageResource(images[index]);

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            imageView.setImageResource(images[index]);
        });

        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            imageView.setImageResource(images[index]);
        });


        btnRandom.setOnClickListener(v -> {
            index = (int)(Math.random() * images.length);
            imageView.setImageResource(images[index]);
        });

        return view;
    }
}

package com.example.retrofitphotos.ui;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.retrofitphotos.R;
import com.example.retrofitphotos.model.Photo;
import com.example.retrofitphotos.repository.PhotoRepository;
import com.example.retrofitphotos.utils.SwipeGestureListener;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ImageView photoView;
    private ImageButton btnLeft, btnRight;

    private List<Photo> photos = new ArrayList<>();

    private int currentIndex = 10;

    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        photoView = findViewById(R.id.photoView);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);

        PhotoRepository repository = new PhotoRepository();

        repository.getPhotos(new Callback<List<Photo>>() {

            @Override
            public void onResponse(Call<List<Photo>> call, Response<List<Photo>> response) {

                photos = response.body();

                showPhoto();
            }

            @Override
            public void onFailure(Call<List<Photo>> call, Throwable t) {

            }
        });

        btnLeft.setOnClickListener(v -> previousPhoto());
        btnRight.setOnClickListener(v -> nextPhoto());

        gestureDetector = new GestureDetector(this,
                new SwipeGestureListener(
                        () -> nextPhoto(),
                        () -> previousPhoto()
                ));

        photoView.setOnTouchListener((v, event) -> gestureDetector.onTouchEvent(event));
    }

    private void showPhoto() {

        if (photos == null || photos.isEmpty()) return;

        Glide.with(this)
                .load(photos.get(currentIndex).getDownload_url())
                .into(photoView);
    }

    private void nextPhoto() {

        if (currentIndex < photos.size() - 1) {
            currentIndex++;
            showPhoto();
        }
    }

    private void previousPhoto() {

        if (currentIndex > 0) {
            currentIndex--;
            showPhoto();
        }
    }
}
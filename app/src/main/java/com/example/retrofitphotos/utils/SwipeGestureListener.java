package com.example.retrofitphotos.utils;

import android.view.GestureDetector;
import android.view.MotionEvent;

public class SwipeGestureListener extends GestureDetector.SimpleOnGestureListener {

    private Runnable onSwipeLeft;
    private Runnable onSwipeRight;

    public SwipeGestureListener(Runnable left, Runnable right) {
        onSwipeLeft = left;
        onSwipeRight = right;
    }

    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {

        float diff = e2.getX() - e1.getX();

        if (diff > 150) {
            onSwipeRight.run();
        } else if (diff < -150) {
            onSwipeLeft.run();
        }

        return true;
    }
}

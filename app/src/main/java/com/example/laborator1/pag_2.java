package com.example.laborator1;

import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class pag_2 extends AppCompatActivity {

    VideoView videoView;
    Button btnFull;
    boolean isFullScreen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pag2);

        videoView = findViewById(R.id.videoView);
        Button btnPlayPause = findViewById(R.id.btnPlayPause);
        btnFull = findViewById(R.id.btnFull);
        Button btnBack = findViewById(R.id.btnBack);

        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video_intro);
        videoView.setVideoURI(uri);
        videoView.start();

        btnPlayPause.setOnClickListener(v -> {
            if (videoView.isPlaying()) videoView.pause();
            else videoView.start();
        });

        btnFull.setOnClickListener(v -> toggleFullscreen());

        btnBack.setOnClickListener(v -> finish());

        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
            enableFullscreen();
        }
    }

    private void toggleFullscreen() {
        if (!isFullScreen) {
            enableFullscreen();
        } else {
            disableFullscreen();
        }
    }

    private void enableFullscreen() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
        isFullScreen = true;
        btnFull.setText("Mini");
    }

    private void disableFullscreen() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE);
        isFullScreen = false;
        btnFull.setText("Full");
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        if (newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            enableFullscreen();
        } else {
            disableFullscreen();
        }
    }
}

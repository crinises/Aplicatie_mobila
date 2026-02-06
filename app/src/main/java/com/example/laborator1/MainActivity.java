package com.example.laborator1;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer catSound, dogSound, miceSound, donkeySound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        catSound = MediaPlayer.create(this, R.raw.cat);
        dogSound = MediaPlayer.create(this, R.raw.dog);
        miceSound = MediaPlayer.create(this, R.raw.mice);
        donkeySound = MediaPlayer.create(this, R.raw.donkey);

        ImageView imgCat = findViewById(R.id.imgCat);
        ImageView imgDog = findViewById(R.id.imgDog);
        ImageView imgMice = findViewById(R.id.imgMice);
        ImageView imgDonkey = findViewById(R.id.imgDonkey);

        Button btnCat = findViewById(R.id.btnCat);
        Button btnDog = findViewById(R.id.btnDog);
        Button btnMice = findViewById(R.id.btnMice);
        Button btnDonkey = findViewById(R.id.btnDonkey);
        Button btnNextPage = findViewById(R.id.btnNextPage);

        setupAnimal(imgCat, btnCat, catSound);
        setupAnimal(imgDog, btnDog, dogSound);
        setupAnimal(imgMice, btnMice, miceSound);
        setupAnimal(imgDonkey, btnDonkey, donkeySound);

        btnNextPage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, pag_2.class);
            startActivity(intent);
        });
    }

    private void setupAnimal(ImageView img, Button btn, MediaPlayer mp) {
        View.OnClickListener listener = v -> {
            if (mp.isPlaying()) {
                mp.pause();
                mp.seekTo(0);
            } else {
                mp.start();
            }
        };
        img.setOnClickListener(listener);
        btn.setOnClickListener(listener);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (catSound != null) catSound.release();
        if (dogSound != null) dogSound.release();
        if (miceSound != null) miceSound.release();
        if (donkeySound != null) donkeySound.release();
    }
}

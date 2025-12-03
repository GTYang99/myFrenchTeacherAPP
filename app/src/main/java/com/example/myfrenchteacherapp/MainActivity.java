package com.example.myfrenchteacherapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button blackBtn, yellowBtn, redBtn, purpleBtn, greenBtn;
    MediaPlayer mediaPlayer; // 宣告為成員變數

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

        MediaPlayer mp = MediaPlayer.create(this, R.raw.black);
        mp.start();

        blackBtn = findViewById(R.id.blackButton);
        yellowBtn = findViewById(R.id.yellowButton);
        redBtn = findViewById(R.id.redButton);
        purpleBtn = findViewById(R.id.purpleButton);
        greenBtn = findViewById(R.id.greenButton);

        redBtn.setOnClickListener(this);
        blackBtn.setOnClickListener(this);
        yellowBtn.setOnClickListener(this);
        purpleBtn.setOnClickListener(this);
        greenBtn.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        // Find the button by ID and play the corresponding sound
        int clickedBtnId = v.getId();

        if (clickedBtnId == R.id.blackButton) {
            playSound(R.raw.black);
        } else if (clickedBtnId == R.id.yellowButton) {
            playSound(R.raw.yellow);
        } else if (clickedBtnId == R.id.redButton) {
            playSound(R.raw.red);
        } else if (clickedBtnId == R.id.purpleButton) {
            playSound(R.raw.purple);
        } else if (clickedBtnId == R.id.greenButton) {
            playSound(R.raw.green);
        }
    }

    public void playSound(int soundId) {
        // 如果之前有在播放，先釋放資源
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        mediaPlayer = MediaPlayer.create(this, soundId);

        // 確保建立成功再播放
        if (mediaPlayer != null) {
            mediaPlayer.start();
            Toast.makeText(this,
                    "Playing sound: " + getResources().getResourceEntryName(soundId),
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this,
                    "Failed to play sound",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
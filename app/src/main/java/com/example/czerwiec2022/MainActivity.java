package com.example.czerwiec2022;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Integer likes;
    Button likeBtn;
    TextView likesCounter;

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

        likes = 0;
        likeBtn = findViewById(R.id.likeBtn);
        likesCounter = findViewById(R.id.likesCounter);
    }

    public void Like(View v) {
        likes++;
        likesCounter.setText(likes.toString() + " polubień");
    }

    public void Unlike(View v) {
        if (likes > 0) {
            likes--;
            likesCounter.setText(likes.toString() + " polubień");
        }
    }
}
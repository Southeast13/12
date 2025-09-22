package com.example.mysimpleapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {
    private boolean isDay = true;
    private ConstraintLayout root;
    private ImageView tree;
    private float treePosX = 0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        root = findViewById(R.id.root_layout);
        tree = findViewById(R.id.tree_view);

        Button toggle = findViewById(R.id.toggle_button);
        Button left = findViewById(R.id.left_button);
        Button right = findViewById(R.id.right_button);

        toggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isDay = !isDay;
                updateBackground();
            }
        });

        left.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                treePosX -= 50f;
                tree.setTranslationX(treePosX);
            }
        });

        right.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                treePosX += 50f;
                tree.setTranslationX(treePosX);
            }
        });

        updateBackground();
    }

    private void updateBackground() {
        if (isDay) {
            root.setBackgroundColor(getResources().getColor(R.color.day_background));
        } else {
            root.setBackgroundColor(getResources().getColor(R.color.night_background));
        }
    }
}

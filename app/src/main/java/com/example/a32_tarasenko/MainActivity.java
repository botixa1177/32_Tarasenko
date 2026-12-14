package com.example.a32_tarasenko;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Button btnApproximation = findViewById(R.id.btnApproximation);
        Button btnShaking = findViewById(R.id.btnShaking);
        Button btnScale = findViewById(R.id.btnScale);
        Button btnCompass = findViewById(R.id.btnCompass);

        btnApproximation.setOnClickListener(v -> startActivity(new Intent(this, ApproximationActivity.class)));
        btnShaking.setOnClickListener(v -> startActivity(new Intent(this, ShakingActivity.class)));
        btnScale.setOnClickListener(v -> startActivity(new Intent(this, ScaleActivity.class)));
        btnCompass.setOnClickListener(v -> startActivity(new Intent(this, CompassActivity.class)));
    }
}

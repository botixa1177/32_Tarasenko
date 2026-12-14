package com.example.a32_tarasenko;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.widget.TextView;
import android.widget.Button;

import java.util.Locale;

public class ShakingActivity extends Activity implements SensorEventListener {
    SensorManager manager;
    Sensor accelerometer;
    TextView valueText, statusText;
    float lastMagnitude = 0;
    long lastShake = 0;
    int shakes = 0;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_shaking);
        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);
        Button reset = findViewById(R.id.resetButton);
        reset.setOnClickListener(v -> {
            shakes = 0;
            statusText.setText("Встряхиваний: 0");
        });
        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        accelerometer = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (accelerometer == null) {
            statusText.setText("Акселерометр отсутствует");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accelerometer != null) {
            manager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        float x = e.values[0], y = e.values[1], z = e.values[2];
        float magnitude = (float) Math.sqrt(x * x + y * y + z * z);
        valueText.setText(String.format(Locale.getDefault(), "X %.1f  Y %.1f  Z %.1f", x, y, z));
        long now = System.currentTimeMillis();
        if (Math.abs(magnitude - lastMagnitude) > 12 && now - lastShake > 700) {
            shakes++;
            lastShake = now;
            statusText.setText("Встряхиваний: " + shakes);
        }
        lastMagnitude = magnitude;
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}

package com.example.a32_tarasenko;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.widget.TextView;

import java.util.Locale;

public class CompassActivity extends Activity implements SensorEventListener {
    SensorManager manager;
    Sensor accel, mag;
    TextView valueText, statusText;
    float[] gravity = new float[3];
    float[] geomagnetic = new float[3];
    float[] rotationMatrix = new float[9];
    float[] I = new float[9];
    float[] orientation = new float[3];
    boolean hasGravity = false, hasMag = false;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_compass);
        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);
        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        accel = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mag = manager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
        if (accel == null || mag == null) {
            statusText.setText("Для компаса нужны акселерометр и магнитометр");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accel != null) manager.registerListener(this, accel, SensorManager.SENSOR_DELAY_UI);
        if (mag != null) manager.registerListener(this, mag, SensorManager.SENSOR_DELAY_UI);
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        if (e.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(e.values, 0, gravity, 0, 3);
            hasGravity = true;
        }
        if (e.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(e.values, 0, geomagnetic, 0, 3);
            hasMag = true;
        }
        if (hasGravity && hasMag && SensorManager.getRotationMatrix(rotationMatrix, I, gravity, geomagnetic)) {
            SensorManager.getOrientation(rotationMatrix, orientation);
            float azimuthVal = (float) Math.toDegrees(orientation[0]);
            if (azimuthVal < 0) azimuthVal += 360;
            valueText.setText(String.format(Locale.getDefault(), "Азимут: %.0f°", azimuthVal));
            String[] dirs = {"С", "СВ", "В", "ЮВ", "Ю", "ЮЗ", "З", "СЗ"};
            statusText.setText("Направление: " + dirs[(int) ((azimuthVal + 22.5) / 45) % 8]);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}

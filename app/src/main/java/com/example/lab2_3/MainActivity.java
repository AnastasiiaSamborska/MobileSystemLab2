// Samborska Anastasiia, lab 4-5 (SET 2), 55936
package com.example.lab2_3;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        runTests();
    }

    private void runTests() {

        Lamp lamp = new Lamp();


        lamp.turnOn();
        Log.d("TEST", lamp.isOn() ? "PASS: Lamp ON" : "FAIL: Lamp ON");

        lamp.turnOff();
        Log.d("TEST", !lamp.isOn() ? "PASS: Lamp OFF" : "FAIL: Lamp OFF");


        lamp.turnOn();
        for (int i = 0; i < 9; i++) {
            lamp.brighten();
        }
        Log.d("TEST", lamp.getIntensity() == 10 ? "PASS: Brighten to 10" : "FAIL");


        lamp.brighten();
        Log.d("TEST", lamp.isBulbBurned() ? "PASS: Bulb burned" : "FAIL");
        Log.d("TEST", !lamp.isOn() ? "PASS: Lamp OFF after burn" : "FAIL");


        lamp.replaceBulb();
        lamp.turnOn();
        lamp.dim();
        Log.d("TEST", !lamp.isOn() ? "PASS: Dim to 0 → OFF" : "FAIL");


        boolean replaced = lamp.replaceBulb();
        Log.d("TEST", replaced ? "PASS: Replace bulb OFF" : "FAIL");


        lamp.turnOn();
        replaced = lamp.replaceBulb();
        Log.d("TEST", !replaced ? "PASS: Replace bulb ON denied" : "FAIL");

        lamp = new Lamp();
        lamp.turnOn();


        for (int i = 0; i < 11; i++) {
            lamp.brighten();
        }


        boolean isCorrect = lamp.isBulbBurned() && !lamp.isOn() && !lamp.isShining();

        Log.d("TEST", isCorrect ? "PASS: Burned bulb no light" : "FAIL");
    }
}
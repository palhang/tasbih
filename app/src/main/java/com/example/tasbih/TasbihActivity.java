package com.example.tasbih;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TasbihActivity extends AppCompatActivity {

    private int takbir = 0, hamd = 0, subhan = 0;
    private TextView countTakbir, countHamd, countSubhan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasbih);

        countTakbir = findViewById(R.id.countTakbir);
        countHamd = findViewById(R.id.countHamd);
        countSubhan = findViewById(R.id.countSubhan);

        Button btnTakbir = findViewById(R.id.btnTakbir);
        Button btnHamd = findViewById(R.id.btnHamd);
        Button btnSubhan = findViewById(R.id.btnSubhan);
        Button btnReset = findViewById(R.id.btnResetTasbih);

        btnTakbir.setOnClickListener(v -> {
            takbir++;
            countTakbir.setText(String.valueOf(takbir));
        });

        btnHamd.setOnClickListener(v -> {
            hamd++;
            countHamd.setText(String.valueOf(hamd));
        });

        btnSubhan.setOnClickListener(v -> {
            subhan++;
            countSubhan.setText(String.valueOf(subhan));
        });

        btnReset.setOnClickListener(v -> {
            takbir = hamd = subhan = 0;
            countTakbir.setText("0");
            countHamd.setText("0");
            countSubhan.setText("0");
        });
    }
}
package com.example.tasbih;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ZiaratActivity extends AppCompatActivity {

    private int laan = 0, salam = 0;
    private TextView countLaan, countSalam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ziarat);

        countLaan = findViewById(R.id.countLaan);
        countSalam = findViewById(R.id.countSalam);

        Button btnLaan = findViewById(R.id.btnLaan);
        Button btnSalam = findViewById(R.id.btnSalam);
        Button btnReset = findViewById(R.id.btnResetZiarat);

        btnLaan.setOnClickListener(v -> {
            laan++;
            countLaan.setText(String.valueOf(laan));
        });

        btnSalam.setOnClickListener(v -> {
            salam++;
            countSalam.setText(String.valueOf(salam));
        });

        btnReset.setOnClickListener(v -> {
            laan = salam = 0;
            countLaan.setText("0");
            countSalam.setText("0");
        });
    }
}
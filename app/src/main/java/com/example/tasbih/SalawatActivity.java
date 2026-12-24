package com.example.tasbih;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SalawatActivity extends AppCompatActivity {

    private int count = 0;
    private TextView countView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salawat);

        countView = findViewById(R.id.countSalawat);
        Button btnCount = findViewById(R.id.btnCountSalawat);
        Button btnReset = findViewById(R.id.btnResetSalawat);

        btnCount.setOnClickListener(v -> {
            count++;
            countView.setText(String.valueOf(count));
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            countView.setText("0");
        });
    }
}
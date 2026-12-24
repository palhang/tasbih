package com.example.tasbih;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSalawat = findViewById(R.id.btnSalawat);
        Button btnTasbih = findViewById(R.id.btnTasbih);
        Button btnZiarat = findViewById(R.id.btnZiarat);

        btnSalawat.setOnClickListener(v ->
                startActivity(new Intent(this, SalawatActivity.class)));

        btnTasbih.setOnClickListener(v ->
                startActivity(new Intent(this, TasbihActivity.class)));

        btnZiarat.setOnClickListener(v ->
                startActivity(new Intent(this, ZiaratActivity.class)));
    }
}
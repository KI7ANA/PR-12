package com.ncfu.pw_12;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddShipsActivity extends AppCompatActivity {

    private TextView tvShipsInfo;
    private int shipsCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_ships);

        tvShipsInfo = findViewById(R.id.tvShipsInfo);

        Button btnAddShip = findViewById(R.id.btnAddShip);
        Button btnBack = findViewById(R.id.btnBack);

        btnAddShip.setOnClickListener(v -> {
            shipsCount++;
            tvShipsInfo.setText("Добавлено кораблей: " + shipsCount);
            Toast.makeText(this, "Корабль добавлен", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
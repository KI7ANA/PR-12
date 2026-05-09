package com.ncfu.pw_12;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    private TextView tvGameStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvGameStatus = findViewById(R.id.tvGameStatus);

        Button btnStartGame = findViewById(R.id.btnStartGame);
        Button btnFinishGame = findViewById(R.id.btnFinishGame);
        Button btnBack = findViewById(R.id.btnBack);

        btnStartGame.setOnClickListener(v -> {
            tvGameStatus.setText("Бой начался. Игроки делают ходы по очереди.");
            Toast.makeText(this, "Игра началась", Toast.LENGTH_SHORT).show();
        });

        btnFinishGame.setOnClickListener(v -> {
            tvGameStatus.setText("Бой завершён. Победитель будет добавлен в список.");
            Toast.makeText(this, "Игра завершена", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
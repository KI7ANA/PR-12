package com.ncfu.pw_12;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddPlayersActivity extends AppCompatActivity {

    private EditText etPlayerName;
    private TextView tvPlayersList;
    private int playersCount = 0;
    private final StringBuilder players = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_players);

        etPlayerName = findViewById(R.id.etPlayerName);
        tvPlayersList = findViewById(R.id.tvPlayersList);

        Button btnAddPlayer = findViewById(R.id.btnAddPlayer);
        Button btnBack = findViewById(R.id.btnBack);

        btnAddPlayer.setOnClickListener(v -> addPlayer());

        btnBack.setOnClickListener(v -> finish());
    }

    private void addPlayer() {
        String playerName = etPlayerName.getText().toString().trim();

        if (TextUtils.isEmpty(playerName)) {
            etPlayerName.setError("Введите имя игрока");
            return;
        }

        playersCount++;
        players.append(playersCount)
                .append(". ")
                .append(playerName)
                .append("\n");

        tvPlayersList.setText(players.toString());
        etPlayerName.setText("");

        Toast.makeText(this, "Игрок добавлен", Toast.LENGTH_SHORT).show();
    }
}
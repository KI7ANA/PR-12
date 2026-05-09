package com.ncfu.pw_12;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvSettingsInfo;
    private SharedPreferences preferences;

    private static final String PREFS_NAME = "BattleShipSettings";
    private static final String KEY_GAME_MODE = "game_mode";
    private static final String KEY_SOUND = "sound_enabled";
    private static final String KEY_FIELD_SIZE = "field_size";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSettingsInfo = findViewById(R.id.tvSettingsInfo);

        Button btnAddShips = findViewById(R.id.btnAddShips);
        Button btnGame = findViewById(R.id.btnGame);
        Button btnAddPlayers = findViewById(R.id.btnAddPlayers);
        Button btnWinners = findViewById(R.id.btnWinners);
        Button btnSaveSettings = findViewById(R.id.btnSaveSettings);

        preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        btnAddShips.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddShipsActivity.class);
            startActivity(intent);
        });

        btnGame.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GameActivity.class);
            startActivity(intent);
        });

        btnAddPlayers.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddPlayersActivity.class);
            startActivity(intent);
        });

        btnWinners.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WinnersActivity.class);
            startActivity(intent);
        });

        btnSaveSettings.setOnClickListener(v -> saveSettings());

        loadSettings();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSettings();
    }

    private void saveSettings() {
        SharedPreferences.Editor editor = preferences.edit();

        editor.putString(KEY_GAME_MODE, "Классический");
        editor.putBoolean(KEY_SOUND, true);
        editor.putString(KEY_FIELD_SIZE, "10 x 10");

        editor.apply();

        Toast.makeText(this, "Настройки сохранены", Toast.LENGTH_SHORT).show();
        loadSettings();
    }

    private void loadSettings() {
        String gameMode = preferences.getString(KEY_GAME_MODE, "Не выбран");
        boolean soundEnabled = preferences.getBoolean(KEY_SOUND, false);
        String fieldSize = preferences.getString(KEY_FIELD_SIZE, "Не выбран");

        String soundText = soundEnabled ? "включён" : "выключен";

        String info = "Режим игры: " + gameMode
                + "\nЗвук: " + soundText
                + "\nРазмер поля: " + fieldSize;

        tvSettingsInfo.setText(info);
    }
}
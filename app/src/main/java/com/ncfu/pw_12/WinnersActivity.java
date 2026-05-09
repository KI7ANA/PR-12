package com.ncfu.pw_12;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WinnersActivity extends AppCompatActivity {

    private EditText etWinnerName;
    private TextView tvWinnersList;

    private SharedPreferences preferences;

    private static final String PREFS_NAME = "BattleShipSettings";
    private static final String KEY_WINNERS = "winners_list";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_winners);

        etWinnerName = findViewById(R.id.etWinnerName);
        tvWinnersList = findViewById(R.id.tvWinnersList);

        Button btnAddWinner = findViewById(R.id.btnAddWinner);
        Button btnClearWinners = findViewById(R.id.btnClearWinners);
        Button btnBack = findViewById(R.id.btnBack);

        preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        btnAddWinner.setOnClickListener(v -> addWinner());
        btnClearWinners.setOnClickListener(v -> clearWinners());
        btnBack.setOnClickListener(v -> finish());

        loadWinners();
    }

    private void addWinner() {
        String winnerName = etWinnerName.getText().toString().trim();

        if (TextUtils.isEmpty(winnerName)) {
            etWinnerName.setError("Введите имя победителя");
            return;
        }

        String oldWinners = preferences.getString(KEY_WINNERS, "");

        String newWinners = oldWinners + "- " + winnerName + "\n";

        preferences.edit()
                .putString(KEY_WINNERS, newWinners)
                .apply();

        etWinnerName.setText("");
        loadWinners();

        Toast.makeText(this, "Победитель добавлен", Toast.LENGTH_SHORT).show();
    }

    private void clearWinners() {
        preferences.edit()
                .remove(KEY_WINNERS)
                .apply();

        loadWinners();

        Toast.makeText(this, "Список победителей очищен", Toast.LENGTH_SHORT).show();
    }

    private void loadWinners() {
        String winners = preferences.getString(KEY_WINNERS, "");

        if (winners.isEmpty()) {
            tvWinnersList.setText("Победители ещё не добавлены");
        } else {
            tvWinnersList.setText(winners);
        }
    }
}
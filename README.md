<div align="center">

# Отчёт

</div>

<div align="center">

## Практическая работа №12

</div>

<div align="center">

## Типы активностей. Шаблоны Android Studio. Сохранение настроек с SharedPreferences

</div>

**Выполнил:**  
Ткачев Сергей Юрьевич  
**Курс:** 2  
**Группа:** ИНС-б-о-24-2  
**Направление:** ИПИНЖ (Институт перспективной инженерии)  
**Профиль:** Информационные системы и технологии  

---

### Цель работы

Изучить различные типы шаблонов активностей, предоставляемых Android Studio. Научиться создавать многоэкранные Android-приложения с использованием нескольких Activity, реализовывать переходы между экранами с помощью `Intent`, а также сохранять простые пользовательские данные и настройки с использованием `SharedPreferences`.

---

### Ход работы

#### Задание 1: Создание проекта и подготовка структуры приложения

1. Был открыт Android Studio и создан новый проект с шаблоном **Empty Views Activity**.
2. Проекту было дано имя `PW_12`.
3. В качестве языка программирования был выбран **Java**.
4. Package name проекта был задан как:

```text
com.ncfu.pw_12
```

5. Согласно варианту 5 необходимо реализовать приложение по теме **«Морской бой»**.
6. В приложении должны быть созданы следующие экраны:
- главный экран;
- экран добавления кораблей;
- экран игры;
- экран добавления игроков;
- экран с победителями.

7. В проект были добавлены дополнительные Activity:
- `AddShipsActivity`;
- `GameActivity`;
- `AddPlayersActivity`;
- `WinnersActivity`.

8. После создания дополнительных экранов была проверена регистрация Activity в файле `AndroidManifest.xml`.

#### Листинг 1. Содержимое файла `AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.PW_12">

        <activity
            android:name=".WinnersActivity"
            android:exported="false" />

        <activity
            android:name=".AddPlayersActivity"
            android:exported="false" />

        <activity
            android:name=".GameActivity"
            android:exported="false" />

        <activity
            android:name=".AddShipsActivity"
            android:exported="false" />

        <activity
            android:name=".MainActivity"
            android:exported="true">

            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>

        </activity>

    </application>

</manifest>
```

---

#### Задание 2: Создание главного экрана приложения

1. В файле `activity_main.xml` был создан главный экран приложения.
2. На главный экран были добавлены:
- заголовок **Морской бой**;
- текстовое поле для вывода сохранённых настроек;
- кнопка перехода к экрану добавления кораблей;
- кнопка перехода к экрану игры;
- кнопка перехода к экрану добавления игроков;
- кнопка перехода к экрану победителей;
- кнопка сохранения настроек.

#### Листинг 2. Содержимое файла `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:gravity="center_horizontal">

        <TextView
            android:id="@+id/tvTitle"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Морской бой"
            android:textSize="28sp"
            android:textStyle="bold"
            android:gravity="center"
            android:layout_marginBottom="16dp" />

        <TextView
            android:id="@+id/tvSettingsInfo"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Настройки игры"
            android:textSize="16sp"
            android:gravity="center"
            android:layout_marginBottom="24dp" />

        <Button
            android:id="@+id/btnAddShips"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Добавить корабли"
            android:layout_marginBottom="8dp" />

        <Button
            android:id="@+id/btnGame"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Начать игру"
            android:layout_marginBottom="8dp" />

        <Button
            android:id="@+id/btnAddPlayers"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Добавить игроков"
            android:layout_marginBottom="8dp" />

        <Button
            android:id="@+id/btnWinners"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Победители"
            android:layout_marginBottom="8dp" />

        <Button
            android:id="@+id/btnSaveSettings"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Сохранить настройки" />

    </LinearLayout>

</ScrollView>
```

<div align="center">

<img width="358" height="735" alt="Снимок экрана 2026-05-09 201955" src="https://github.com/user-attachments/assets/eaadfed3-75bf-4750-979f-ed5ebef64c33" />

*Рисунок 1. Главный экран приложения «Морской бой»*

</div>

---

#### Задание 3: Реализация переходов между экранами и SharedPreferences

1. В файле `MainActivity.java` были реализованы переходы между экранами с помощью `Intent`.
2. Для каждой кнопки был назначен обработчик нажатия.
3. Для сохранения настроек игры был использован механизм `SharedPreferences`.
4. Сохраняются следующие параметры:
- режим игры;
- состояние звука;
- размер поля.

5. После сохранения настроек данные выводятся на главный экран.

#### Листинг 3. Код файла `MainActivity.java`

```java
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
```

<div align="center">

<img width="372" height="737" alt="Снимок экрана 2026-05-09 202011" src="https://github.com/user-attachments/assets/12cccb8c-aa87-463b-9110-7113c3b2a1b4" />

*Рисунок 2. Главный экран после сохранения настроек игры*

</div>

---

#### Задание 4: Экран добавления кораблей

1. Для добавления кораблей был создан экран `AddShipsActivity`.
2. В разметке `activity_add_ships.xml` были добавлены:
- заголовок экрана;
- `TextView` для отображения количества добавленных кораблей;
- кнопка **Добавить корабль**;
- кнопка **Назад**.

3. При нажатии на кнопку **Добавить корабль** счётчик кораблей увеличивается, а результат отображается на экране.

#### Листинг 4. Содержимое файла `activity_add_ships.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/addShipsMain"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:gravity="center_horizontal">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Добавление кораблей"
        android:textSize="24sp"
        android:textStyle="bold"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <TextView
        android:id="@+id/tvShipsInfo"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Корабли ещё не добавлены"
        android:textSize="18sp"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <Button
        android:id="@+id/btnAddShip"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Добавить корабль"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnBack"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Назад" />

</LinearLayout>
```

#### Листинг 5. Код файла `AddShipsActivity.java`

```java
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
```

<div align="center">

<img width="367" height="734" alt="Снимок экрана 2026-05-09 202036" src="https://github.com/user-attachments/assets/d27ef2c3-698b-445c-8f51-3f07845ed704" />

*Рисунок 3. Экран добавления кораблей*

</div>

---

#### Задание 5: Экран игры

1. Для игрового процесса был создан экран `GameActivity`.
2. В файле `activity_game.xml` были добавлены:
- заголовок экрана;
- `TextView` для отображения состояния игры;
- кнопка **Начать бой**;
- кнопка **Завершить бой**;
- кнопка **Назад**.

3. При нажатии на кнопку **Начать бой** отображается сообщение о начале игры.
4. При нажатии на кнопку **Завершить бой** отображается сообщение о завершении боя.

#### Листинг 6. Содержимое файла `activity_game.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/gameMain"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:gravity="center_horizontal">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Экран игры"
        android:textSize="24sp"
        android:textStyle="bold"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <TextView
        android:id="@+id/tvGameStatus"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Игра ещё не началась"
        android:textSize="18sp"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <Button
        android:id="@+id/btnStartGame"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Начать бой"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnFinishGame"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Завершить бой"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnBack"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Назад" />

</LinearLayout>
```

#### Листинг 7. Код файла `GameActivity.java`

```java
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
```

<div align="center">

<img width="351" height="738" alt="Снимок экрана 2026-05-09 202157" src="https://github.com/user-attachments/assets/cb3832d1-82f6-4d44-901d-421a4d6a1bce" />

*Рисунок 4. Экран игры после начала боя*

</div>

---

#### Задание 6: Экран добавления игроков

1. Для добавления игроков был создан экран `AddPlayersActivity`.
2. В файле `activity_add_players.xml` были добавлены:
- заголовок экрана;
- поле ввода имени игрока;
- список добавленных игроков;
- кнопка **Добавить игрока**;
- кнопка **Назад**.

3. При попытке добавить игрока с пустым именем выводится ошибка.
4. При вводе имени и нажатии на кнопку игрок добавляется в список.

#### Листинг 8. Содержимое файла `activity_add_players.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/addPlayersMain"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:gravity="center_horizontal">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Добавление игроков"
        android:textSize="24sp"
        android:textStyle="bold"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <EditText
        android:id="@+id/etPlayerName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Введите имя игрока"
        android:inputType="textPersonName"
        android:layout_marginBottom="12dp" />

    <TextView
        android:id="@+id/tvPlayersList"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Игроки ещё не добавлены"
        android:textSize="18sp"
        android:layout_marginBottom="24dp" />

    <Button
        android:id="@+id/btnAddPlayer"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Добавить игрока"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnBack"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Назад" />

</LinearLayout>
```

#### Листинг 9. Код файла `AddPlayersActivity.java`

```java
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
```

<div align="center">

<img width="359" height="740" alt="Снимок экрана 2026-05-09 202241" src="https://github.com/user-attachments/assets/527d24f2-7013-4a03-838c-7b1ecdc838d3" />

*Рисунок 5. Экран добавления игроков*

</div>

---

#### Задание 7: Экран победителей

1. Для отображения и сохранения победителей был создан экран `WinnersActivity`.
2. В файле `activity_winners.xml` были добавлены:
- заголовок экрана;
- поле ввода имени победителя;
- список победителей;
- кнопка **Добавить победителя**;
- кнопка **Очистить список**;
- кнопка **Назад**.

3. Список победителей сохраняется с помощью `SharedPreferences`.
4. После повторного открытия экрана список победителей сохраняется и отображается снова.
5. Кнопка **Очистить список** удаляет сохранённый список победителей.

#### Листинг 10. Содержимое файла `activity_winners.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/winnersMain"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:gravity="center_horizontal">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Победители"
        android:textSize="24sp"
        android:textStyle="bold"
        android:gravity="center"
        android:layout_marginBottom="24dp" />

    <EditText
        android:id="@+id/etWinnerName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Введите имя победителя"
        android:inputType="textPersonName"
        android:layout_marginBottom="12dp" />

    <TextView
        android:id="@+id/tvWinnersList"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Победители ещё не добавлены"
        android:textSize="18sp"
        android:layout_marginBottom="24dp" />

    <Button
        android:id="@+id/btnAddWinner"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Добавить победителя"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnClearWinners"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Очистить список"
        android:layout_marginBottom="8dp" />

    <Button
        android:id="@+id/btnBack"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Назад" />

</LinearLayout>
```

#### Листинг 11. Код файла `WinnersActivity.java`

```java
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
```

<div align="center">

<img width="367" height="737" alt="Снимок экрана 2026-05-09 202256" src="https://github.com/user-attachments/assets/7503796c-85b7-411e-a7f3-78b5dea422d9" />

*Рисунок 6. Экран победителей с сохранённым списком*

</div>

---

#### Задание 8: Проверка работы приложения

1. Приложение было запущено на эмуляторе.
2. На главном экране были проверены все кнопки переходов.
3. Был проверен переход на экран добавления кораблей.
4. Был проверен переход на экран игры.
5. Был проверен переход на экран добавления игроков.
6. Был проверен переход на экран победителей.
7. Была проверена работа `SharedPreferences`:
- сохранение настроек игры;
- отображение настроек на главном экране;
- сохранение списка победителей;
- очистка списка победителей.

---

### Вывод

В результате выполнения практической работы были изучены различные типы активностей и способы создания многоэкранных Android-приложений. Было разработано приложение по варианту 5 на тему **«Морской бой»**.

В приложении были реализованы главный экран, экран добавления кораблей, экран игры, экран добавления игроков и экран победителей. Переходы между экранами выполняются с помощью `Intent`.

Также был изучен механизм сохранения данных через `SharedPreferences`. С его помощью реализовано сохранение настроек игры и списка победителей. Таким образом, были получены навыки работы с несколькими Activity, переходами между экранами и сохранением пользовательских данных. Цель практической работы была достигнута.

---

### Ответы на контрольные вопросы

1. **Какие шаблоны активностей предоставляет Android Studio? Кратко опишите назначение 3-4 из них.**

   Android Studio предоставляет разные шаблоны активностей, которые помогают быстрее создавать приложения.

   **Empty Activity** — пустая активность с минимальной структурой. Подходит для большинства простых приложений, где интерфейс и логика создаются вручную.

   **Basic Activity** — шаблон с верхней панелью приложения, FloatingActionButton и базовой структурой интерфейса.

   **Settings Activity** — шаблон для создания экрана настроек приложения. Обычно использует `PreferenceFragmentCompat`.

   **Bottom Navigation Activity** — шаблон с нижней панелью навигации для переключения между несколькими разделами приложения.

---

2. **Для чего используется SharedPreferences? Какие типы данных можно в нём хранить?**

   `SharedPreferences` используется для хранения небольших объёмов данных в виде пар «ключ-значение». Обычно он применяется для сохранения настроек приложения, имени пользователя, состояния переключателей и других простых данных.

   В `SharedPreferences` можно хранить:
- `String`;
- `int`;
- `boolean`;
- `float`;
- `long`;
- `Set<String>`.

---

3. **В чём разница между методами getPreferences(), getSharedPreferences() и PreferenceManager.getDefaultSharedPreferences()?**

   `getPreferences(MODE_PRIVATE)` создаёт файл настроек, связанный только с текущей Activity.

   `getSharedPreferences("name", MODE_PRIVATE)` позволяет создать или получить файл настроек с указанным именем. Такой файл можно использовать в разных Activity приложения.

   `PreferenceManager.getDefaultSharedPreferences(context)` возвращает стандартный файл настроек приложения. Он часто используется вместе с экранами настроек, созданными через `Settings Activity`.

---

4. **Как записать данные в SharedPreferences? Объясните разницу между apply() и commit().**

   Для записи данных используется объект `SharedPreferences.Editor`.

   Пример:

   ```java
   SharedPreferences preferences = getSharedPreferences("BattleShipSettings", MODE_PRIVATE);
   SharedPreferences.Editor editor = preferences.edit();

   editor.putString("game_mode", "Классический");
   editor.putBoolean("sound_enabled", true);
   editor.putString("field_size", "10 x 10");

   editor.apply();
   ```

   Метод `apply()` сохраняет данные асинхронно и не блокирует главный поток.

   Метод `commit()` сохраняет данные синхронно и возвращает `true` или `false`, показывая, успешно ли прошла запись. Обычно в приложениях чаще используют `apply()`.

---

5. **Как прочитать данные из SharedPreferences? Для чего нужно значение по умолчанию?**

   Для чтения данных нужно получить объект `SharedPreferences` и вызвать метод с нужным типом данных.

   Пример:

   ```java
   SharedPreferences preferences = getSharedPreferences("BattleShipSettings", MODE_PRIVATE);

   String gameMode = preferences.getString("game_mode", "Не выбран");
   boolean soundEnabled = preferences.getBoolean("sound_enabled", false);
   String fieldSize = preferences.getString("field_size", "Не выбран");
   ```

   Значение по умолчанию нужно для случая, если нужного ключа ещё нет в файле настроек. Например, при первом запуске приложения данные ещё не сохранены, поэтому будет возвращено значение по умолчанию.

---

6. **Как создать экран настроек с использованием шаблона Settings Activity? Где описываются элементы настроек?**

   Чтобы создать экран настроек, нужно нажать правой кнопкой на пакет приложения и выбрать:

   ```text
   New → Activity → Settings Activity
   ```

   После создания Android Studio добавит Activity для настроек и XML-файл с описанием параметров.

   Элементы настроек обычно описываются в файле:

   ```text
   res/xml/root_preferences.xml
   ```

   Пример элемента настройки:

   ```xml
   <EditTextPreference
       app:key="player_name"
       app:title="Имя игрока"
       app:summary="Введите имя игрока"
       app:useSimpleSummaryProvider="true" />
   ```

---

7. **Как организовать переход между активностями с помощью Intent?**

   Для перехода между Activity используется класс `Intent`.

   Пример перехода с главного экрана на экран игры:

   ```java
   Intent intent = new Intent(MainActivity.this, GameActivity.class);
   startActivity(intent);
   ```

   В данной работе таким способом были реализованы переходы с главного экрана на экраны добавления кораблей, игры, добавления игроков и победителей.

---

8. **Что такое FloatingActionButton и в каких шаблонах он присутствует?**

   `FloatingActionButton` — это круглая плавающая кнопка, которая обычно размещается поверх основного интерфейса и используется для главного действия на экране.

   Она часто встречается в шаблонах:
- `Basic Activity`;
- `Navigation Drawer Activity`;
- некоторых вариантах `Bottom Navigation Activity`.

   Например, такую кнопку можно использовать для добавления новой записи, создания сообщения или запуска основного действия приложения.

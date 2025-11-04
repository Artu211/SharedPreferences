package com.example.sharedpreferences;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String DATA_KEY = "UserInputData";
    private static final String DATA_KEY_2 = "UserSwitchData";
    private static final String LAUNCH_COUNT_KEY = "LaunchCount";

    private EditText dataInput;
    private Button saveButton;
    private Switch switch1;
    private TextView launchCountTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switch1 = findViewById(R.id.switch1);
        dataInput = findViewById(R.id.dataInput);
        saveButton = findViewById(R.id.saveButton);
        launchCountTextView = findViewById(R.id.launchCountTextView);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Zadanie 3: Licznik uruchomień aplikacji
        int launchCount = prefs.getInt(LAUNCH_COUNT_KEY, 0);
        launchCount++;
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(LAUNCH_COUNT_KEY, launchCount);
        editor.apply();

        // Wyświetl liczbę uruchomień
        launchCountTextView.setText("Liczba uruchomień: " + launchCount);

        // Automatyczne wczytywanie danych (Zadanie 1)
        String savedData = prefs.getString(DATA_KEY, "Brak zapisanych danych.");
        Boolean savedSwitch = prefs.getBoolean(DATA_KEY_2, false);

        dataInput.setText(savedData);
        switch1.setChecked(savedSwitch);
        Toast.makeText(MainActivity.this, "Dane wczytane!", Toast.LENGTH_SHORT).show();

        // --- Logika zapisu ---
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Uzyskaj dostęp do SharedPreferences i jego Editora
                SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();

                // 2. Włóż dane do Editora
                editor.putString(DATA_KEY, dataInput.getText().toString());

                // 3. Zapisz zmiany
                editor.apply();

                Toast.makeText(MainActivity.this, "Dane zapisane!", Toast.LENGTH_SHORT).show();
            }
        });
        switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
//            SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
            editor.putBoolean(DATA_KEY_2, isChecked);
            editor.apply();
            Toast.makeText(MainActivity.this, "Stan przełącznika zapisany!", Toast.LENGTH_SHORT).show();
        });
    }

//    @Override
//    protected void onPause() {
//        // 1. Uzyskaj dostęp do SharedPreferences i jego Editora
//
//        SharedPreferences.Editor editor_2 = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
//
//        // 2. Włóż dane do Editora
//        editor_2.putBoolean(DATA_KEY_2, switch1.isChecked());
//
//        // 3. Zapisz zmiany
//        editor_2.apply();
//
//
//        Toast.makeText(MainActivity.this, "Stan przełącznika zapisany!", Toast.LENGTH_SHORT).show();
//        super.onPause();
//    }
}
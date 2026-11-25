package com.example.pracownik;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] positions = new String[]{"kierownik", "tester", "młodszy programista", "starszy programista"};

        Spinner positionSpinner = findViewById(R.id.positionSpinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, positions);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_item);
        positionSpinner.setAdapter(adapter);

        Button generateBtn = findViewById(R.id.generateBtn);
        Button confirmBtn = findViewById(R.id.confirmBtn);
        EditText length = findViewById(R.id.passwordLength);

        String DIGITS = "0123456789";
        String SYMBOLS = "!@#$%^&*()_+-=";
        String LOWER_LETTERS = "abcdefghijklmnoprstqwxyzv";
        String LETTERS = LOWER_LETTERS + LOWER_LETTERS.toUpperCase();

        CheckBox digits = findViewById(R.id.digitsChck);
        CheckBox letters = findViewById(R.id.lettersChck);
        CheckBox symbols = findViewById(R.id.symbolsChck);

        EditText name = findViewById(R.id.nameInp);
        EditText surname = findViewById(R.id.surnameInp);

        int[] charCount = {0, 1};
        String[] password = {""};

        positionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                charCount[1] = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });




        Random rand = new Random();

        confirmBtn.setOnClickListener(v -> {
            Toast.makeText(this, "Imię" + name.getText() + "\n" +
                    "nazwisko" + surname.getText() + "\n" +
                    "stanowisko" + positions[charCount[1]] + "\n" +
                    "hasło" + password[0], Toast.LENGTH_LONG).show();
        });

        generateBtn.setOnClickListener(v -> {
            password[0] = "";
            charCount[0] = Integer.parseInt(length.getText().toString());
            if (charCount[0] <= 0){
                Toast.makeText(this, "za malo znakow", Toast.LENGTH_LONG);
            }
            else {
                if (digits.isChecked()){
                    password[0] += DIGITS.charAt(rand.nextInt(DIGITS.length()));
                    charCount[0]--;
                }
                if (symbols.isChecked()){
                    password[0] += SYMBOLS.charAt(rand.nextInt(SYMBOLS.length()));
                    charCount[0]--;
                }
                if (letters.isChecked()){
                    for (int i = 0; i < charCount[0]; i++){
                        password[0] += LETTERS.charAt(rand.nextInt(LETTERS.length()));
                    }
                }
                else {
                    for (int i = 0; i < charCount[0]; i++){
                        password[0] += LOWER_LETTERS.charAt(rand.nextInt(LOWER_LETTERS.length()));
                    }
                }

                Toast.makeText(this, password[0], Toast.LENGTH_LONG).show();
                generateBtn.setText(password[0]);

                charCount[0] = 0;
            }

        });
    }
}
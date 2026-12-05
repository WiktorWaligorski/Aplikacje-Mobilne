    package com.example.poczta;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        //buttons
        Button confirmBtn = findViewById(R.id.confirmBtn);
        Button checkPrice = findViewById(R.id.checkPriceBtn);

        //radio fields
        RadioButton postcard = findViewById(R.id.postcard);
        RadioButton letter = findViewById(R.id.letter);
        RadioButton pack = findViewById(R.id.pack);

        //text views/edits
        TextView priceText = findViewById(R.id.priceText);
        EditText addressInp = findViewById(R.id.address);
        EditText postalCodeInp = findViewById(R.id.postalCode);
        EditText cityInp = findViewById(R.id.city);

        //image
        ImageView typeImage = findViewById(R.id.typeImage);

        confirmBtn.setOnClickListener(v -> {
            String postalCode = postalCodeInp.getText().toString();
            if (postalCode.length() != 5){
                Toast.makeText(this, "Kod pocztowy powinien składać się z 5 cyfr", Toast.LENGTH_LONG).show();
            } else {
                Boolean hasLetters = false;
                for (int i = 0; i < 5; i++){
                    if (postalCode.charAt(i) < '0' || postalCode.charAt(i) > '9'){
                        Toast.makeText(this, "Kod pocztowy powinien składać się z samych cyfr", Toast.LENGTH_LONG).show();
                        hasLetters = true;
                        break;
                    }
                }
                if (!hasLetters){
                    Toast.makeText(this, "Przesyłka została utworzona", Toast.LENGTH_LONG).show();
                }
            }
        });

        checkPrice.setOnClickListener(v -> {
            if (postcard.isChecked()){
                priceText.setText("Cena: 1zł");
                typeImage.setImageResource(R.drawable.pocztowka);
            }
            if (letter.isChecked()){
                priceText.setText("Cena: 1,5zł");
                typeImage.setImageResource(R.drawable.list);
            }
            if (pack.isChecked()){
                priceText.setText("Cena: 10zł");
                typeImage.setImageResource(R.drawable.paczka);
            }
        });

    }
}
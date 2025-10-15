package com.example.uslugi_weterynaryjne;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.StringWriter;

public class MainActivity extends AppCompatActivity {

    EditText imie, Cel, czas;
    SeekBar wiek;
    Button ok;
    TextView wiek_zwierzecia, Wynik;
    ListView Listagatunkow;

    String Lista[]= {"Pies", "Kot", "Świnka Morska"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imie = findViewById(R.id.imie);
        ok = findViewById(R.id.ok);
        Cel = findViewById(R.id.Cel);
        czas = findViewById(R.id.czas);
        wiek_zwierzecia = findViewById(R.id.wiek_zwierzecia);
        Listagatunkow = findViewById(R.id.Listagatunkow);
        Wynik = findViewById(R.id.Wynik);
        wiek = findViewById(R.id.wiek);

        wiek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                wiek_zwierzecia.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }



    public void OKEJ(View view)
    {
        String text1 = czas.getText().toString();
        String text2 = Cel.getText().toString();
        String text3 = imie.getText().toString();

        Wynik.setText(text3 + "," + Lista + "," + wiek_zwierzecia + "," + text2 +"," + text1);
    }
}
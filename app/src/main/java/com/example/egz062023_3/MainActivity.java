package com.example.egz062023_3;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "FormularzFilmu";

    private EditText editTextTytulFilmu;
    private Spinner spinnerRodzajFilmu;
    private Button buttonDodaj;

    private final String[] rodzajeFilmow = {
            "",
            "Komedia",
            "Obyczajowy",
            "Sensacyjny",
            "Horror"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTytulFilmu = findViewById(R.id.editTextTytulFilmu);
        spinnerRodzajFilmu = findViewById(R.id.spinnerRodzajFilmu);
        buttonDodaj = findViewById(R.id.buttonDodaj);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                rodzajeFilmow
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRodzajFilmu.setAdapter(adapter);

        editTextTytulFilmu.setText("");
        spinnerRodzajFilmu.setSelection(0);

        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                obsluzDodanieFilmu();
            }
        });
    }

    private void obsluzDodanieFilmu() {
        String tytul = editTextTytulFilmu.getText().toString();
        int wybranyIndeks = spinnerRodzajFilmu.getSelectedItemPosition();

        String kategoriaWartosc = (wybranyIndeks == 0) ? "" : String.valueOf(wybranyIndeks);

        Log.d(TAG, "{tytul: \"" + tytul + "\", kategoria: \"" + kategoriaWartosc + "\"}");
        Log.d(TAG, "tytul: " + tytul + "; rodzaj: " + kategoriaWartosc);
    }
}
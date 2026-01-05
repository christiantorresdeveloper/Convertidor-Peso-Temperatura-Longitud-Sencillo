package com.example.convertidopesolongitudytemperatura;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {


    EditText etValor;
    TextView tvResultado;
    RadioGroup rgConversion;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etValor = findViewById(R.id.etValor);
        tvResultado = findViewById(R.id.tvResultado);
        rgConversion = findViewById(R.id.rgConversion);

        prefs = getSharedPreferences("datos", MODE_PRIVATE);

        findViewById(R.id.btnCalcular).setOnClickListener(v -> calcular());
        findViewById(R.id.btnBorrar).setOnClickListener(v -> borrar());
        findViewById(R.id.btnGuardar).setOnClickListener(v -> guardar());
        findViewById(R.id.btnMostrar).setOnClickListener(v -> mostrar());
    }

    private void calcular() {
        if (etValor.getText().toString().isEmpty()) {
            Toast.makeText(this, "Introduce un valor", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(etValor.getText().toString());
        double resultado = 0;

        int seleccion = rgConversion.getCheckedRadioButtonId();

        if (seleccion == R.id.rbMetrosKm) {
            resultado = valor / 1000;
        } else if (seleccion == R.id.rbGramosKg) {
            resultado = valor / 1000;
        } else if (seleccion == R.id.rbCelsiusF) {
            resultado = (valor * 9 / 5) + 32;
        }

        tvResultado.setText("Resultado: " + resultado);
    }

    private void borrar() {
        etValor.setText("");
        tvResultado.setText("Resultado");
    }

    private void guardar() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("ultimo", tvResultado.getText().toString());
        editor.apply();
    }

    private void mostrar() {
        String dato = prefs.getString("ultimo", "No hay datos");
        tvResultado.setText(dato);
    }




}
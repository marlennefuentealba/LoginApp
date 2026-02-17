package com.example.loginapp;


import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView txtBienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        txtBienvenida = findViewById(R.id.txtBienvenida);

        String nombre = getIntent().getStringExtra("nombre");


        txtBienvenida.setText("Bienvenido, " + nombre);
    }
}


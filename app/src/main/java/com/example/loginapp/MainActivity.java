package com.example.loginapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    TextInputEditText txtNombre, txtPassword;
    MaterialButton btnLogin;

    MediaPlayer mp; // 🎵 reproductor de música

    final String CLAVE_CORRECTA = "2345";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🎵 Iniciar música
        mp = MediaPlayer.create(this, R.raw.audio_mp3);
        mp.start();

        txtNombre = findViewById(R.id.txtNombre);
        txtPassword = findViewById(R.id.txtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = txtNombre.getText().toString().trim();
                String clave = txtPassword.getText().toString().trim();

                if (nombre.isEmpty() || clave.isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.completar_campos), Toast.LENGTH_SHORT).show();
                    return;
                }

                if (clave.equals(CLAVE_CORRECTA)) {

                    Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                    intent.putExtra("nombre", nombre);
                    startActivity(intent);

                } else {
                    Toast.makeText(MainActivity.this, getString(R.string.clave_incorrecta), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // 🎵 Liberar memoria cuando se cierre la app
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mp != null) {
            mp.release();
        }
    }
}

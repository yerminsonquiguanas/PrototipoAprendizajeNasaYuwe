package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class CuentoCuatro extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    private LinearLayout tabEspanol, tabNasaYuwe;
    private ScrollView  contenidoEspanol, contenidoNasa;
    private TextView    txtTabEspanol, txtTabNasa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuento_uno);

        tabEspanol       = findViewById(R.id.tabEspanol);
        tabNasaYuwe      = findViewById(R.id.tabNasaYuwe);
        contenidoEspanol = findViewById(R.id.contenidoEspanol);
        contenidoNasa    = findViewById(R.id.contenidoNasa);
        txtTabEspanol    = findViewById(R.id.txtTabEspanol);
        txtTabNasa       = findViewById(R.id.txtTabNasa);

        // Pestañas
        tabEspanol.setOnClickListener(v -> mostrarEspanol());
        tabNasaYuwe.setOnClickListener(v -> mostrarNasa());

        // Botones escuchar
        findViewById(R.id.btnEscucharEspanol).setOnClickListener(v -> {
            mostrarEspanol();
            reproducirAudio("cuento_cuatro_espanol");
        });
        findViewById(R.id.btnEscucharNasa).setOnClickListener(v -> {
            mostrarNasa();
            reproducirAudio("cuento_cuatro_nasa");
        });

        // Estado inicial
        mostrarEspanol();
    }

    //  Pestaña Español activa
    private void mostrarEspanol() {
        contenidoEspanol.setVisibility(View.VISIBLE);
        contenidoNasa.setVisibility(View.GONE);

        tabEspanol.setBackgroundColor(0xFFB8860B);
        tabNasaYuwe.setBackgroundColor(0xFF333333);

        txtTabEspanol.setTextColor(0xFFFFFFFF);
        txtTabNasa.setTextColor(0xFFAAAAAA);
    }

    //  Pestaña Nasa Yuwe activa
    private void mostrarNasa() {
        contenidoEspanol.setVisibility(View.GONE);
        contenidoNasa.setVisibility(View.VISIBLE);

        tabNasaYuwe.setBackgroundColor(0xFF2E7D32);
        tabEspanol.setBackgroundColor(0xFF333333);

        txtTabNasa.setTextColor(0xFFFFFFFF);
        txtTabEspanol.setTextColor(0xFFAAAAAA);
    }

    //  Audio desde res/raw/
    //  cuento_uno_espanol.mp3  /  cuento_uno_nasa.mp3
    private void reproducirAudio(String rawNombre) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
            int resId = getResources().getIdentifier(rawNombre, "raw", getPackageName());
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(this, resId);
                if (mediaPlayer != null) {
                    mediaPlayer.setOnCompletionListener(mp -> {
                        mp.release();
                        mediaPlayer = null;
                    });
                    mediaPlayer.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  Navegación
    public void VolVocales(View view) { onBackPressed(); }
    public void VMenu(View view)      {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }
    public void Cerrar(View view)     { finishAffinity(); }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) { mediaPlayer.stop(); mediaPlayer.release(); mediaPlayer = null; }
        super.onDestroy();
    }

    @Override
    protected void onPause() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) mediaPlayer.pause();
        super.onPause();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            ocultarSistema();
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        ocultarSistema();
    }

    private void ocultarSistema() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
        );
    }
}
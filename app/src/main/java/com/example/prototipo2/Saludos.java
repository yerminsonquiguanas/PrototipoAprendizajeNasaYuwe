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

public class Saludos extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    private LinearLayout tabMujer, tabHombre, tabPublico;
    private ScrollView  contenidoMujer, contenidoHombre, contenidoPublico;
    private TextView    txtTabMujer, txtTabHombre, txtTabPublico;

    //  AUDIOS
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saludos);

        tabMujer   = findViewById(R.id.tabMujer);
        tabHombre  = findViewById(R.id.tabHombre);
        tabPublico = findViewById(R.id.tabPublico);

        contenidoMujer   = findViewById(R.id.contenidoMujer);
        contenidoHombre  = findViewById(R.id.contenidoHombre);
        contenidoPublico = findViewById(R.id.contenidoPublico);

        txtTabMujer   = findViewById(R.id.txtTabMujer);
        txtTabHombre  = findViewById(R.id.txtTabHombre);
        txtTabPublico = findViewById(R.id.txtTabPublico);

        tabMujer.setOnClickListener(v  -> mostrarMujer());
        tabHombre.setOnClickListener(v -> mostrarHombre());
        tabPublico.setOnClickListener(v-> mostrarPublico());

        mostrarMujer(); // pestaña inicial
    }

    //  Cambio de pestañas
    private void mostrarMujer() {
        contenidoMujer.setVisibility(View.VISIBLE);
        contenidoHombre.setVisibility(View.GONE);
        contenidoPublico.setVisibility(View.GONE);
        tabMujer.setBackgroundColor(0xFFAD1457);
        tabHombre.setBackgroundColor(0xFF333333);
        tabPublico.setBackgroundColor(0xFF333333);
        txtTabMujer.setTextColor(0xFFFFFFFF);
        txtTabHombre.setTextColor(0xFFAAAAAA);
        txtTabPublico.setTextColor(0xFFAAAAAA);
    }

    private void mostrarHombre() {
        contenidoMujer.setVisibility(View.GONE);
        contenidoHombre.setVisibility(View.VISIBLE);
        contenidoPublico.setVisibility(View.GONE);
        tabMujer.setBackgroundColor(0xFF333333);
        tabHombre.setBackgroundColor(0xFF1565C0);
        tabPublico.setBackgroundColor(0xFF333333);
        txtTabMujer.setTextColor(0xFFAAAAAA);
        txtTabHombre.setTextColor(0xFFFFFFFF);
        txtTabPublico.setTextColor(0xFFAAAAAA);
    }

    private void mostrarPublico() {
        contenidoMujer.setVisibility(View.GONE);
        contenidoHombre.setVisibility(View.GONE);
        contenidoPublico.setVisibility(View.VISIBLE);
        tabMujer.setBackgroundColor(0xFF333333);
        tabHombre.setBackgroundColor(0xFF333333);
        tabPublico.setBackgroundColor(0xFFE65100);
        txtTabMujer.setTextColor(0xFFAAAAAA);
        txtTabHombre.setTextColor(0xFFAAAAAA);
        txtTabPublico.setTextColor(0xFFFFFFFF);
    }

    /*//  SALUDOS MUJER (6)
    public void saludoM1(View v) { reproducir(R.raw.sal_m1); }
    public void saludoM2(View v) { reproducir(R.raw.sal_m2); }
    public void saludoM3(View v) { reproducir(R.raw.sal_m3); }
    public void saludoM4(View v) { reproducir(R.raw.sal_m4); }
    public void saludoM5(View v) { reproducir(R.raw.sal_m5); }
    public void saludoM6(View v) { reproducir(R.raw.sal_m6); }

    //  SALUDOS HOMBRE (6)
    public void saludoH1(View v) { reproducir(R.raw.sal_h1); }
    public void saludoH2(View v) { reproducir(R.raw.sal_h2); }
    public void saludoH3(View v) { reproducir(R.raw.sal_h3); }
    public void saludoH4(View v) { reproducir(R.raw.sal_h4); }
    public void saludoH5(View v) { reproducir(R.raw.sal_h5); }
    public void saludoH6(View v) { reproducir(R.raw.sal_h6); }

    //  SALUDOS PÚBLICO (6)
    public void saludoP1(View v) { reproducir(R.raw.sal_p1); }
    public void saludoP2(View v) { reproducir(R.raw.sal_p2); }
    public void saludoP3(View v) { reproducir(R.raw.sal_p3); }
    public void saludoP4(View v) { reproducir(R.raw.sal_p4); }
    public void saludoP5(View v) { reproducir(R.raw.sal_p5); }
    public void saludoP6(View v) { reproducir(R.raw.sal_p6); } */

    // Métodos legacy del XML original
    public void SaludoMujer(View v)   { mostrarMujer();   }
    public void SaludoHombre(View v)  { mostrarHombre();  }
    public void SaludoPublico(View v) { mostrarPublico(); }

    //  Reproductor
    private void reproducir(int rawId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        mediaPlayer = MediaPlayer.create(this, rawId);
        if (mediaPlayer != null) {
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
                mediaPlayer = null;
            });
        }
    }

    //  Pantalla completa
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) setFullScreen();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        setFullScreen();
    }

    private void setFullScreen() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);
    }

    //  Navegación
    public void VolVocales(View view) { onBackPressed(); }

    public void VMenu(View view) {
        startActivity(new Intent(this, MenuPrincipal.class));
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
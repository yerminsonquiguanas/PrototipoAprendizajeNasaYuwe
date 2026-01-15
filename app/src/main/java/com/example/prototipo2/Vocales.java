package com.example.prototipo2;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.content.res.Configuration;

public class Vocales extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocales);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN);
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // Mantener pantalla completa al rotar
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);
    }

    public void VolVocales(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }

    public void VMenu(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void VSencillas(View view) {
        Intent intent = new Intent(this, VocalesSencillas.class);
        startActivity(intent);
    }

    public void Valargadas(View view) {
        Intent intent = new Intent(this, VocalesLargas.class);
        startActivity(intent);
    }

    public void Vnalargadas(View view) {
        Intent intent = new Intent(this, VocalesNalargadas.class);
        startActivity(intent);
    }

    public void VNasales(View view) {
        Intent intent = new Intent(this, VocalesNasales.class);
        startActivity(intent);
    }

    public void VNinterruptas(View view) {
        Intent intent = new Intent(this, VocalesNinterruptas.class);
        startActivity(intent);
    }

    public void VInterruptas(View view) {
        Intent intent = new Intent(this, VocalesInterruptas.class);
        startActivity(intent);
    }

    public void VNaspiradas(View view) {
        Intent intent = new Intent(this, VocalesNaspiradas.class);
        startActivity(intent);
    }

    public void VAspiradas(View view) {
        Intent intent = new Intent(this, VocalesAspiradas.class);
        startActivity(intent);
    }
}
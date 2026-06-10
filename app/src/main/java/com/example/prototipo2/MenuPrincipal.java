package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

public class MenuPrincipal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_principal);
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

    public void Salir(View view) {
        Intent intent = new Intent(this, InicioPresentacion.class);
        startActivity(intent);
    }

    public void Vocales(View view) {
        Intent intent = new Intent(this, Vocales.class);
        startActivity(intent);
    }

    public void Alfabeto(View view) {
        Intent intent = new Intent(this, Alfabeto.class);
        startActivity(intent);
    }

    public void Juegos(View view) {
        Intent intent = new Intent(this, Juegos.class);
        startActivity(intent);
    }

    public void cuentos(View view) {
        Intent intent = new Intent(this, Cuentos.class);
        startActivity(intent);
    }

    public void Plantas(View view) {
        Intent intent = new Intent(this, Plantas.class);
        startActivity(intent);
    }

    public void Colores(View view) {
        Intent intent = new Intent(this, Colores.class);
        startActivity(intent);
    }

    public void Productos(View view) {
        Intent intent = new Intent(this, Productos.class);
        startActivity(intent);
    }

    public void Saludos(View view) {
        Intent intent = new Intent(this, Saludos.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }

    public void Animales(View view) {
        Intent intent = new Intent(this, Animales.class);
        startActivity(intent);
    }

    public void Numeros(View view) {
        Intent intent = new Intent(this, Numeros.class);
        startActivity(intent);
    }

    public void Meses(View view) {
        Intent intent = new Intent(this, Meses.class);
        startActivity(intent);
    }

    public void Tiempos(View view) {
        Intent intent = new Intent(this, Tiempos.class);
        startActivity(intent);
    }
}
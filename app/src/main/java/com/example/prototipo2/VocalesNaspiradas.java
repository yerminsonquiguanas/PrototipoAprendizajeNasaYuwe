package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class VocalesNaspiradas extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  DATOS DE LOS 8 EJEMPLOS
    private final String[] vocales = {
            "ãh",  "ẽh",  "ĩh",  "ũh",
            "ãh",  "ẽh",  "ĩh",  "ũh"
    };

    private final int[] coloresVocal = {
            0xFFC0392B,   // ãh → rojo
            0xFFAD1457,   // ẽh → rosa oscuro
            0xFFF57F17,   // ĩh → naranja
            0xFF1565C0,   // ũh → azul
            0xFFC0392B,
            0xFFAD1457,
            0xFFF57F17,
            0xFF1565C0
    };

    // Imagenes
    private final int[] imagenes = {
            R.drawable.vnaa_ej1,
            R.drawable.vnaa_ej2,
            R.drawable.vnaa_ej3,
            R.drawable.vnaa_ej4,
            R.drawable.vnaa_ej5,
            R.drawable.vnaa_ej6,
            R.drawable.vnaa_ej7,
            R.drawable.vnaa_ej8
    };

    // ── Palabras en Nasa Yuwe con vocal nasal aspirada ──
    // Ajusta con las palabras correctas de tu material
    private final String[] palabrasNasa = {
            "kãhpx",
            "khẽhe",
            "ĩhpa",
            "nxũhz",
            "phãhã",
            "pẽhy",
            "nus kĩh",
            "neejxũj"
    };

    // Ajusta con las traducciones correctas
    private final String[] traducciones = {
            "conejo",
            "descender",
            "disparar",
            "aguja",
            "toser",
            "pedir",
            "llover",
            "traer"
    };

    // ── Archivos de audio en res/raw/
    private final int[] audios = {
            R.raw.vnaa_ej1,
            R.raw.vnaa_ej2,
            R.raw.vnaa_ej3,
            R.raw.vnaa_ej4,
            R.raw.vnaa_ej5,
            R.raw.vnaa_ej6,
            R.raw.vnaa_ej7,
            R.raw.vnaa_ej8
    };

    private final int[] dotIds = {
            R.id.dot1, R.id.dot2, R.id.dot3, R.id.dot4,
            R.id.dot5, R.id.dot6, R.id.dot7, R.id.dot8
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocales_naspiradas);
        mostrarEjemplo(0);
    }

    //  Muestra el ejemplo en la posición indicada
    private void mostrarEjemplo(int idx) {
        indiceActual = idx;

        // Vocal con su color
        TextView tvVocal = findViewById(R.id.txtVocalActual);
        tvVocal.setText(vocales[idx]);
        tvVocal.setTextColor(coloresVocal[idx]);
        tvVocal.setBackgroundColor(coloresVocal[idx] & 0x22FFFFFF);

        // Imagen
        ((ImageView) findViewById(R.id.imgEjemplo)).setImageResource(imagenes[idx]);

        // Palabra Nasa Yuwe
        ((TextView) findViewById(R.id.txtPalabraNasa)).setText(palabrasNasa[idx]);

        // Traducción
        ((TextView) findViewById(R.id.txtTraduccion)).setText(traducciones[idx]);

        // Contador
        ((TextView) findViewById(R.id.txtContador)).setText((idx + 1) + " / " + imagenes.length);

        // Puntos indicadores
        for (int i = 0; i < dotIds.length; i++) {
            findViewById(dotIds[i]).setBackgroundColor(
                    i == idx ? 0xFFFFFFFF : 0x44FFFFFF
            );
        }

        // Habilitar / deshabilitar botones en extremos
        Button btnAnt = findViewById(R.id.buttonAnterior);
        Button btnSig = findViewById(R.id.buttonSiguiente);
        btnAnt.setEnabled(idx > 0);
        btnAnt.setAlpha(idx > 0 ? 1f : 0.35f);
        btnSig.setEnabled(idx < imagenes.length - 1);
        btnSig.setAlpha(idx < imagenes.length - 1 ? 1f : 0.35f);
    }

    //  Navegación entre ejemplos
    public void anteriorEjemplo(View view) {
        if (indiceActual > 0) mostrarEjemplo(indiceActual - 1);
    }

    public void siguienteEjemplo(View view) {
        if (indiceActual < imagenes.length - 1) mostrarEjemplo(indiceActual + 1);
    }

    //  Escuchar imagen y botón llaman al mismo método
    public void escucharActual(View view) {
        PlayVocal(audios[indiceActual]);
    }

    //  Botones de vocales superiores (sonido puro nasal aspirado)
    public void Vocal_a(View view) { PlayVocal(R.raw.vocaln_ah); }
    public void Vocal_e(View view) { PlayVocal(R.raw.vocaln_eh); }
    public void Vocal_i(View view) { PlayVocal(R.raw.vocaln_ih); }
    public void Vocal_o(View view) { PlayVocal(R.raw.vocaln_uh); }

    //  Reproductor de audio
    private void PlayVocal(int soundResourceId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        mediaPlayer = MediaPlayer.create(this, soundResourceId);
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

    //  Navegación de actividades
    public void VolVocales(View view) {
        startActivity(new Intent(this, Vocales.class));
    }

    public void VMenu(View view) {
        startActivity(new Intent(this, MenuPrincipal.class));
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }

    //  Liberar recursos
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
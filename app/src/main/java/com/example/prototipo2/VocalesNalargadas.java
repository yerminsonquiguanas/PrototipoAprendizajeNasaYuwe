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

public class VocalesNalargadas extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  DATOS DE LOS 8 EJEMPLOS
    //  Misma estructura que VocalesSencillas

    private final String[] vocales = {
            "ãa",  "ẽe",  "ĩi",  "ũu",
            "ãa",  "ẽe",  "ĩi",  "ũu"
    };

    private final int[] coloresVocal = {
            0xFFC0392B,   // ãa → rojo
            0xFFAD1457,   // ẽe → rosa oscuro
            0xFFF57F17,   // ĩi → naranja
            0xFF1565C0,   // ũu → azul
            0xFFC0392B,
            0xFFAD1457,
            0xFFF57F17,
            0xFF1565C0
    };

    // Imagenes drawable
    private final int[] imagenes = {
            R.drawable.vna_ej1,        // Khãas
            R.drawable.vna_ej2,         // ẽewẽ
            R.drawable.vna_ej3,        // ĩisx
            R.drawable.vna_ej4,    // ũus
            R.drawable.vna_ej5,        // tãaph
            R.drawable.vna_ej6,      // ẽekathẽ
            R.drawable.vna_ej7,           // ĩiç
            R.drawable.vna_ej8      // Kxthũus
    };

    // Palabras en Nasa Yuwe (tal como estaban en el XML original)
    private final String[] palabrasNasa = {
            "Khãas",
            "ẽewẽ",
            "ĩisx",
            "ũus",
            "tãaph",
            "ẽekathẽ",
            "ĩiç",
            "Kxthũus"
    };

    // Traducciones al español
    // Ajusta estas traducciones con las correctas en Nasa Yuwe
    private final String[] traducciones = {
            "ortiga",
            "estrella fugaz / cometa",
            "anciano",
            "corazón",
            "nube",
            "trueno",
            "naírz",
            "arco iris"
    };

    // audio mp3
    private final int[] audios = {
            R.raw.vna_1,
            R.raw.vna_2,
            R.raw.vna_3,
            R.raw.vna_4,
            R.raw.vna_5,
            R.raw.vna_6,
            R.raw.vna_7,
            R.raw.vna_8
    };

    // IDs de los puntos indicadores
    private final int[] dotIds = {
            R.id.dot1, R.id.dot2, R.id.dot3, R.id.dot4,
            R.id.dot5, R.id.dot6, R.id.dot7, R.id.dot8
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocales_nalargadas);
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

        // Habilitar / deshabilitar botones extremos
        Button btnAnt = findViewById(R.id.buttonAnterior);
        Button btnSig = findViewById(R.id.buttonSiguiente);
        btnAnt.setEnabled(idx > 0);
        btnAnt.setAlpha(idx > 0 ? 1f : 0.35f);
        btnSig.setEnabled(idx < imagenes.length - 1);
        btnSig.setAlpha(idx < imagenes.length - 1 ? 1f : 0.35f);
    }

    //  Navegación
    public void anteriorEjemplo(View view) {
        if (indiceActual > 0) mostrarEjemplo(indiceActual - 1);
    }

    public void siguienteEjemplo(View view) {
        if (indiceActual < imagenes.length - 1) mostrarEjemplo(indiceActual + 1);
    }

    //  Escuchar — imagen y botón llaman al mismo método
    public void escucharActual(View view) {
        PlayVocal(audios[indiceActual]);
    }

    //  Botones de vocales superiores (sonido puro de la vocal)
    public void Vocal_a(View view) { PlayVocal(R.raw.vocal_aa); }
    public void Vocal_e(View view) { PlayVocal(R.raw.vocal_ee); }
    public void Vocal_i(View view) { PlayVocal(R.raw.vocal_ii); }
    public void Vocal_o(View view) { PlayVocal(R.raw.vocal_uu); }

    // Métodos legacy del XML original (mantenidos por compatibilidad)
    public void Vocala1(View view)  { PlayVocal(R.raw.vna_1);}
    public void Vocale1(View view)  { PlayVocal(R.raw.vna_2);}
    public void Vocali1(View view)  { PlayVocal(R.raw.vna_3);}
    public void Vocal1o(View view)  { PlayVocal(R.raw.vna_4);}
    public void Vocala2(View view)  { PlayVocal(R.raw.vna_5);}
    public void Vocale2(View view)  { PlayVocal(R.raw.vna_6);}
    public void Vocali2(View view)  { PlayVocal(R.raw.vna_7);}
    public void Vocalo2(View view)  { PlayVocal(R.raw.vna_8);}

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
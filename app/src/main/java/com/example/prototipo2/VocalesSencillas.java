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

public class VocalesSencillas extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  DATOS DE LOS 8 EJEMPLOS
    private final String[] vocales      = { "a",  "e",   "i",   "u",   "a",   "e",  "i",   "u"   };
    private final int[]    imagenes     = {
            R.drawable.perro,
            R.drawable.hoja,
            R.drawable.fuego,
            R.drawable.serpiente,
            R.drawable.guama,
            R.drawable.maicera,
            R.drawable.tu,
            R.drawable.aguacate
    };
    private final String[] palabrasNasa = { "alku", "eç",  "ipx", "ul",  "afx", "eh", "idx", "uhçe" };
    private final String[] traducciones = { "perro","hoja","fuego","serpiente","guama","maíz","persona","aguacate" };
    private final int[]    audios       = {
            R.raw.alku,
            R.raw.ec,
            R.raw.ipx,
            R.raw.ul,
            R.raw.afx,
            R.raw.eh,
            R.raw.idx,
            R.raw.uhce
    };

    // Colores por vocal para txtVocalActual
    private final int[] coloresVocal = {
            0xFFC0392B,  // a - rojo
            0xFFAD1457,  // e - rosa
            0xFFAD1457,  // e → i usamos mismo
            0xFF1565C0,  // u - azul
            0xFFC0392B,  // a
            0xFFAD1457,  // e
            0xFFF57F17,  // i - amarillo oscuro
            0xFF1565C0   // u
    };

    // IDs de los puntos indicadores
    private final int[] dotIds = {
            R.id.dot1, R.id.dot2, R.id.dot3, R.id.dot4,
            R.id.dot5, R.id.dot6, R.id.dot7, R.id.dot8
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocales_sencillas);
        mostrarEjemplo(0);
    }

    //  Navegar al ejemplo por índice
    private void mostrarEjemplo(int idx) {
        indiceActual = idx;

        ((TextView)   findViewById(R.id.txtVocalActual)).setText(vocales[idx]);
        ((TextView)   findViewById(R.id.txtVocalActual)).setTextColor(coloresVocal[idx]);
        ((ImageView)  findViewById(R.id.imgEjemplo)).setImageResource(imagenes[idx]);
        ((TextView)   findViewById(R.id.txtPalabraNasa)).setText(palabrasNasa[idx]);
        ((TextView)   findViewById(R.id.txtTraduccion)).setText(traducciones[idx]);
        ((TextView)   findViewById(R.id.txtContador)).setText((idx + 1) + " / " + imagenes.length);

        // Actualizar puntos indicadores
        for (int i = 0; i < dotIds.length; i++) {
            View dot = findViewById(dotIds[i]);
            dot.setBackgroundColor(i == idx ? 0xFFFFFFFF : 0x55FFFFFF);
        }

        // Habilitar / deshabilitar botones en extremos
        findViewById(R.id.buttonAnterior).setEnabled(idx > 0);
        ((Button) findViewById(R.id.buttonAnterior)).setAlpha(idx > 0 ? 1f : 0.4f);
        findViewById(R.id.buttonSiguiente).setEnabled(idx < imagenes.length - 1);
        ((Button) findViewById(R.id.buttonSiguiente)).setAlpha(idx < imagenes.length - 1 ? 1f : 0.4f);
    }

    //  Botones navegación
    public void anteriorEjemplo(View view) {
        if (indiceActual > 0) {
            mostrarEjemplo(indiceActual - 1);
        }
    }

    public void siguienteEjemplo(View view) {
        if (indiceActual < imagenes.length - 1) {
            mostrarEjemplo(indiceActual + 1);
        }
    }

    // Botón 🔊 Escuchar dentro de la tarjeta
    public void escucharActual(View view) {
        PlayVocal(audios[indiceActual]);
    }

    //  Botones de vocales superiores (reproducen la vocal)
    public void Vocal_a(View view) { PlayVocal(R.raw.vocal_a); }
    public void Vocal_e(View view) { PlayVocal(R.raw.vocal_e); }
    public void Vocal_i(View view) { PlayVocal(R.raw.vocal_i); }
    public void Vocal_o(View view) { PlayVocal(R.raw.vocal_u); }

    //  Métodos legacy (mantenidos por compatibilidad)
    public void Vocala1(View view)  { PlayVocal(R.raw.alku); }
    public void Vocale1(View view)  { PlayVocal(R.raw.ec);   }
    public void Vocali1(View view)  { PlayVocal(R.raw.ipx);  }
    public void Vocal1o(View view)  { PlayVocal(R.raw.ul);   }
    public void Vocala2(View view)  { PlayVocal(R.raw.afx);  }
    public void Vocale2(View view)  { PlayVocal(R.raw.eh);   }
    public void Vocali2(View view)  { PlayVocal(R.raw.idx);  }
    public void Vocalo2(View view)  { PlayVocal(R.raw.uhce); }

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

    //  Navegación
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
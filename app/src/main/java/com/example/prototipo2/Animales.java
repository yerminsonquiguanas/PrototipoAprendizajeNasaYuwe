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

public class Animales extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  DATOS DE LOS 12 ANIMALES
    private final String[] nasaYuwe = {
            "jiba",    "misx",    "atalx",   "Kuçxi",
            "yuwe'sx", "fxiç",    "piisxa",  "tub",
            "kapla",   "sxuma",   "Kaça",    "çxavxi"
    };

    // Ajusta las traducciones correctas al español
    private final String[] espanol = {
            "Caballo",   "Gato",    "Gallina",     "Cerdo",
            "Pato", "Cuy",  "Oveja",  "Paloma",
            "Cabra",    "Ardilla",   "Cusumbo",     "Venado"
    };

    // Emoji representativo de cada animal (columna izquierda)
    private final String[] emojis = {
            "🐴", "🐱", "🐔", "🐷",
            "🦆", "🐭", "🐑", "🕊️",
            "🐐", "🐿️", "🦝", "🦌"
    };

    // Imágenes en res/drawable/
    private final int[] imagenes = {
            R.drawable.anim_jiba,
            R.drawable.anim_misx,
            R.drawable.anim_atalx,
            R.drawable.anim_kucxi,
            R.drawable.anim_yuwex,
            R.drawable.anim_fxic,
            R.drawable.anim_piisxa,
            R.drawable.anim_tub,
            R.drawable.anim_kapla,
            R.drawable.anim_sxuma,
            R.drawable.anim_kaca,
            R.drawable.anim_cxavxi
    };

    //Audios en res/raw/
   /* private final int[] audios = {
            R.raw.anim_jiba,
            R.raw.anim_misx,
            R.raw.anim_atalx,
            R.raw.anim_kucxi,
            R.raw.anim_yuwesx,
            R.raw.anim_fxic,
            R.raw.anim_piisxa,
            R.raw.anim_tub,
            R.raw.anim_kapla,
            R.raw.anim_sxuma,
            R.raw.anim_kaca,
            R.raw.anim_cxavxi
    };*/

    // IDs de los 12 puntos indicadores
    private final int[] dotIds = {
            R.id.dot1,  R.id.dot2,  R.id.dot3,  R.id.dot4,
            R.id.dot5,  R.id.dot6,  R.id.dot7,  R.id.dot8,
            R.id.dot9,  R.id.dot10, R.id.dot11, R.id.dot12
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animales);
        mostrarAnimal(0);
    }

    //  Muestra el animal en la posición indicada
    private void mostrarAnimal(int idx) {
        indiceActual = idx;

        // Emoji columna izquierda
        ((TextView) findViewById(R.id.txtEmojiAnimal)).setText(emojis[idx]);

        // Imagen central
        ((ImageView) findViewById(R.id.imgAnimal)).setImageResource(imagenes[idx]);

        // Nombre en Nasa Yuwe
        ((TextView) findViewById(R.id.txtNombreNasa)).setText(nasaYuwe[idx]);

        // Nombre en español
        ((TextView) findViewById(R.id.txtNombreEspanol)).setText(espanol[idx]);

        // Contador
        ((TextView) findViewById(R.id.txtContador)).setText(
                (idx + 1) + " / " + imagenes.length);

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

    //  Navegación
    public void anteriorAnimal(View view) {
        if (indiceActual > 0) mostrarAnimal(indiceActual - 1);
    }

    public void siguienteAnimal(View view) {
        if (indiceActual < imagenes.length - 1) mostrarAnimal(indiceActual + 1);
    }

    //  Escuchar — imagen y botón llaman al mismo método
    public void escucharAnimal(View view) {
        //PlayAnimal(audios[indiceActual]);
    }

    //  Reproductor de audio
    private void PlayAnimal(int soundResourceId) {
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
    public void VolVocales(View view) { onBackPressed(); }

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
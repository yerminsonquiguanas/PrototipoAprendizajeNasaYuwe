package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

public class Colores extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int audioActual = -1;

    //  DATOS DE LOS 11 COLORES
    //  { español, Nasa Yuwe, color hex, audio raw }

    private final String[] espanol = {
            "Amarillo", "Azul",   "Rojo",    "Verde",
            "Gris",     "Negro",  "Naranja", "Morado",
            "Marrón",   "Blanco", "Rosado"
    };

    private final String[] nasaYuwe = {
            "Sxkitx", "Ẽeçem",   "Beh",  "Çeenx",
            "Tuhme",   "Khũçx", "Lem",    "Ka'k Kite",
            "Wa'k",  "Çxihme", "Be'çxa"
    };

    // Colores reales de cada círculo
    private final int[] colores = {
            Color.parseColor("#FFD600"),   // Amarillo
            Color.parseColor("#039BE5"),   // Azul
            Color.parseColor("#FF1744"),   // Rojo
            Color.parseColor("#76FF03"),   // Verde
            Color.parseColor("#B0BEC5"),   // Gris
            Color.parseColor("#212121"),   // Negro
            Color.parseColor("#FF6D00"),   // Naranja
            Color.parseColor("#6A1B9A"),   // Morado
            Color.parseColor("#6D4C41"),   // Marrón
            Color.parseColor("#FAFAFA"),   // Blanco
            Color.parseColor("#F06292")    // Rosado
    };

    // Audios en res/raw/
    private final int[] audios = {
            R.raw.color_amarillo,
            R.raw.color_azul,
            R.raw.color_rojo,
            R.raw.color_verde,
            R.raw.color_gris,
            R.raw.color_negro,
            R.raw.color_naranja,
            R.raw.color_morado,
            R.raw.color_marron,
            R.raw.color_blanco,
            R.raw.color_rosado
    };

    // IDs de los círculos (View) en el XML
    private final int[] circuloIds = {
            R.id.circulo1,  R.id.circulo2,  R.id.circulo3,  R.id.circulo4,
            R.id.circulo5,  R.id.circulo6,  R.id.circulo7,  R.id.circulo8,
            R.id.circulo9,  R.id.circulo10, R.id.circulo11
    };

    // IDs de las cards (LinearLayout) para resaltar
    private final int[] cardIds = {
            R.id.cardColor1,  R.id.cardColor2,  R.id.cardColor3,  R.id.cardColor4,
            R.id.cardColor5,  R.id.cardColor6,  R.id.cardColor7,  R.id.cardColor8,
            R.id.cardColor9,  R.id.cardColor10, R.id.cardColor11
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colores);

        // Aplicar el color real a cada círculo
        for (int i = 0; i < circuloIds.length; i++) {
            aplicarColorCirculo(circuloIds[i], colores[i]);
        }
    }

    //  Aplica el color al drawable oval del círculo
    private void aplicarColorCirculo(int viewId, int color) {
        View circulo = findViewById(viewId);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.OVAL);
        drawable.setColor(color);
        drawable.setStroke(4, Color.WHITE);
        circulo.setBackground(drawable);
    }

    //  Selecciona un color: actualiza tarjeta, resalta y reproduce
    private void seleccionarColor(int idx) {
        // Actualizar tarjeta superior
        aplicarColorCirculo(R.id.circuloGrande, colores[idx]);
        ((TextView) findViewById(R.id.txtColorEspanol)).setText(espanol[idx]);
        ((TextView) findViewById(R.id.txtColorNasa)).setText(nasaYuwe[idx]);

        // Resaltar card activa (borde blanco) y quitar las demás
        for (int i = 0; i < cardIds.length; i++) {
            View card = findViewById(cardIds[i]);
            if (i == idx) {
                card.setBackgroundColor(0x33FFFFFF); // resalte semitransparente
            } else {
                card.setBackgroundColor(0x00000000); // transparente
            }
        }

        // Guardar y reproducir audio
        audioActual = idx;
        //PlayColor(audios[idx]);
    }

    //  Métodos onClick llamados desde el XML
    public void Color1(View v)  { seleccionarColor(0);  }
    public void Color2(View v)  { seleccionarColor(1);  }
    public void Color3(View v)  { seleccionarColor(2);  }
    public void Color4(View v)  { seleccionarColor(3);  }
    public void Color5(View v)  { seleccionarColor(4);  }
    public void Color6(View v)  { seleccionarColor(5);  }
    public void Color7(View v)  { seleccionarColor(6);  }
    public void Color8(View v)  { seleccionarColor(7);  }
    public void Color9(View v)  { seleccionarColor(8);  }
    public void Color10(View v) { seleccionarColor(9);  }
    public void Color11(View v) { seleccionarColor(10); }

    // Botón 🔊 de la tarjeta — repite el último audio
    public void escucharColor(View v) {
        //if (audioActual >= 0) PlayColor(audios[audioActual]);
    }

    //  Reproductor de audio
    private void PlayColor(int soundResourceId) {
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
    public void VolMenu(View view) { onBackPressed(); }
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
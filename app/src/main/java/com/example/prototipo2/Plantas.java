package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Plantas extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  PLANTAS

    private final String[] nasaYuwe = {
            "Bu'çx", "Çba'w", "Eçx ãwã ziç", "Luuta",
            "Neklu",   "Khãas",   "Pisxaa jxuth",    "Bahç na'na",
            "Ẽsx", "Wẽhnx", "Paiku","Çxayu’ç"
    };

    private final String[] espanol = {
            "Botoncillo", "Barbasco", "Yerba mora", "Ruda",
            "Tomillo", "Ortiga", "Yerba chivo", "Aloe vera",
            "Coca", "Tabaco",   "Paico", "Alegría"
    };

   // Imágenes en res/drawable/
    private final int[] imagenes = {
            R.drawable.planta_botoncillo,
            R.drawable.planta_barbasco,
            R.drawable.planta_yerbamora,
            R.drawable.planta_ruda,
            R.drawable.planta_tomillo,
            R.drawable.planta_ortiga,
            R.drawable.planta_yerbachivo,
            R.drawable.planta_aloevera,
            R.drawable.planta_coca,
            R.drawable.planta_tabaco,
            R.drawable.planta_paico,
            R.drawable.planta_alegria
    };

    //Audios en res/raw/
    private final int[] audios = {
            R.raw.planta_botoncillo,
            R.raw.planta_barbasco,
            R.raw.planta_yerbamora,
            R.raw.planta_ruda,
            R.raw.planta_tomillo,
            R.raw.planta_ortiga,
            R.raw.planta_yerbachivo,
            R.raw.planta_aloevera,
            R.raw.planta_coca,
            R.raw.planta_tabaco,
            R.raw.planta_paico,
            R.raw.planta_alegria
    };

    // IDs de los 12 puntos indicadores
    private final int[] dotIds = {
            R.id.dot1,  R.id.dot2,  R.id.dot3,  R.id.dot4,
            R.id.dot5,  R.id.dot6,  R.id.dot7,  R.id.dot8,
            R.id.dot9,  R.id.dot10, R.id.dot11, R.id.dot12
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plantas);
        mostrarArbol(0);
    }

    //  Aplica recorte circular a la ImageView usando un drawable oval
    private void aplicarRecorteCircular(ImageView imgView) {
        GradientDrawable clip = new GradientDrawable();
        clip.setShape(GradientDrawable.OVAL);
        clip.setColor(0xFFFFFFFF);
        // El recorte circular se logra con el fondo oval + clipToOutline en API 21+
        imgView.setClipToOutline(true);
        imgView.setOutlineProvider(new android.view.ViewOutlineProvider() {
            @Override
            public void getOutline(View view, android.graphics.Outline outline) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            }
        });
    }

    //  Muestra el árbol en la posición indicada
    private void mostrarArbol(int idx) {
        indiceActual = idx;

        // Número (columna izquierda)
        ((TextView) findViewById(R.id.txtNumeroArbol)).setText(
                String.valueOf(idx + 1));

        // Imagen con recorte circular
        ImageView img = findViewById(R.id.imgArbol);
        //img.setImageResource(imagenes[idx]);
        aplicarRecorteCircular(img);

        // Nombre Nasa Yuwe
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
    public void anteriorArbol(View view) {
        if (indiceActual > 0) mostrarArbol(indiceActual - 1);
    }

    public void siguienteArbol(View view) {
        if (indiceActual < imagenes.length - 1) mostrarArbol(indiceActual + 1);
    }

    //  Escuchar — imagen y botón llaman al mismo método
    public void escucharArbol(View view) {
        PlayArbol(audios[indiceActual]);
    }

    // Métodos legacy compatibles (por si los usas en algún lugar)
    public void Arbol1(View v)  { mostrarArbol(0);  }
    public void Arbol2(View v)  { mostrarArbol(1);  }
    public void Arbol3(View v)  { mostrarArbol(2);  }
    public void Arbol4(View v)  { mostrarArbol(3);  }
    public void Arbol5(View v)  { mostrarArbol(4);  }
    public void Arbol6(View v)  { mostrarArbol(5);  }
    public void Arbol7(View v)  { mostrarArbol(6);  }
    public void Arbol8(View v)  { mostrarArbol(7);  }
    public void Arbol9(View v)  { mostrarArbol(8);  }
    public void Arbol10(View v) { mostrarArbol(9);  }
    public void Arbol11(View v) { mostrarArbol(10); }
    public void Arbol12(View v) { mostrarArbol(11); }

    //  Reproductor de audio
    private void PlayArbol(int soundResourceId) {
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
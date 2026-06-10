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

public class Productos extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int indiceActual = 0;

    //  DATOS DE LOS 12 PRODUCTOS
    private final String[] nasaYuwe = {
            "Nxaa",       "Plaad",      "Fxtũ nxinx", "Lximun",
            "Akhus",      "Ã's",        "Ape",        "Spuulxa",
            "Me'suk",     "Nxusxa",     "Knenxũ",     "Ãwã"
    };

    private final String[] espanol = {
            "Yuca",       "Plátano",    "Café",       "Limón",
            "Ajos",       "Arracacha",  "Zapallo",    "Cebolla",
            "Cilantro",   "Caña",       "Guineo",     "Ají"
    };

    //Imágenes en res/drawable/
    private final int[] imagenes = {
            R.drawable.prod_yuca,
            R.drawable.prod_platano,
            R.drawable.prod_cafe,
            R.drawable.prod_limon,
            R.drawable.prod_ajos,
            R.drawable.prod_arracacha,
            R.drawable.prod_zapallo,
            R.drawable.prod_cebolla,
            R.drawable.prod_cilantro,
            R.drawable.prod_cana,
            R.drawable.prod_guineo,
            R.drawable.prod_aji
    };

    // Audios en res/raw/
   private final int[] audios = {
            R.raw.prod_yuca,
            R.raw.prod_platano,
            R.raw.prod_cafe,
            R.raw.prod_limon,
            R.raw.prod_ajos,
            R.raw.prod_arracacha,
            R.raw.prod_zapallo,
            R.raw.prod_cebolla,
            R.raw.prod_cilantro,
            R.raw.prod_cana,
            R.raw.prod_guineo,
            R.raw.prod_aji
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
        setContentView(R.layout.activity_productos);
        mostrarProducto(0);
    }

    //  Muestra el producto en la posición indicada
    private void mostrarProducto(int idx) {
        indiceActual = idx;

        // Número del producto (columna izquierda)
        ((TextView) findViewById(R.id.txtNumeroProducto)).setText(
                String.valueOf(idx + 1));

        // Imagen dentro del rombo
        ((ImageView) findViewById(R.id.imgProducto)).setImageResource(imagenes[idx]);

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
    public void anteriorProducto(View view) {
        if (indiceActual > 0) mostrarProducto(indiceActual - 1);
    }

    public void siguienteProducto(View view) {
        if (indiceActual < imagenes.length - 1) mostrarProducto(indiceActual + 1);
    }

    //  Escuchar imagen y botón llaman al mismo método
    public void escucharProducto(View view) {
        PlayProducto(audios[indiceActual]);
    }

    //  Métodos onClick legacy del XML anterior (compatibilidad)
    public void Producto1(View v)  { mostrarProducto(0);  }
    public void Producto2(View v)  { mostrarProducto(1);  }
    public void Producto3(View v)  { mostrarProducto(2);  }
    public void Producto4(View v)  { mostrarProducto(3);  }
    public void Producto5(View v)  { mostrarProducto(4);  }
    public void Producto6(View v)  { mostrarProducto(5);  }
    public void Producto7(View v)  { mostrarProducto(6);  }
    public void Producto8(View v)  { mostrarProducto(7);  }
    public void Producto9(View v)  { mostrarProducto(8);  }
    public void Producto10(View v) { mostrarProducto(9);  }
    public void Producto11(View v) { mostrarProducto(10); }
    public void Producto12(View v) { mostrarProducto(11); }

    //  Reproductor de audio
    private void PlayProducto(int soundResourceId) {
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
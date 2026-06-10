package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

public class Numeros extends AppCompatActivity {

    // MediaPlayer para audios desde res/raw
    private MediaPlayer mediaPlayer;

    // Sección actualmente visible
    private int seccionActual = 1;  // 1=1-20 | 2=Decenas | 3=Centenas

    //  DATOS — SECCIÓN 1: del 1 al 20
    private final int[] idsSeccion1 = {
            R.id.num1,  R.id.num2,  R.id.num3,  R.id.num4,  R.id.num5,
            R.id.num6,  R.id.num7,  R.id.num8,  R.id.num9,  R.id.num10,
            R.id.num11, R.id.num12, R.id.num13, R.id.num14, R.id.num15,
            R.id.num16, R.id.num17, R.id.num18, R.id.num19, R.id.num20
    };
    private final String[] numerosTexto1 = {
            "1","2","3","4","5","6","7","8","9","10",
            "11","12","13","14","15","16","17","18","19","20"
    };
    private final String[] nombresNasaYuwe1 = {
            "Teeçx","Je'z","Tek","Pahz","Tahç",
            "Setx","Sa't","Tawn","Kheb","Kseba",
            "Kseba teeçx","Kseba je'z","Kseba tek","Kseba pahz","Kseba tahç",
            "Kseba setx","Kseba sa't","Kseba tawn","Kseba kheb","Jeba"
    };
    // Nombres de los archivos en res/raw
    private final String[] rawNombres1 = {
            "num_1","num_2","num_3","num_4","num_5",
            "num_6","num_7","num_8","num_9","num_10",
            "num_11","num_12","num_13","num_14","num_15",
            "num_16","num_17","num_18","num_19","num_20"
    };
    // Colores originales para restaurar celda al deseleccionar
    private final int[] colores1 = {
            0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,
            0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,
            0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,
            0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7
    };
    private int celdaActivaSeccion1 = -1;

    //  DATOS — SECCIÓN 2: Decenas
    private final int[] idsSeccion2 = {
            R.id.dec10, R.id.dec20, R.id.dec30, R.id.dec40, R.id.dec50,
            R.id.dec60, R.id.dec70, R.id.dec80, R.id.dec90, R.id.dec100
    };
    private final String[] numerosTexto2 = {
            "10","20","30","40","50","60","70","80","90","100"
    };
    private final String[] nombresNasaYuwe2 = {
            "Kseba","Je'ba","Teba","Paba","Taba",
            "Seba","Sa'ba","Tawba","Kheba","Eçxkahn"
    };
    private final String[] rawNombres2 = {
            "dec_10","dec_20","dec_30","dec_40","dec_50",
            "dec_60","dec_70","dec_80","dec_90","dec_100"
    };
    private final int[] colores2 = {
            0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,
            0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFF2E7D32
    };
    private int celdaActivaSeccion2 = -1;

    //  DATOS — SECCIÓN 3: Centenas
    private final int[] idsSeccion3 = {
            R.id.cen100, R.id.cen200, R.id.cen300, R.id.cen400, R.id.cen500,
            R.id.cen600, R.id.cen700, R.id.cen800, R.id.cen900, R.id.cen1000
    };
    private final String[] numerosTexto3 = {
            "100","200","300","400","500","600","700","800","900","1000"
    };
    private final String[] nombresNasaYuwe3 = {
            "Eçxkahn","Je'kahn","Tekahn","Pakahn","Takahn",
            "Sekahn","Sa'kahn","Tawkahn","Khekahn","Pkhab"
    };
    private final String[] rawNombres3 = {
            "cen_100","cen_200","cen_300","cen_400","cen_500",
            "cen_600","cen_700","cen_800","cen_900","cen_1000"
    };
    private final int[] colores3 = {
            0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,0xFFC8E6C9,
            0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFFA5D6A7,0xFF2E7D32
    };
    private int celdaActivaSeccion3 = -1;

    //  onCreate
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numeros);

        // Listeners de pestañas
        findViewById(R.id.tabNumeros1a20).setOnClickListener(v -> cambiarSeccion(1));
        findViewById(R.id.tabDecenas).setOnClickListener(v -> cambiarSeccion(2));
        findViewById(R.id.tabCentenas).setOnClickListener(v -> cambiarSeccion(3));

        // Listeners celdas — Sección 1
        for (int i = 0; i < idsSeccion1.length; i++) {
            final int idx = i;
            findViewById(idsSeccion1[i]).setOnClickListener(v -> {
                resaltarCelda(idsSeccion1, colores1, idx, 1);
                mostrarEnTarjeta(numerosTexto1[idx], nombresNasaYuwe1[idx]);
                reproducirAudio(rawNombres1[idx]);
            });
        }

        // Listeners celdas — Sección 2
        for (int i = 0; i < idsSeccion2.length; i++) {
            final int idx = i;
            findViewById(idsSeccion2[i]).setOnClickListener(v -> {
                resaltarCelda(idsSeccion2, colores2, idx, 2);
                mostrarEnTarjeta(numerosTexto2[idx], nombresNasaYuwe2[idx]);
                reproducirAudio(rawNombres2[idx]);
            });
        }

        // Listeners celdas — Sección 3
        for (int i = 0; i < idsSeccion3.length; i++) {
            final int idx = i;
            findViewById(idsSeccion3[i]).setOnClickListener(v -> {
                resaltarCelda(idsSeccion3, colores3, idx, 3);
                mostrarEnTarjeta(numerosTexto3[idx], nombresNasaYuwe3[idx]);
                reproducirAudio(rawNombres3[idx]);
            });
        }

        // Listener botón Escuchar (repite el audio de la tarjeta actual)
        findViewById(R.id.buttonEscuchar).setOnClickListener(v -> repetirAudioActual());
    }

    //  Muestra número y nombre en la tarjeta grande
    private void mostrarEnTarjeta(String numero, String nombre) {
        ((TextView) findViewById(R.id.txtNumeroGrande)).setText(numero);
        ((TextView) findViewById(R.id.txtNombreNumero)).setText(
                "\u201c" + nombre + "\u201d");
    }

    //  Resalta celda seleccionada y restaura las demás
    private void resaltarCelda(int[] ids, int[] colores, int indice, int seccion) {
        // Restaurar todas las celdas de esta sección
        for (int i = 0; i < ids.length; i++) {
            TextView tv = findViewById(ids[i]);
            tv.setBackgroundColor(colores[i]);
            // Restaurar color de texto: blanco si era verde oscuro (100 y 1000), sino verde
            tv.setTextColor(colores[i] == 0xFF2E7D32 ? 0xFFFFFFFF : 0xFF1B5E20);
        }
        // Resaltar la celda tocada
        TextView celdaActiva = findViewById(ids[indice]);
        celdaActiva.setBackgroundColor(0xFF1B5E20);
        celdaActiva.setTextColor(0xFFFFFFFF);

        // Guardar índice activo por sección
        switch (seccion) {
            case 1: celdaActivaSeccion1 = indice; break;
            case 2: celdaActivaSeccion2 = indice; break;
            case 3: celdaActivaSeccion3 = indice; break;
        }
    }

    //  Reproducir audio
    private String ultimoAudioRaw = "";

    private void reproducirAudio(String nombreRaw) {
        ultimoAudioRaw = nombreRaw;
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
            // Obtener el ID del recurso raw dinámicamente por nombre
            int resId = getResources().getIdentifier(nombreRaw, "raw", getPackageName());
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(this, resId);
                if (mediaPlayer != null) {
                    mediaPlayer.setOnCompletionListener(mp -> {
                        mp.release();
                        mediaPlayer = null;
                    });
                    mediaPlayer.start();
                }
            }

            // Cuando agregues los audios, funcionará automáticamente
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Repite el último audio reproducido (botón Escuchar)
    private void repetirAudioActual() {
        if (!ultimoAudioRaw.isEmpty()) {
            reproducirAudio(ultimoAudioRaw);
        }
    }

    //  Cambiar sección desde pestaña
    private void cambiarSeccion(int nueva) {
        seccionActual = nueva;

        // Mostrar/ocultar cuadrículas
        findViewById(R.id.gridSeccion1).setVisibility(nueva == 1 ? View.VISIBLE : View.GONE);
        findViewById(R.id.gridSeccion2).setVisibility(nueva == 2 ? View.VISIBLE : View.GONE);
        findViewById(R.id.gridSeccion3).setVisibility(nueva == 3 ? View.VISIBLE : View.GONE);

        // Actualizar estilo de pestañas
        int[] tabIds = {R.id.tabNumeros1a20, R.id.tabDecenas, R.id.tabCentenas};
        for (int i = 0; i < tabIds.length; i++) {
            TextView tab = (TextView) findViewById(tabIds[i]);
            if (i + 1 == nueva) {
                tab.setBackgroundColor(0xFF2E7D32);
                tab.setTextColor(0xFFFFFFFF);
            } else {
                tab.setBackgroundColor(0xFF388E3C);
                tab.setTextColor(0xFFC8E6C9);
            }
        }

        // Actualizar título
        String titulo;
        switch (nueva) {
            case 2: titulo = "Decenas (de 10 en 10)";     break;
            case 3: titulo = "Centenas (de 100 en 100)";  break;
            default: titulo = "Números del 1 al 20";      break;
        }
        ((TextView) findViewById(R.id.txtTituloSeccion)).setText(titulo);

        // Limpiar tarjeta al cambiar sección
        ((TextView) findViewById(R.id.txtNumeroGrande)).setText("—");
        ((TextView) findViewById(R.id.txtNombreNumero)).setText("Toca un número");
        ultimoAudioRaw = "";
    }
    //  Navegación de actividades
    public void Vomenu(View view) {
        onBackPressed();
    }

    public void VMenu(View view) {
        startActivity(new Intent(this, MenuPrincipal.class));
        finish();
    }

    public void Cerrar(View view) {
        finishAffinity();
    }

    //  Liberar MediaPlayer al salir
    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }

    @Override
    protected void onPause() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        super.onPause();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            ocultarSistema();
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        ocultarSistema();
    }

    private void ocultarSistema() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
        );
    }
}
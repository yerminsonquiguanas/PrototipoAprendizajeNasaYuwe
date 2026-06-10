package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

public class Tiempos extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private String ultimoAudio = "";

    // IDs de todas las celdas (mismo orden que el XML)
    private final int[] todasLasCeldas = {
            R.id.btnManana, R.id.btnTarde, R.id.btnNoche,
            R.id.btnAyer, R.id.btnHoy, R.id.btnMananaD,
            R.id.btnAnteayer, R.id.btnPasadoManana,
            R.id.btnSemanaPasada, R.id.btnSemana, R.id.btnSemanaProxima,
            R.id.btnAnoPasado, R.id.btnAno, R.id.btnAnoProximo,
            R.id.btnFuturo
    };

    // Colores originales de cada celda (mismo orden)
    private final int[] coloresFondo = {
            0xFFC8E6C9, 0xFFC8E6C9, 0xFFC8E6C9,  // Mañana, Tarde, Noche
            0xFFA5D6A7, 0xFF2E7D32, 0xFFA5D6A7,  // Ayer, Hoy, Mañana(día)
            0xFFC8E6C9, 0xFFC8E6C9,              // Anteayer, Pasado mañana
            0xFFA5D6A7, 0xFF2E7D32, 0xFFA5D6A7,  // Sem.pasada, Semana, Sem.próxima
            0xFFA5D6A7, 0xFF2E7D32, 0xFFA5D6A7,  // Año pasado, Año, Año próximo
            0xFFC8E6C9                            // Futuro
    };

    private final int[] coloresTexto = {
            0xFF1B5E20, 0xFF1B5E20, 0xFF1B5E20,
            0xFF1B5E20, 0xFFFFFFFF, 0xFF1B5E20,
            0xFF1B5E20, 0xFF1B5E20,
            0xFF1B5E20, 0xFFFFFFFF, 0xFF1B5E20,
            0xFF1B5E20, 0xFFFFFFFF, 0xFF1B5E20,
            0xFF1B5E20
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tiempos);
    }

    //  Métodos llamados desde android:onClick en el XML

    public void Manana(View v) {
        resaltarCelda(R.id.btnManana);
        reproducirAudio("tiempo_manana");
    }

    public void Tarde(View v) {
        resaltarCelda(R.id.btnTarde);
        reproducirAudio("tiempo_tarde");
    }

    public void Noche(View v) {
        resaltarCelda(R.id.btnNoche);
        reproducirAudio("tiempo_noche");
    }

    public void Hoy(View v) {
        resaltarCelda(R.id.btnHoy);
        reproducirAudio("tiempo_hoy");
    }

    public void Ayer(View v) {
        resaltarCelda(R.id.btnAyer);
        reproducirAudio("tiempo_ayer");
    }

    public void MananaD(View v) {
        resaltarCelda(R.id.btnMananaD);
        reproducirAudio("tiempo_manana_dia");
    }

    public void Anteayer(View v) {
        resaltarCelda(R.id.btnAnteayer);
        reproducirAudio("tiempo_anteayer");
    }

    public void PasadoManana(View v) {
        resaltarCelda(R.id.btnPasadoManana);
        reproducirAudio("tiempo_pasado_manana");
    }

    public void Semana(View v) {
        resaltarCelda(R.id.btnSemana);
        reproducirAudio("tiempo_semana");
    }

    public void SemanaPasada(View v) {
        resaltarCelda(R.id.btnSemanaPasada);
        reproducirAudio("tiempo_semana_pasada");
    }

    public void SemanaProxima(View v) {
        resaltarCelda(R.id.btnSemanaProxima);
        reproducirAudio("tiempo_semana_proxima");
    }

    public void Ano(View v) {
        resaltarCelda(R.id.btnAno);
        reproducirAudio("tiempo_ano");
    }

    public void AnoPasado(View v) {
        resaltarCelda(R.id.btnAnoPasado);
        reproducirAudio("tiempo_ano_pasado");
    }

    public void AnoProximo(View v) {
        resaltarCelda(R.id.btnAnoProximo);
        reproducirAudio("tiempo_ano_proximo");
    }

    public void Futuro(View v) {
        resaltarCelda(R.id.btnFuturo);
        reproducirAudio("tiempo_futuro");
    }

    //  Resalta la celda tocada y restaura las demás
    private void resaltarCelda(int idActiva) {
        for (int i = 0; i < todasLasCeldas.length; i++) {
            TextView tv = (TextView) findViewById(todasLasCeldas[i]);
            if (tv == null) continue;
            if (todasLasCeldas[i] == idActiva) {
                tv.setBackgroundColor(0xFF1B5E20);
                tv.setTextColor(0xFFFFFFFF);
            } else {
                tv.setBackgroundColor(coloresFondo[i]);
                tv.setTextColor(coloresTexto[i]);
            }
        }
    }

    //  Coloca tus .mp3 con los nombres definidos arriba
    private void reproducirAudio(String rawNombre) {
        ultimoAudio = rawNombre;
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
            int resId = getResources().getIdentifier(rawNombre, "raw", getPackageName());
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  Navegación
    public void Vomenu(View view) { onBackPressed(); }
    public void VMenu(View view)  {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }
    public void Cerrar(View view) { finishAffinity(); }

    //  Liberar recursos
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
package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;

import java.util.HashMap;

public class Alfabeto extends AppCompatActivity {

    private HashMap<Integer, Integer> sonidosMap = new HashMap<>();
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alfabeto);

        //inicializarSonidos();
    }

   private void inicializarSonidos() {
        // Mapear cada botón con su archivo de sonido correspondiente
        // Consonantes Básicas
        sonidosMap.put(R.id.btn_p, R.raw.sonido_p);
        sonidosMap.put(R.id.btn_t, R.raw.sonido_t);
        sonidosMap.put(R.id.btn_c, R.raw.sonido_c);
        sonidosMap.put(R.id.btn_k, R.raw.sonido_k);
        sonidosMap.put(R.id.btn_m, R.raw.sonido_m);
        sonidosMap.put(R.id.btn_n, R.raw.sonido_n);
        sonidosMap.put(R.id.btn_b, R.raw.sonido_b);
        sonidosMap.put(R.id.btn_d, R.raw.sonido_d);
        sonidosMap.put(R.id.btn_z, R.raw.sonido_z);
        sonidosMap.put(R.id.btn_g, R.raw.sonido_g);
        sonidosMap.put(R.id.btn_l, R.raw.sonido_l);
        sonidosMap.put(R.id.btn_s, R.raw.sonido_s);
        sonidosMap.put(R.id.btn_j, R.raw.sonido_j);
        sonidosMap.put(R.id.btn_y, R.raw.sonido_y);
        sonidosMap.put(R.id.btn_w, R.raw.sonido_w);
        sonidosMap.put(R.id.btn_r, R.raw.sonido_r);

        // C. Palatalizadas
        sonidosMap.put(R.id.btn_px, R.raw.sonido_px);
        sonidosMap.put(R.id.btn_tx, R.raw.sonido_tx);
        sonidosMap.put(R.id.btn_cx, R.raw.sonido_cx);
        sonidosMap.put(R.id.btn_kx, R.raw.sonido_kx);
        sonidosMap.put(R.id.btn_nx, R.raw.sonido_nx);
        sonidosMap.put(R.id.btn_bx, R.raw.sonido_bx);
        sonidosMap.put(R.id.btn_dx, R.raw.sonido_dx);
        sonidosMap.put(R.id.btn_zx, R.raw.sonido_zx);
        sonidosMap.put(R.id.btn_gx, R.raw.sonido_gx);
        sonidosMap.put(R.id.btn_lx2, R.raw.sonido_lx);
        sonidosMap.put(R.id.btn_sx, R.raw.sonido_sx);
        sonidosMap.put(R.id.btn_jx, R.raw.sonido_jx);
        sonidosMap.put(R.id.btn_vx, R.raw.sonido_vx);
        sonidosMap.put(R.id.btn_fx, R.raw.sonido_fx);

        // C. Oclusivas Sordas Aspiradas
        sonidosMap.put(R.id.btn_ph, R.raw.sonido_ph);
        sonidosMap.put(R.id.btn_th, R.raw.sonido_th);
        sonidosMap.put(R.id.btn_ch, R.raw.sonido_ch);
        sonidosMap.put(R.id.btn_kh, R.raw.sonido_kh);

        // C. Oclusivas Sordas Palatales Aspiradas
        sonidosMap.put(R.id.btn_pxh, R.raw.sonido_pxh);
        sonidosMap.put(R.id.btn_txh, R.raw.sonido_txh);
        sonidosMap.put(R.id.btn_cxh, R.raw.sonido_cxh);
        sonidosMap.put(R.id.btn_kxh, R.raw.sonido_kxh);

        // Consonantes Retroflejas
        sonidosMap.put(R.id.btn_retro1, R.raw.sonido_rr);
    }

    public void reproducirSonido(View view) {
        // Detener cualquier sonido anterior
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        int idBoton = view.getId();
        if (sonidosMap.containsKey(idBoton)) {
            int idSonido = sonidosMap.get(idBoton);
            mediaPlayer = MediaPlayer.create(this, idSonido);
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    mp.release();
                    mediaPlayer = null;
                }
            });
            mediaPlayer.start();
        }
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    public void VolVocales(View view) {
        finish();
    }

    public void VMenu(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }
}
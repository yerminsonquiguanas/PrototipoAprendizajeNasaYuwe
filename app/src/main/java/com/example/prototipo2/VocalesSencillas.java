package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

public class VocalesSencillas extends AppCompatActivity {
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocales_sencillas);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN);
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // Mantener pantalla completa al rotar
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);
    }

    public void VolVocales(View view) {
        Intent intent = new Intent(this, Vocales.class);
        startActivity(intent);
    }

    public void VMenu(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        finishAffinity();
        System.exit(0);
    }

    public void Vocal_a(View view) {
        PlayVocal(R.raw.vocal_a);
    }

    public void Vocal_e(View view) {
        PlayVocal(R.raw.vocal_e);
    }

    public void Vocal_i(View view) {
        PlayVocal(R.raw.vocal_i);
    }

    public void Vocal_o(View view) {
        PlayVocal(R.raw.vocal_u);
    }

    public void Vocala1(View view) {
        PlayVocal(R.raw.alku);
    }

    public void Vocale1(View view) {
        PlayVocal(R.raw.ec);
    }

    public void Vocali1(View view) {
        PlayVocal(R.raw.ipx);
    }

    public void Vocal1o(View view) {
        PlayVocal(R.raw.ul);
    }

    public void Vocala2(View view) {
        PlayVocal(R.raw.afx);
    }

    public void Vocale2(View view) {
        PlayVocal(R.raw.eh);
    }

    public void Vocali2(View view) {
        PlayVocal(R.raw.idx);
    }

    public void Vocalo2(View view) {
        PlayVocal(R.raw.uhce);
    }

    private void PlayVocal(int soudResourceId){
        if (mediaPlayer != null){
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, soudResourceId);
        mediaPlayer.start();

        mediaPlayer.setOnCompletionListener(mp ->{
            mediaPlayer.release();
            mediaPlayer = null;
        });
    }

    protected void onDestroy(){
        super.onDestroy();
        if (mediaPlayer != null){
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
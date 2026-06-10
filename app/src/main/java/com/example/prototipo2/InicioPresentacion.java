package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.CompoundButton;

public class InicioPresentacion extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Switch switchSonido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_presentacion);

        // MEDIA PLAYER
        mediaPlayer = MediaPlayer.create(this, R.raw.rondapresentacion);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();

        //SWITCH SONIDO
        switchSonido = findViewById(R.id.Offsonido);
        switchSonido.setChecked(true);

        switchSonido.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    if (!mediaPlayer.isPlaying()) {
                        mediaPlayer.start();
                    }
                } else {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                    }
                }
            }
        });

        // TEXTO ANIMADO
        TextView textView = findViewById(R.id.tuTextViewId);
        String textoCompleto = "WEÇX YUWEKWE";
        textView.setText("");

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            int index = 0;

            @Override
            public void run() {
                if (index < textoCompleto.length()) {
                    textView.setText(textView.getText().toString() + textoCompleto.charAt(index));
                    index++;
                    handler.postDelayed(this, 150);
                }
            }
        }, 150);
    }

    //CICLO DE VIDA

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mediaPlayer != null && switchSonido.isChecked()) {
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    // PANTALLA COMPLETA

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

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);
    }

    // BOTONES

    public void Iraconfig(View view) {
        startActivity(new Intent(this, Acercade_activity.class));
    }

    public void Iramenu(View view) {
        startActivity(new Intent(this, MenuPrincipal.class));
    }

    public void Irausuario(View view) {
        startActivity(new Intent(this, Usuario.class));
    }

    public void Irachatbot(View view) {
        startActivity(new Intent(this, Chatbot.class));
    }
}

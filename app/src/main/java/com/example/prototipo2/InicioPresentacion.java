package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

public class InicioPresentacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_presentacion);

        // Obtén el TextView por su ID
        TextView textView = findViewById(R.id.tuTextViewId);
        String textoCompleto = "WEÇX YUWEKWE";

        // Setea el texto vacío al principio
        textView.setText("");

        // Usa un `Handler` para agregar cada letra gradualmente
        new Handler().postDelayed(new Runnable() {
            int index = 0;

            @Override
            public void run() {
                if (index < textoCompleto.length()) {
                    textView.setText(textView.getText().toString() + textoCompleto.charAt(index));
                    index++;
                    // Llama a este Runnable de nuevo para agregar la siguiente letra
                    new Handler().postDelayed(this, 150); // Ajusta el tiempo para la velocidad
                }
            }
        }, 150);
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

    public void Iraconfig(View view) {
        Intent intent = new Intent(this, Settings_activity.class);
        startActivity(intent);
    }

    public void Iramenu(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }
}

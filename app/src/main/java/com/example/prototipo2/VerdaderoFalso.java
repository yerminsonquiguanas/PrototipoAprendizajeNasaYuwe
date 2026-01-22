package com.example.prototipo2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VerdaderoFalso extends AppCompatActivity {

    // Vistas principales
    TextView textViewPregunta, textViewRonda, textViewPuntuacion;
    Button btnOpcion1, btnOpcion2, btnJugarNuevamente;

    // Vistas de resultado final
    LinearLayout layoutResultadoFinal;
    TextView textViewResultadoFinal, textViewCalificacion;

    // Vistas de animación perfecta
    RelativeLayout layoutAnimacionPerfecto;
    TextView textViewTrofeo, textViewPerfecto, textViewPuntuacionPerfecta, textViewMensajePerfecto;
    TextView estrella1, estrella2, estrella3, estrella4, estrella5;

    // Variables del juego
    int indicePregunta = 0;
    int aciertos = 0;
    final int TOTAL_PREGUNTAS = 10;
    List<Integer> indicesPreguntasSeleccionadas;

    // Base de datos de preguntas
    String[] bancoPreguntas = {
            "Kiwe wala (La tierra es grande)",
            "Naa alku çxihme  (Este perro es blanco)",
            "Txaa kutxh beha'  (Ese maiz es rojo)",
            "Misx luuçxkwe khuuça' (El gatico es gris)",
            "A'te zxiçxkwe (Luna bonita)",
            "Pahz pisxaa (Cuatro ovejas)",
            "Adx uma Teresa yase (Mi mamá se llama Teresa)",
            "Txaa klaa leçxkwe (La vaca es pequeña)",
            "Alku's pa'yana usa' (Está llamando al perro)",
            "Txaa luuçx uykwe ẽs jipha (La niña tiene piojo)",
            "Ukwe kseba atalx jipth (Yo tengo 10 (diez) gallinas)",
            "Ĩkh sena wala (El lago es muy grande)",
            "Naa plad ya'ja sena duja (La jigra de platano pesa demasiado)",
            "Weçxa m'pes (Regalame un beso)",
            "Wẽdx sena wẽta (El pezcado es muy rico)",
            "Ki' puutxuyunja'w (Hasta luego)",
            "Tahç çxaju (Cinco piñas)",
            "Atalx beh setx ziç jipha(La gallina tiene cinco huevos)",
            "Kaça çuth  ūwẽk (El cosumbo come choclo)",
            "Kuskay we'pen ujuesthaw (Mañana vamos al paramo)",
    };

    boolean[] respuestasCorrectas = {
            true,   // Kiwe wala (La tierra es grande) - VERDADERO
            true,   // Naa alku çxihme (Este perro es blanco) - VERDADERO
            true,   // Txaa kutxh beha' (Ese maiz es rojo) - VERDADERO
            true,   // Misx luuçxkwe khuuça' (El gatico es gris) - VERDADERO
            true,   // A'te zxiçxkwe (Luna bonita) - VERDADERO
            true,   // Pahz pisxaa (Cuatro ovejas) - VERDADERO
            true,   // Adx uma Teresa yase (Mi mamá se llama Teresa) - VERDADERO
            true,   // Txaa klaa leçxkwe (La vaca es pequeña) - VERDADERO
            true,   // Alku's pa'yana usa' (Está llamando al perro) - VERDADERO
            true,   // Txaa luuçx uykwe ẽs jipha (La niña tiene piojo) - VERDADERO
            true,   // Ukwe kseba atalx jipth (Yo tengo 10 gallinas) - VERDADERO
            true,   // Ĩkh sena wala (El lago es muy grande) - VERDADERO
            true,   // Naa plad ya'ja sena duja (La jigra de platano pesa demasiado) - VERDADERO
            true,   // Weçxa m'pes (Regalame un beso) - VERDADERO
            true,   // Wẽdx sena wẽta (El pezcado es muy rico) - VERDADERO
            true,   // Ki' puutxuyunja'w (Hasta luego) - VERDADERO
            true,   // Tahç çxaju (Cinco piñas) - VERDADERO
            true,   // Atalx beh setx ziç jipha (La gallina tiene cinco huevos) - VERDADERO
            true,   // Kaça çuth ūwẽk (El cosumbo come choclo) - VERDADERO
            true    // Kuskay we'pen ujuesthaw (Mañana vamos al paramo) - VERDADERO
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verdadero_falso);

        inicializarVistas();
        inicializarJuego();
        configurarListeners();
    }

    private void inicializarVistas() {
        // Vistas principales
        textViewPregunta = findViewById(R.id.textViewPregunta);
        textViewRonda = findViewById(R.id.textViewRonda);
        textViewPuntuacion = findViewById(R.id.textViewPuntuacion);
        btnOpcion1 = findViewById(R.id.btnOpcion1);
        btnOpcion2 = findViewById(R.id.btnOpcion2);

        // Panel de resultado final
        layoutResultadoFinal = findViewById(R.id.layoutResultadoFinal);
        textViewResultadoFinal = findViewById(R.id.textViewResultadoFinal);
        textViewCalificacion = findViewById(R.id.textViewCalificacion);
        btnJugarNuevamente = findViewById(R.id.btnJugarNuevamente);

        // Panel de animación perfecta
        layoutAnimacionPerfecto = findViewById(R.id.layoutAnimacionPerfecto);
        textViewTrofeo = findViewById(R.id.textViewTrofeo);
        textViewPerfecto = findViewById(R.id.textViewPerfecto);
        textViewPuntuacionPerfecta = findViewById(R.id.textViewPuntuacionPerfecta);
        textViewMensajePerfecto = findViewById(R.id.textViewMensajePerfecto);
        estrella1 = findViewById(R.id.estrella1);
        estrella2 = findViewById(R.id.estrella2);
        estrella3 = findViewById(R.id.estrella3);
        estrella4 = findViewById(R.id.estrella4);
        estrella5 = findViewById(R.id.estrella5);

        btnOpcion1.setText("Verdadero");
        btnOpcion2.setText("Falso");
    }

    private void inicializarJuego() {
        // Seleccionar 10 preguntas aleatorias
        indicesPreguntasSeleccionadas = new ArrayList<>();
        for (int i = 0; i < bancoPreguntas.length; i++) {
            indicesPreguntasSeleccionadas.add(i);
        }
        Collections.shuffle(indicesPreguntasSeleccionadas);

        // Tomar solo las primeras 10
        indicesPreguntasSeleccionadas = indicesPreguntasSeleccionadas.subList(0, TOTAL_PREGUNTAS);

        indicePregunta = 0;
        aciertos = 0;

        cargarPregunta();
    }

    private void configurarListeners() {
        btnOpcion1.setOnClickListener(v -> verificarRespuesta(true));
        btnOpcion2.setOnClickListener(v -> verificarRespuesta(false));
    }

    private void cargarPregunta() {
        if (indicePregunta < TOTAL_PREGUNTAS) {
            int indiceReal = indicesPreguntasSeleccionadas.get(indicePregunta);
            textViewPregunta.setText(bancoPreguntas[indiceReal]);
            textViewRonda.setText("Ronda: " + (indicePregunta + 1) + " / " + TOTAL_PREGUNTAS);
            textViewPuntuacion.setText("Aciertos: " + aciertos);

            //Restaurar colores de los botones
            restaurarColoresBotones();

            // Habilitar botones
            btnOpcion1.setEnabled(true);
            btnOpcion2.setEnabled(true);
        } else {
            finalizarJuego();
        }
    }

    private void verificarRespuesta(boolean respuestaUsuario) {
        int indiceReal = indicesPreguntasSeleccionadas.get(indicePregunta);

        // Deshabilitar botones temporalmente
        btnOpcion1.setEnabled(false);
        btnOpcion2.setEnabled(false);

        if (respuestaUsuario == respuestasCorrectas[indiceReal]) {
            aciertos++;
            mostrarFeedback(true, respuestaUsuario);
        } else {
            mostrarFeedback(false, respuestaUsuario);
        }

        // Esperar un momento antes de cargar la siguiente pregunta
        new Handler().postDelayed(() -> {
            // Restaurar colores originales de los botones
            restaurarColoresBotones();
            indicePregunta++;
            cargarPregunta();
        }, 1000);
    }

    private void restaurarColoresBotones() {
        btnOpcion1.setBackgroundColor(ContextCompat.getColor(this, R.color.md_amber_400));
        btnOpcion2.setBackgroundColor(ContextCompat.getColor(this, R.color.md_amber_400));
    }

    private void mostrarFeedback(boolean esCorrecto, boolean respuestaUsuario) {
        Button botonSeleccionado = respuestaUsuario ? btnOpcion1 : btnOpcion2;

        if (esCorrecto) {
            botonSeleccionado.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_light));
            animarBoton(botonSeleccionado);
        } else {
            botonSeleccionado.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light));
            animarVibracion(botonSeleccionado);
        }
    }

    private void animarBoton(View view) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, "scaleX", 1f, 1.1f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, "scaleY", 1f, 1.1f, 1f);
        scaleX.setDuration(300);
        scaleY.setDuration(300);
        scaleX.start();
        scaleY.start();
    }

    private void animarVibracion(View view) {
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "translationX", 0, 25, -25, 25, -25, 15, -15, 6, -6, 0);
        animator.setDuration(500);
        animator.start();
    }

    private void finalizarJuego() {
        // Ocultar controles del juego
        textViewPregunta.setVisibility(View.GONE);
        btnOpcion1.setVisibility(View.GONE);
        btnOpcion2.setVisibility(View.GONE);

        if (aciertos == TOTAL_PREGUNTAS) {
            // ¡PUNTAJE PERFECTO! Mostrar animación especial
            mostrarAnimacionPerfecto();
        } else {
            // Mostrar resultado normal
            mostrarResultadoFinal();
        }
    }

    private void mostrarAnimacionPerfecto() {
        layoutAnimacionPerfecto.setVisibility(View.VISIBLE);
        textViewPuntuacionPerfecta.setText(aciertos + " / " + TOTAL_PREGUNTAS);

        // Animación del trofeo
        textViewTrofeo.setAlpha(0f);
        textViewTrofeo.setScaleX(0.3f);
        textViewTrofeo.setScaleY(0.3f);
        textViewTrofeo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(800)
                .setInterpolator(new BounceInterpolator())
                .start();

        // Animación del texto "PERFECTO"
        new Handler().postDelayed(() -> {
            textViewPerfecto.setAlpha(0f);
            textViewPerfecto.setScaleX(0.5f);
            textViewPerfecto.setScaleY(0.5f);
            textViewPerfecto.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(600)
                    .setInterpolator(new OvershootInterpolator())
                    .start();
        }, 300);

        // Animación de la puntuación
        new Handler().postDelayed(() -> {
            textViewPuntuacionPerfecta.setAlpha(0f);
            textViewPuntuacionPerfecta.animate()
                    .alpha(1f)
                    .setDuration(500)
                    .start();
        }, 600);

        // Animación de las estrellas (una por una)
        animarEstrella(estrella1, 900);
        animarEstrella(estrella2, 1050);
        animarEstrella(estrella3, 1200);
        animarEstrella(estrella4, 1350);
        animarEstrella(estrella5, 1500);

        // Animación del mensaje final
        new Handler().postDelayed(() -> {
            textViewMensajePerfecto.setAlpha(0f);
            textViewMensajePerfecto.setTranslationY(50f);
            textViewMensajePerfecto.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(600)
                    .start();
        }, 1700);

        // Después de 4 segundos, mostrar el panel de resultado final
        new Handler().postDelayed(() -> {
            layoutAnimacionPerfecto.setVisibility(View.GONE);
            mostrarResultadoFinal();
        }, 4500);
    }

    private void animarEstrella(TextView estrella, long delay) {
        new Handler().postDelayed(() -> {
            estrella.setAlpha(0f);
            estrella.setScaleX(0f);
            estrella.setScaleY(0f);
            estrella.setRotation(-180f);

            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator alpha = ObjectAnimator.ofFloat(estrella, "alpha", 0f, 1f);
            ObjectAnimator scaleX = ObjectAnimator.ofFloat(estrella, "scaleX", 0f, 1.3f, 1f);
            ObjectAnimator scaleY = ObjectAnimator.ofFloat(estrella, "scaleY", 0f, 1.3f, 1f);
            ObjectAnimator rotation = ObjectAnimator.ofFloat(estrella, "rotation", -180f, 0f);

            animatorSet.playTogether(alpha, scaleX, scaleY, rotation);
            animatorSet.setDuration(400);
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.start();
        }, delay);
    }

    private void mostrarResultadoFinal() {
        layoutResultadoFinal.setVisibility(View.VISIBLE);
        textViewResultadoFinal.setText("Puntuación Final: " + aciertos + " / " + TOTAL_PREGUNTAS);

        String calificacion;
        if (aciertos == TOTAL_PREGUNTAS) {
            calificacion = "🏆 ¡PERFECTO! ¡Eres un experto!";
        } else if (aciertos >= 8) {
            calificacion = "⭐ ¡Excelente! Muy buen trabajo";
        } else if (aciertos >= 6) {
            calificacion = "👍 ¡Bien! Puedes mejorar";
        } else if (aciertos >= 4) {
            calificacion = "📚 Regular. Sigue practicando";
        } else {
            calificacion = "💪 Necesitas más práctica";
        }

        textViewCalificacion.setText(calificacion);

        // Animar entrada del panel
        layoutResultadoFinal.setAlpha(0f);
        layoutResultadoFinal.setTranslationY(100f);
        layoutResultadoFinal.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(600)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();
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

    // ================= BOTONES SUPERIORES =================

    public void VolMenu(View view) {
        Intent intent = new Intent(this, Juegos.class);
        startActivity(intent);
    }

    public void VMenu(View view) {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        finishAffinity();
    }

    public void reiniciar(View view) {
        // Restaurar visibilidad de elementos
        textViewPregunta.setVisibility(View.VISIBLE);
        btnOpcion1.setVisibility(View.VISIBLE);
        btnOpcion2.setVisibility(View.VISIBLE);
        layoutResultadoFinal.setVisibility(View.GONE);
        layoutAnimacionPerfecto.setVisibility(View.GONE);

        // Restaurar colores de botones
        restaurarColoresBotones();

        // Reiniciar el juego
        inicializarJuego();
    }
}
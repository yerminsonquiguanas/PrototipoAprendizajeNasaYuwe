package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class JuegoAnimales extends AppCompatActivity {

    ImageView imageViewAnimal;
    Button btnOpcion1, btnOpcion2, btnOpcion3, btnReiniciar;
    TextView textViewRonda, textViewPuntuacion, textViewResultadoFinal, textViewCalificacion;
    TextView textViewTrofeo, textViewPerfecto, textViewPuntuacionPerfecta, textViewMensajePerfecto;
    TextView estrella1, estrella2, estrella3, estrella4, estrella5;
    LinearLayout layoutResultadoFinal, layoutOpciones;
    RelativeLayout layoutAnimacionPerfecto;

    private int puntuacion = 0;
    private int rondaActual = 1;
    private final int TOTAL_RONDAS = 10;
    private boolean juegoTerminado = false;

    ArrayList<Animal> animales;
    ArrayList<Animal> animalesSeleccionados;
    Animal animalActual;
    ArrayList<String> todasLasOpciones;
    Random random = new Random();
    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_animales);

        // Referencias UI principales
        imageViewAnimal = findViewById(R.id.imageViewAnimal);
        btnOpcion1 = findViewById(R.id.btnOpcion1);
        btnOpcion2 = findViewById(R.id.btnOpcion2);
        btnOpcion3 = findViewById(R.id.btnOpcion3);
        btnReiniciar = findViewById(R.id.btnReiniciar);

        textViewRonda = findViewById(R.id.textViewRonda);
        textViewPuntuacion = findViewById(R.id.textViewPuntuacion);
        textViewResultadoFinal = findViewById(R.id.textViewResultadoFinal);
        textViewCalificacion = findViewById(R.id.textViewCalificacion);

        layoutResultadoFinal = findViewById(R.id.layoutResultadoFinal);
        layoutOpciones = findViewById(R.id.layoutOpciones);
        layoutAnimacionPerfecto = findViewById(R.id.layoutAnimacionPerfecto);

        // Referencias para animación de perfecto
        textViewTrofeo = findViewById(R.id.textViewTrofeo);
        textViewPerfecto = findViewById(R.id.textViewPerfecto);
        textViewPuntuacionPerfecta = findViewById(R.id.textViewPuntuacionPerfecta);
        textViewMensajePerfecto = findViewById(R.id.textViewMensajePerfecto);
        estrella1 = findViewById(R.id.estrella1);
        estrella2 = findViewById(R.id.estrella2);
        estrella3 = findViewById(R.id.estrella3);
        estrella4 = findViewById(R.id.estrella4);
        estrella5 = findViewById(R.id.estrella5);

        todasLasOpciones = new ArrayList<>();
        animalesSeleccionados = new ArrayList<>();

        animales = new ArrayList<>();
        inicializarAnimales();

        View.OnClickListener listener = v -> {
            if (!juegoTerminado) {
                Button btn = (Button) v;
                validarRespuesta(btn.getText().toString());
            }
        };

        btnOpcion1.setOnClickListener(listener);
        btnOpcion2.setOnClickListener(listener);
        btnOpcion3.setOnClickListener(listener);

        btnReiniciar.setOnClickListener(v -> reiniciarJuego());

        Button btnJugarNuevamente = findViewById(R.id.btnJugarNuevamente);
        btnJugarNuevamente.setOnClickListener(v -> reiniciarJuego());

        actualizarContadores();
        iniciarNuevaPartida();
    }

    private void inicializarAnimales() {
        animales.add(new Animal(R.drawable.ani_perro, "Alku"));
        todasLasOpciones.add("Alku");
        animales.add(new Animal(R.drawable.ani_gato, "Misx"));
        todasLasOpciones.add("Misx");
        animales.add(new Animal(R.drawable.ani_vaca, "Klaa"));
        todasLasOpciones.add("Klaa");
        animales.add(new Animal(R.drawable.ani_caballo, "Jiba"));
        todasLasOpciones.add("Jiba");
        animales.add(new Animal(R.drawable.ani_gallina, "Atalx"));
        todasLasOpciones.add("Atalx");
        animales.add(new Animal(R.drawable.ani_pato, "Yu'wesx"));
        todasLasOpciones.add("Yu'wesx");
        animales.add(new Animal(R.drawable.ani_cerdo, "Kuçxi"));
        todasLasOpciones.add("Kuçxi");
        animales.add(new Animal(R.drawable.ani_cabra, "Kapla"));
        todasLasOpciones.add("Kapla");
        animales.add(new Animal(R.drawable.ani_conejo, "Kahpx"));
        todasLasOpciones.add("Kahpx");
        animales.add(new Animal(R.drawable.ani_cuy, "Fiç"));
        todasLasOpciones.add("Fiç");
        animales.add(new Animal(R.drawable.ani_paloma, "Tub"));
        todasLasOpciones.add("Tub");
        animales.add(new Animal(R.drawable.ani_pez, "Wëdx"));
        todasLasOpciones.add("Wëdx");
        animales.add(new Animal(R.drawable.ani_ardilla, "Sxuma"));
        todasLasOpciones.add("Sxuma");
        animales.add(new Animal(R.drawable.ani_armadillo, "Sxita"));
        todasLasOpciones.add("Sxita");
        animales.add(new Animal(R.drawable.ani_venado, "Çxavx"));
        todasLasOpciones.add("Çxavx");
        animales.add(new Animal(R.drawable.ani_tigre, "Misx Wala"));
        todasLasOpciones.add("Misx Wala");
        animales.add(new Animal(R.drawable.ani_pavo, "Sxpipi"));
        todasLasOpciones.add("Sxpipi");
        animales.add(new Animal(R.drawable.ani_caracol, "Sxape"));
        todasLasOpciones.add("Sxape");
        animales.add(new Animal(R.drawable.ani_serpiente, "Ul"));
        todasLasOpciones.add("Ul");
        animales.add(new Animal(R.drawable.ani_aguila, "Uh"));
        todasLasOpciones.add("Uh");
        animales.add(new Animal(R.drawable.ani_gallinazo, "Meh'wesx"));
        todasLasOpciones.add("Meh'wesx");
        animales.add(new Animal(R.drawable.ani_guatin, "Nxupx"));
        todasLasOpciones.add("Nxupx");
        animales.add(new Animal(R.drawable.ani_gusano, "Was"));
        todasLasOpciones.add("Was");
        animales.add(new Animal(R.drawable.ani_condor, "Khdul"));
        todasLasOpciones.add("Khdul");
        todasLasOpciones.add("Kaça");
    }

    private void iniciarNuevaPartida() {
        puntuacion = 0;
        rondaActual = 1;
        juegoTerminado = false;

        animalesSeleccionados.clear();
        ArrayList<Animal> copiaAnimales = new ArrayList<>(animales);
        Collections.shuffle(copiaAnimales);

        for (int i = 0; i < Math.min(TOTAL_RONDAS, copiaAnimales.size()); i++) {
            animalesSeleccionados.add(copiaAnimales.get(i));
        }

        actualizarContadores();

        // Asegurar que todos los paneles están ocultos excepto las opciones
        layoutResultadoFinal.setVisibility(View.GONE);
        layoutAnimacionPerfecto.setVisibility(View.GONE);
        layoutOpciones.setVisibility(View.VISIBLE);
        imageViewAnimal.setVisibility(View.VISIBLE);

        cargarAnimalActual();
    }

    private void cargarAnimalActual() {
        if (rondaActual <= animalesSeleccionados.size()) {
            animalActual = animalesSeleccionados.get(rondaActual - 1);
            imageViewAnimal.setImageResource(animalActual.imagen);
            ArrayList<String> opcionesAleatorias = generarOpcionesAleatorias();
            btnOpcion1.setText(opcionesAleatorias.get(0));
            btnOpcion2.setText(opcionesAleatorias.get(1));
            btnOpcion3.setText(opcionesAleatorias.get(2));
        }
    }

    private ArrayList<String> generarOpcionesAleatorias() {
        ArrayList<String> opciones = new ArrayList<>();
        opciones.add(animalActual.nombreCorrecto);

        while (opciones.size() < 3) {
            String opcionAleatoria = todasLasOpciones.get(random.nextInt(todasLasOpciones.size()));
            if (!opcionAleatoria.equals(animalActual.nombreCorrecto) &&
                    !opciones.contains(opcionAleatoria)) {
                opciones.add(opcionAleatoria);
            }
        }

        Collections.shuffle(opciones);
        return opciones;
    }

    private void validarRespuesta(String respuesta) {
        boolean esCorrecta = respuesta.equals(animalActual.nombreCorrecto);

        if (esCorrecta) {
            puntuacion++;
            Toast.makeText(this, "¡Correcto! ✅", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this,
                    "Incorrecto ❌\nRespuesta: " + animalActual.nombreCorrecto,
                    Toast.LENGTH_SHORT).show();
        }

        actualizarContadores();
        rondaActual++;

        if (rondaActual <= TOTAL_RONDAS) {
            imageViewAnimal.postDelayed(this::cargarAnimalActual, 1000);
        } else {
            juegoTerminado = true;
            mostrarResultadosFinales();
        }
    }

    private void actualizarContadores() {
        textViewRonda.setText("Ronda: " + rondaActual + "/" + TOTAL_RONDAS);
        textViewPuntuacion.setText("Aciertos: " + puntuacion);
    }

    private void mostrarResultadosFinales() {
        // Primero llenar los datos de resultados
        String resultado = "Puntuación Final: " + puntuacion + "/" + TOTAL_RONDAS;
        textViewResultadoFinal.setText(resultado);

        String calificacion = obtenerCalificacion(puntuacion);
        textViewCalificacion.setText(calificacion);

        // Ocultar las opciones y la imagen
        layoutOpciones.setVisibility(View.GONE);
        imageViewAnimal.setVisibility(View.GONE);

        // SI TIENE 10/10 MOSTRAR ANIMACIÓN ESPECIAL
        if (puntuacion == TOTAL_RONDAS) {
            mostrarAnimacionPerfecto();
        } else {
            // Mostrar directamente el panel de resultados
            layoutResultadoFinal.setVisibility(View.VISIBLE);

            // Animación de entrada suave
            AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
            fadeIn.setDuration(500);
            layoutResultadoFinal.startAnimation(fadeIn);
        }

        Toast.makeText(this, "¡Juego terminado! " + resultado, Toast.LENGTH_LONG).show();
    }

    // ================= ANIMACIÓN ELEGANTE DE PERFECTO =================
    private void mostrarAnimacionPerfecto() {
        // Hacer visible el panel de animación
        layoutAnimacionPerfecto.setVisibility(View.VISIBLE);
        layoutResultadoFinal.setVisibility(View.GONE);

        // Inicializar opacidad de todos los elementos
        textViewTrofeo.setAlpha(0f);
        textViewPerfecto.setAlpha(0f);
        textViewPuntuacionPerfecta.setAlpha(0f);
        textViewMensajePerfecto.setAlpha(0f);
        estrella1.setAlpha(0f);
        estrella2.setAlpha(0f);
        estrella3.setAlpha(0f);
        estrella4.setAlpha(0f);
        estrella5.setAlpha(0f);

        // Fade in del fondo
        AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
        fadeIn.setDuration(300);
        layoutAnimacionPerfecto.startAnimation(fadeIn);

        // Secuencia de animaciones
        handler.postDelayed(() -> animarTrofeo(), 200);
        handler.postDelayed(() -> animarTextoPerfecto(), 700);
        handler.postDelayed(() -> animarPuntuacion(), 1100);
        handler.postDelayed(() -> animarEstrellas(), 1500);
        handler.postDelayed(() -> animarMensaje(), 2300);

        // Transición al panel de resultados después de 3.5 segundos
        handler.postDelayed(() -> {
            AlphaAnimation fadeOut = new AlphaAnimation(1f, 0f);
            fadeOut.setDuration(400);
            fadeOut.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {}

                @Override
                public void onAnimationEnd(Animation animation) {
                    layoutAnimacionPerfecto.setVisibility(View.GONE);
                    layoutResultadoFinal.setVisibility(View.VISIBLE);

                    // Animar entrada del panel de resultados
                    AlphaAnimation resultFadeIn = new AlphaAnimation(0f, 1f);
                    resultFadeIn.setDuration(400);
                    layoutResultadoFinal.startAnimation(resultFadeIn);
                }

                @Override
                public void onAnimationRepeat(Animation animation) {}
            });
            layoutAnimacionPerfecto.startAnimation(fadeOut);
        }, 3500);
    }

    private void animarTrofeo() {
        textViewTrofeo.setAlpha(1f);

        TranslateAnimation translate = new TranslateAnimation(
                0, 0,
                -400, 0
        );
        translate.setDuration(700);
        translate.setInterpolator(new OvershootInterpolator(1.2f));

        ScaleAnimation scale = new ScaleAnimation(
                0.3f, 1f,
                0.3f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        scale.setDuration(700);
        scale.setInterpolator(new OvershootInterpolator(1.2f));
        scale.setFillAfter(true);

        AnimationSet set = new AnimationSet(false);
        set.addAnimation(translate);
        set.addAnimation(scale);

        textViewTrofeo.startAnimation(set);
    }

    private void animarTextoPerfecto() {
        textViewPerfecto.setAlpha(1f);

        ScaleAnimation scale = new ScaleAnimation(
                0f, 1f,
                0f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        scale.setDuration(500);
        scale.setInterpolator(new AnticipateOvershootInterpolator(1.5f));
        scale.setFillAfter(true);

        textViewPerfecto.startAnimation(scale);
    }

    private void animarPuntuacion() {
        textViewPuntuacionPerfecta.setAlpha(1f);

        ScaleAnimation scale = new ScaleAnimation(
                0f, 1f,
                0f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        scale.setDuration(500);
        scale.setInterpolator(new DecelerateInterpolator());
        scale.setFillAfter(true);

        textViewPuntuacionPerfecta.startAnimation(scale);
    }

    private void animarEstrellas() {
        TextView[] estrellas = {estrella1, estrella2, estrella3, estrella4, estrella5};

        for (int i = 0; i < estrellas.length; i++) {
            final TextView estrella = estrellas[i];

            handler.postDelayed(() -> {
                estrella.setAlpha(1f);

                ScaleAnimation scale = new ScaleAnimation(
                        0f, 1.3f,
                        0f, 1.3f,
                        Animation.RELATIVE_TO_SELF, 0.5f,
                        Animation.RELATIVE_TO_SELF, 0.5f
                );
                scale.setDuration(300);
                scale.setInterpolator(new OvershootInterpolator(2f));

                scale.setAnimationListener(new Animation.AnimationListener() {
                    @Override
                    public void onAnimationStart(Animation animation) {}

                    @Override
                    public void onAnimationEnd(Animation animation) {
                        ScaleAnimation scaleBack = new ScaleAnimation(
                                1.3f, 1f,
                                1.3f, 1f,
                                Animation.RELATIVE_TO_SELF, 0.5f,
                                Animation.RELATIVE_TO_SELF, 0.5f
                        );
                        scaleBack.setDuration(200);
                        scaleBack.setFillAfter(true);
                        estrella.startAnimation(scaleBack);
                    }

                    @Override
                    public void onAnimationRepeat(Animation animation) {}
                });

                estrella.startAnimation(scale);
            }, i * 120L);
        }
    }

    private void animarMensaje() {
        textViewMensajePerfecto.setAlpha(1f);

        TranslateAnimation translate = new TranslateAnimation(
                0, 0,
                30, 0
        );
        translate.setDuration(500);
        translate.setInterpolator(new DecelerateInterpolator());
        translate.setFillAfter(true);

        textViewMensajePerfecto.startAnimation(translate);
    }

    private String obtenerCalificacion(int puntuacion) {
        double porcentaje = (puntuacion * 100.0) / TOTAL_RONDAS;

        if (porcentaje >= 90) {
            return "🌟 ¡Excelente! 🌟";
        } else if (porcentaje >= 70) {
            return "👍 ¡Muy bien!";
        } else if (porcentaje >= 50) {
            return "✅ Bien, puedes mejorar";
        } else {
            return "📚 Sigue practicando";
        }
    }

    public void reiniciar(View view) {
        reiniciarJuego();
    }

    public void reiniciarJuego() {
        // Limpiar handlers pendientes
        handler.removeCallbacksAndMessages(null);

        iniciarNuevaPartida();
        Toast.makeText(this, "Juego reiniciado", Toast.LENGTH_SHORT).show();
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

    public void VolMenu(View view) {
        handler.removeCallbacksAndMessages(null);
        Intent intent = new Intent(this, Juegos.class);
        startActivity(intent);
    }

    public void VMenu(View view) {
        handler.removeCallbacksAndMessages(null);
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }

    public void Cerrar(View view) {
        handler.removeCallbacksAndMessages(null);
        finishAffinity();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }

    class Animal {
        int imagen;
        String nombreCorrecto;

        Animal(int imagen, String nombreCorrecto) {
            this.imagen = imagen;
            this.nombreCorrecto = nombreCorrecto;
        }
    }
}
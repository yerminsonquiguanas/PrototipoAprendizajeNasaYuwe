package com.example.prototipo2;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class JuegoAnimales extends AppCompatActivity {

    ImageView imgAnimal;
    Button btnOpcion1, btnOpcion2, btnOpcion3;

    // Para puntuación (opcional)
    private int puntuacion = 0;
    private int intentos = 0;

    ArrayList<Animal> animales;
    Animal animalActual;
    ArrayList<String> todasLasOpciones; // Para generar opciones aleatorias

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_animales);

        // Referencias UI
        imgAnimal = findViewById(R.id.imgAnimal);
        btnOpcion1 = findViewById(R.id.btnOpcion1);
        btnOpcion2 = findViewById(R.id.btnOpcion2);
        btnOpcion3 = findViewById(R.id.btnOpcion3);

        // Inicializar la lista de todas las opciones posibles
        todasLasOpciones = new ArrayList<>();

        // Inicializar animales
        animales = new ArrayList<>();
        inicializarAnimales();

        // Mezclar la lista de animales para orden aleatorio
        Collections.shuffle(animales);

        // Cargar el primer animal aleatorio
        cargarAnimalAleatorio();

        View.OnClickListener listener = v -> {
            Button btn = (Button) v;
            validarRespuesta(btn.getText().toString());
        };

        btnOpcion1.setOnClickListener(listener);
        btnOpcion2.setOnClickListener(listener);
        btnOpcion3.setOnClickListener(listener);
    }

    private void inicializarAnimales() {
        animales.add(new Animal(R.drawable.perro, "Alku"));
        todasLasOpciones.add("Alku");

        animales.add(new Animal(R.drawable.gato, "Misx"));
        todasLasOpciones.add("Misx");

        animales.add(new Animal(R.drawable.vaca, "Klaa"));
        todasLasOpciones.add("Klaa");

        animales.add(new Animal(R.drawable.caballo, "Jiba"));
        todasLasOpciones.add("Jiba");

        animales.add(new Animal(R.drawable.gallina, "Atalx"));
        todasLasOpciones.add("Atalx");

        animales.add(new Animal(R.drawable.pato, "Yu'wesx"));
        todasLasOpciones.add("Yu'wesx");

        animales.add(new Animal(R.drawable.cerdo, "Kuçxi"));
        todasLasOpciones.add("Kuçxi");

        animales.add(new Animal(R.drawable.cabra, "Kapla"));
        todasLasOpciones.add("Kapla");

        animales.add(new Animal(R.drawable.conejo, "Kahpx"));
        todasLasOpciones.add("Kahpx");

        animales.add(new Animal(R.drawable.cuy, "Fiç"));
        todasLasOpciones.add("Fiç");

        animales.add(new Animal(R.drawable.paloma, "Tub"));
        todasLasOpciones.add("Tub");

        animales.add(new Animal(R.drawable.pez, "Wëdx"));
        todasLasOpciones.add("Wëdx");

        animales.add(new Animal(R.drawable.ardilla, "Sxuma"));
        todasLasOpciones.add("Sxuma");

        animales.add(new Animal(R.drawable.armadillo, "Sxita"));
        todasLasOpciones.add("Sxita");

        animales.add(new Animal(R.drawable.venado, "Çxavx"));
        todasLasOpciones.add("Çxavx");

        animales.add(new Animal(R.drawable.tigre, "Misx Wala"));
        todasLasOpciones.add("Misx Wala");

        animales.add(new Animal(R.drawable.bimbo, "Sxpipi"));
        todasLasOpciones.add("Sxpipi");

        animales.add(new Animal(R.drawable.caracol, "Sxape"));
        todasLasOpciones.add("Sxape");

        animales.add(new Animal(R.drawable.serpiente, "Ul"));
        todasLasOpciones.add("Ul");

        animales.add(new Animal(R.drawable.aguila, "Uh"));
        todasLasOpciones.add("Uh");

        animales.add(new Animal(R.drawable.zopilote, "Meh'wesx"));
        todasLasOpciones.add("Meh'wesx");

        animales.add(new Animal(R.drawable.guatin, "Nxupx"));
        todasLasOpciones.add("Nxupx");

        animales.add(new Animal(R.drawable.gusano, "Was"));
        todasLasOpciones.add("Was");

        // Agregar más opciones si es necesario
        todasLasOpciones.add("Kaça");
    }

    // ---------------- JUEGO ----------------

    private void cargarAnimalAleatorio() {
        if (animales.isEmpty()) {
            Toast.makeText(this, "No hay animales disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        // Seleccionar un animal aleatorio
        Random random = new Random();
        animalActual = animales.get(random.nextInt(animales.size()));

        // Cargar la imagen del animal
        imgAnimal.setImageResource(animalActual.imagen);

        // Generar opciones aleatorias (1 correcta + 2 incorrectas)
        ArrayList<String> opcionesAleatorias = generarOpcionesAleatorias();

        // Asignar las opciones a los botones
        btnOpcion1.setText(opcionesAleatorias.get(0));
        btnOpcion2.setText(opcionesAleatorias.get(1));
        btnOpcion3.setText(opcionesAleatorias.get(2));
    }

    private ArrayList<String> generarOpcionesAleatorias() {
        ArrayList<String> opciones = new ArrayList<>();
        Random random = new Random();

        // Agregar la respuesta correcta
        opciones.add(animalActual.nombreCorrecto);

        // Agregar dos opciones incorrectas aleatorias
        while (opciones.size() < 3) {
            String opcionAleatoria = todasLasOpciones.get(random.nextInt(todasLasOpciones.size()));

            // Asegurarnos de que no sea la respuesta correcta y no se repita
            if (!opcionAleatoria.equals(animalActual.nombreCorrecto) &&
                    !opciones.contains(opcionAleatoria)) {
                opciones.add(opcionAleatoria);
            }
        }

        // Mezclar las opciones para que la correcta no siempre esté en la misma posición
        Collections.shuffle(opciones);

        return opciones;
    }

    private void validarRespuesta(String respuesta) {
        intentos++;

        if (respuesta.equals(animalActual.nombreCorrecto)) {
            puntuacion++;
            Toast.makeText(this,
                    "¡Correcto! ✅\nEs un " + animalActual.nombreCorrecto,
                    Toast.LENGTH_SHORT).show();

            // Puedes mostrar la puntuación
            mostrarPuntuacion();

            // Pequeña pausa antes de cargar el siguiente animal
            imgAnimal.postDelayed(() -> {
                cargarAnimalAleatorio();
            }, 1000);

        } else {
            Toast.makeText(this,
                    "Incorrecto ❌\nEs un " + animalActual.nombreCorrecto,
                    Toast.LENGTH_SHORT).show();

            // Puedes dar la opción de reintentar o continuar
            mostrarPuntuacion();

            // Después de mostrar el error, cargar nuevo animal
            imgAnimal.postDelayed(() -> {
                cargarAnimalAleatorio();
            }, 1500);
        }
    }

    private void mostrarPuntuacion() {
        // Puedes implementar un TextView para mostrar la puntuación
        // Por ahora lo mostramos en un Toast
        if (intentos > 0) {
            String mensaje = "Puntuación: " + puntuacion + "/" + intentos;
            if (intentos > 5) { // Mostrar cada 5 intentos o como prefieras
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Método para reiniciar el juego
    public void reiniciarJuego() {
        puntuacion = 0;
        intentos = 0;
        Collections.shuffle(animales);
        cargarAnimalAleatorio();
        Toast.makeText(this, "Juego reiniciado", Toast.LENGTH_SHORT).show();
    }

    // ----------- PANTALLA COMPLETA -----------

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

    // ----------- BOTONES SUPERIORES -----------

    public void VolMenu(View view) {
        finish(); // vuelve a la pantalla anterior
    }

    public void VMenu(View view) {
        // Aquí puedes abrir el menú principal
        Toast.makeText(this, "Menú principal", Toast.LENGTH_SHORT).show();
    }

    public void Cerrar(View view) {
        finishAffinity(); // cierra la app
    }

    // ----------- CLASE ANIMAL SIMPLIFICADA -----------

    class Animal {
        int imagen;
        String nombreCorrecto;

        Animal(int imagen, String nombreCorrecto) {
            this.imagen = imagen;
            this.nombreCorrecto = nombreCorrecto;
        }
    }

    // Método para el botón de reinicio (opcional, si agregas uno en el layout)
    public void reiniciar(View view) {
        reiniciarJuego();
    }
}
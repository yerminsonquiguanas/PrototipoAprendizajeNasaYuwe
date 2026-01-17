package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RelacionaPalabra extends AppCompatActivity {

    Button[] nasaBtns, espBtns;
    Button nasaSeleccionado, espSeleccionado;
    HashMap<String, String> parejas = new HashMap<>();
    HashMap<String, String> todasParejas = new HashMap<>();
    ArrayList<String> palabrasNasaActuales = new ArrayList<>();
    ArrayList<String> palabrasEspActuales = new ArrayList<>();
    Button btnReiniciar;
    int totalPalabras = 10; // Número total de palabras a mostrar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relaciona_palabra);

        // Inicializar botón de reiniciar
        btnReiniciar = findViewById(R.id.btnReiniciar);
        btnReiniciar.setOnClickListener(v -> reiniciarJuego());

        // Inicializar arrays de botones con los 10 botones
        nasaBtns = new Button[]{
                findViewById(R.id.btnNy1), findViewById(R.id.btnNy2),
                findViewById(R.id.btnNy3), findViewById(R.id.btnNy4),
                findViewById(R.id.btnNy5), findViewById(R.id.btnNy6),
                findViewById(R.id.btnNy7), findViewById(R.id.btnNy8),
                findViewById(R.id.btnNy9), findViewById(R.id.btnNy10)
        };

        espBtns = new Button[]{
                findViewById(R.id.btnEs1), findViewById(R.id.btnEs2),
                findViewById(R.id.btnEs3), findViewById(R.id.btnEs4),
                findViewById(R.id.btnEs5), findViewById(R.id.btnEs6),
                findViewById(R.id.btnEs7), findViewById(R.id.btnEs8),
                findViewById(R.id.btnEs9), findViewById(R.id.btnEs10)
        };

        // Definir todas las parejas posibles CORRECTAS
        todasParejas.put("Yuwe", "Lengua");
        todasParejas.put("Yat", "Casa");
        todasParejas.put("Sek", "Sol");
        todasParejas.put("Yu'", "Agua");
        todasParejas.put("Tata", "Padre");
        todasParejas.put("Uma", "Madre");
        todasParejas.put("Kwe'sx", "Nosotros");
        todasParejas.put("Ipx", "Fuego");
        todasParejas.put("Misx", "Gato");
        todasParejas.put("Talul", "Abuelo");
        todasParejas.put("Malula", "Abuela");
        todasParejas.put("Kiwe", "Tierra");
        todasParejas.put("Nuus", "Lluvia");
        todasParejas.put("A'", "Estrella");
        todasParejas.put("A'te", "Luna");

        iniciarJuego();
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
        Intent intent = new Intent(this, Juegos.class);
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

    private void iniciarJuego() {
        // Reiniciar estado de botones
        resetearBotones();
        nasaSeleccionado = null;
        espSeleccionado = null;
        parejas.clear();
        palabrasNasaActuales.clear();
        palabrasEspActuales.clear();

        // Seleccionar palabras aleatorias para esta ronda
        seleccionarPalabrasAleatorias();

        // Asignar las palabras seleccionadas a los botones en orden aleatorio
        asignarPalabrasABotones();

        // Configurar listeners para todos los botones
        configurarListeners();
    }

    private void seleccionarPalabrasAleatorias() {
        // Crear lista de todas las palabras NASA disponibles
        ArrayList<String> todasNasa = new ArrayList<>(todasParejas.keySet());

        // Mezclar la lista de palabras NASA
        Collections.shuffle(todasNasa);

        // Tomar las primeras 'totalPalabras' palabras NASA o el máximo disponible
        int palabrasASeleccionar = Math.min(totalPalabras, todasNasa.size());

        for (int i = 0; i < palabrasASeleccionar; i++) {
            String palabraNasa = todasNasa.get(i);
            String palabraEsp = todasParejas.get(palabraNasa);

            palabrasNasaActuales.add(palabraNasa);
            palabrasEspActuales.add(palabraEsp);
            parejas.put(palabraNasa, palabraEsp); // Guardar la pareja correcta
        }

        // Mezclar las palabras Español para que no estén en el mismo orden
        Collections.shuffle(palabrasEspActuales);
    }

    private void asignarPalabrasABotones() {
        // Ocultar todos los botones primero
        for (int i = 0; i < nasaBtns.length; i++) {
            nasaBtns[i].setVisibility(View.GONE);
            espBtns[i].setVisibility(View.GONE);
        }

        // Asignar palabras NASA a botones
        for (int i = 0; i < palabrasNasaActuales.size(); i++) {
            nasaBtns[i].setText(palabrasNasaActuales.get(i));
            nasaBtns[i].setVisibility(View.VISIBLE);
            nasaBtns[i].setBackgroundColor(getResources().getColor(android.R.color.holo_blue_bright));
        }

        // Asignar palabras Español a botones
        for (int i = 0; i < palabrasEspActuales.size(); i++) {
            espBtns[i].setText(palabrasEspActuales.get(i));
            espBtns[i].setVisibility(View.VISIBLE);
            espBtns[i].setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
        }
    }

    private void configurarListeners() {
        // Configurar listeners para botones NASA
        for (int i = 0; i < palabrasNasaActuales.size(); i++) {
            final int index = i;
            nasaBtns[i].setOnClickListener(v -> {
                // Deseleccionar cualquier botón NASA previo
                if (nasaSeleccionado != null && nasaSeleccionado != v) {
                    nasaSeleccionado.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_bright));
                }

                // Seleccionar el botón actual
                nasaSeleccionado = (Button) v;
                nasaSeleccionado.setBackgroundColor(Color.parseColor("#4CAF50")); // Verde para selección

                // Si ya hay una palabra española seleccionada, validar
                if (espSeleccionado != null) {
                    validarRelacion();
                }
            });
        }

        // Configurar listeners para botones Español
        for (int i = 0; i < palabrasEspActuales.size(); i++) {
            final int index = i;
            espBtns[i].setOnClickListener(v -> {
                // Deseleccionar cualquier botón Español previo
                if (espSeleccionado != null && espSeleccionado != v) {
                    espSeleccionado.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
                }

                // Seleccionar el botón actual
                espSeleccionado = (Button) v;
                espSeleccionado.setBackgroundColor(Color.parseColor("#FF9800")); // Naranja para selección

                // Si ya hay una palabra NASA seleccionada, validar
                if (nasaSeleccionado != null) {
                    validarRelacion();
                }
            });
        }
    }

    private void validarRelacion() {
        if (nasaSeleccionado == null || espSeleccionado == null) {
            return;
        }

        String nasa = nasaSeleccionado.getText().toString();
        String esp = espSeleccionado.getText().toString();

        // Verificar si esta es una pareja correcta
        if (parejas.containsKey(nasa) && parejas.get(nasa).equals(esp)) {
            // Correcto - Bloquear ambos botones y ponerlos verdes
            nasaSeleccionado.setEnabled(false);
            espSeleccionado.setEnabled(false);
            nasaSeleccionado.setBackgroundColor(Color.parseColor("#81C784")); // Verde claro permanente
            espSeleccionado.setBackgroundColor(Color.parseColor("#81C784"));

            // Mostrar feedback
            Toast.makeText(this, "✓ Correcto: " + nasa + " = " + esp, Toast.LENGTH_SHORT).show();

            // Verificar si todas las parejas fueron encontradas
            if (todasParejasEncontradas()) {
                Toast.makeText(this, "¡Felicidades! Has relacionado todas las palabras", Toast.LENGTH_LONG).show();
            }
        } else {
            // Incorrecto - Regresar a colores originales
            nasaSeleccionado.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_bright));
            espSeleccionado.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
            Toast.makeText(this, "✗ Incorrecto, intenta de nuevo", Toast.LENGTH_SHORT).show();
        }

        // Limpiar selecciones
        nasaSeleccionado = null;
        espSeleccionado = null;
    }

    private boolean todasParejasEncontradas() {
        for (int i = 0; i < palabrasNasaActuales.size(); i++) {
            if (nasaBtns[i].isEnabled() && nasaBtns[i].getVisibility() == View.VISIBLE) {
                return false;
            }
        }
        return true;
    }

    private void reiniciarJuego() {
        // Reiniciar selección
        nasaSeleccionado = null;
        espSeleccionado = null;

        // Volver a iniciar el juego
        iniciarJuego();

        Toast.makeText(this, "Juego reiniciado", Toast.LENGTH_SHORT).show();
    }

    private void resetearBotones() {
        for (int i = 0; i < nasaBtns.length; i++) {
            nasaBtns[i].setEnabled(true);
            nasaBtns[i].setBackgroundColor(getResources().getColor(android.R.color.holo_blue_bright));
            nasaBtns[i].setVisibility(View.GONE); // Ocultar todos inicialmente

            espBtns[i].setEnabled(true);
            espBtns[i].setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
            espBtns[i].setVisibility(View.GONE); // Ocultar todos inicialmente
        }
    }
}
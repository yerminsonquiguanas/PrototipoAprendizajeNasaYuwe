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
    ArrayList<String> todasPalabrasNasa = new ArrayList<>();
    ArrayList<String> todasPalabrasEsp = new ArrayList<>();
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
        HashMap<String, String> todasParejas = new HashMap<>();
        todasParejas.put("Yuwe", "Lengua");
        todasParejas.put("Yat", "Casa");
        todasParejas.put("Sek", "Sol");
        todasParejas.put("Yu'", "Agua");
        todasParejas.put("Tata", "Padre");
        todasParejas.put("Uma", "Madre");
        todasParejas.put("Kwe'sx", "Nosotros");
        todasParejas.put("Ipx", "Fuego");
        todasParejas.put("Misx", "Gato");
        todasParejas.put("The", "Abuelo");
        todasParejas.put("Wejxa", "Viento");
        todasParejas.put("Kiwe", "Tierra");
        todasParejas.put("Nuus", "Lluvia");
        todasParejas.put("A'", "Estrella");
        todasParejas.put("A'te", "Luna");

        // Separar en listas
        todasPalabrasNasa.addAll(todasParejas.keySet());
        todasPalabrasEsp.addAll(todasParejas.values());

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

        // Seleccionar palabras aleatorias para esta ronda
        seleccionarPalabrasAleatorias();

        // Crear parejas correctas para esta ronda (las originales)
        parejas.clear();
        parejas.put("Yuwe", "Lengua");
        parejas.put("Yat", "Casa");
        parejas.put("Sek", "Sol");
        parejas.put("Yu'", "Agua");
        parejas.put("Tata", "Padre");
        parejas.put("Uma", "Madre");
        parejas.put("Kwe'sx", "Nosotros");
        parejas.put("Ipx", "Fuego");
        parejas.put("Misx", "Gato");
        parejas.put("Talul", "Abuelo");
        parejas.put("Wejxa", "Viento");
        parejas.put("Kiwe", "Tierra");
        parejas.put("Nuus", "Lluvia");
        parejas.put("A'", "Estrella");
        parejas.put("A'te", "Luna");

        // Mezclar las listas para mostrarlas desordenadas
        ArrayList<String> nasaMostrar = new ArrayList<>(palabrasNasaActuales);
        ArrayList<String> espMostrar = new ArrayList<>(palabrasEspActuales);
        Collections.shuffle(nasaMostrar);
        Collections.shuffle(espMostrar);

        // Asignar texto a botones
        for (int i = 0; i < totalPalabras; i++) {
            if (i < nasaMostrar.size()) {
                nasaBtns[i].setText(nasaMostrar.get(i));
                nasaBtns[i].setVisibility(View.VISIBLE);
                nasaBtns[i].setBackgroundColor(getResources().getColor(R.color.md_blue_500));
            } else {
                nasaBtns[i].setVisibility(View.GONE);
            }

            if (i < espMostrar.size()) {
                espBtns[i].setText(espMostrar.get(i));
                espBtns[i].setVisibility(View.VISIBLE);
                espBtns[i].setBackgroundColor(getResources().getColor(R.color.md_purple_500));
            } else {
                espBtns[i].setVisibility(View.GONE);
            }

            // Configurar listeners para botones NASA
            nasaBtns[i].setOnClickListener(v -> {
                // Deseleccionar cualquier botón NASA previo
                if (nasaSeleccionado != null && nasaSeleccionado != v) {
                    nasaSeleccionado.setBackgroundColor(getResources().getColor(R.color.md_blue_500));
                }

                nasaSeleccionado = (Button) v;
                nasaSeleccionado.setBackgroundColor(Color.parseColor("#4CAF50")); // Verde para selección

                // Si ya hay una palabra española seleccionada, validar
                if (espSeleccionado != null) {
                    validarRelacion();
                }
            });

            // Configurar listeners para botones Español
            espBtns[i].setOnClickListener(v -> {
                // Deseleccionar cualquier botón Español previo
                if (espSeleccionado != null && espSeleccionado != v) {
                    espSeleccionado.setBackgroundColor(getResources().getColor(R.color.md_purple_500));
                }

                espSeleccionado = (Button) v;
                espSeleccionado.setBackgroundColor(Color.parseColor("#FF9800")); // Naranja para selección

                // Si ya hay una palabra NASA seleccionada, validar
                if (nasaSeleccionado != null) {
                    validarRelacion();
                }
            });
        }
    }

    private void seleccionarPalabrasAleatorias() {
        palabrasNasaActuales.clear();
        palabrasEspActuales.clear();

        // Crear copias para no modificar las listas originales
        ArrayList<String> tempNasa = new ArrayList<>(todasPalabrasNasa);
        ArrayList<String> tempEsp = new ArrayList<>(todasPalabrasEsp);

        Collections.shuffle(tempNasa);
        Collections.shuffle(tempEsp);

        // Seleccionar las primeras 'totalPalabras' o el máximo disponible
        int maxPalabras = Math.min(totalPalabras, Math.min(tempNasa.size(), tempEsp.size()));

        for (int i = 0; i < maxPalabras; i++) {
            palabrasNasaActuales.add(tempNasa.get(i));
            palabrasEspActuales.add(tempEsp.get(i));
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
            nasaSeleccionado.setBackgroundColor(getResources().getColor(R.color.md_blue_500));
            espSeleccionado.setBackgroundColor(getResources().getColor(R.color.md_purple_500));
            Toast.makeText(this, "✗ Incorrecto, intenta de nuevo", Toast.LENGTH_SHORT).show();
        }

        // Limpiar selecciones
        nasaSeleccionado = null;
        espSeleccionado = null;
    }

    private boolean todasParejasEncontradas() {
        for (Button btn : nasaBtns) {
            if (btn.isEnabled() && btn.getVisibility() == View.VISIBLE) {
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
            nasaBtns[i].setBackgroundColor(getResources().getColor(R.color.md_blue_500));
            nasaBtns[i].setVisibility(View.VISIBLE);

            espBtns[i].setEnabled(true);
            espBtns[i].setBackgroundColor(getResources().getColor(R.color.md_purple_500));
            espBtns[i].setVisibility(View.VISIBLE);
        }
    }
}
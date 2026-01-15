package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SopaLetra extends AppCompatActivity {

    private Button buttonSalir, buttonVolver, buttonCerrar;
    private GridLayout gridSopaLetras;
    private TextView txtEncontradas, txtTiempo;
    private Button btnReiniciar, btnPista, btnComprobar;
    private TextView palabra1, palabra2, palabra3, palabra4, palabra5,
            palabra6, palabra7, palabra8, palabra9, palabra10;

    private char[][] matrizLetras = new char[12][12];
    private List<String> palabras = Arrays.asList(
            "EWÇXA", "JIBA", "KITE", "ATALX", "UH",
            "LUUÇX", "ALKU", "PIÇKWE", "KIWE", "KUBX"
    );
    private List<String> palabrasEncontradas = new ArrayList<>();
    private List<TextView> celdasSeleccionadas = new ArrayList<>();
    private List<TextView> celdasEncontradas = new ArrayList<>();
    private int palabrasTotales = 10;
    private CountDownTimer temporizador;
    private int segundosTranscurridos = 0;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sopa_letra);

        // Inicializar botones de navegación
        buttonSalir = findViewById(R.id.buttonSalir);
        buttonVolver = findViewById(R.id.buttonVolver);
        buttonCerrar = findViewById(R.id.buttonCerrar);

        // Inicializar elementos del juego
        gridSopaLetras = findViewById(R.id.gridSopaLetras);
        txtEncontradas = findViewById(R.id.txtEncontradas);
        txtTiempo = findViewById(R.id.txtTiempo);
        btnReiniciar = findViewById(R.id.btnReiniciar);
        btnPista = findViewById(R.id.btnPista);
        btnComprobar = findViewById(R.id.btnComprobar);

        // Inicializar todas las referencias de palabras
        palabra1 = findViewById(R.id.palabra1);
        palabra2 = findViewById(R.id.palabra2);
        palabra3 = findViewById(R.id.palabra3);
        palabra4 = findViewById(R.id.palabra4);
        palabra5 = findViewById(R.id.palabra5);
        palabra6 = findViewById(R.id.palabra6);
        palabra7 = findViewById(R.id.palabra7);
        palabra8 = findViewById(R.id.palabra8);
        palabra9 = findViewById(R.id.palabra9);
        palabra10 = findViewById(R.id.palabra10);

        btnReiniciar.setOnClickListener(v -> reiniciarJuego());
        btnPista.setOnClickListener(v -> mostrarPista());
        btnComprobar.setOnClickListener(v -> comprobarSeleccion());

        iniciarJuego();
        iniciarTemporizador();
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
        System.exit(0);
    }

    private void iniciarJuego() {
        // Limpiar grid
        gridSopaLetras.removeAllViews();

        // Inicializar matriz con letras aleatorias (incluyendo ç)
        String letrasDisponibles = "ABCDEFGHIJKLMNOPQRSTUVWXYZÇ";
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matrizLetras[i][j] = letrasDisponibles.charAt(random.nextInt(letrasDisponibles.length()));
            }
        }

        insertarPalabras();

        // TAMAÑO GRANDE FIJO PARA CELDAS
        int cellSize = 70;

        // Crear celdas visuales
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                TextView celda = new TextView(this);
                celda.setText(String.valueOf(matrizLetras[i][j]));
                celda.setTextSize(20);
                celda.setGravity(Gravity.CENTER);
                celda.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
                celda.setIncludeFontPadding(false);
                celda.setTextColor(Color.BLACK);
                celda.setPadding(0, 0, 0, 0);
                celda.setBackgroundResource(R.drawable.celda_sopa);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = cellSize;
                params.height = cellSize;
                params.setMargins(16, 6, 6, 16);
                params.setGravity(Gravity.CENTER);
                celda.setLayoutParams(params);

                final int fila = i;
                final int columna = j;
                celda.setOnClickListener(v -> {
                    seleccionarCelda(celda, fila, columna);
                });

                gridSopaLetras.addView(celda);
            }
        }

        // Limpiar listas
        palabrasEncontradas.clear();
        celdasSeleccionadas.clear();
        celdasEncontradas.clear();
        actualizarEstadisticas();
        actualizarListaPalabras();
        reiniciarEstilosPalabras();
    }

    private void insertarPalabras() {
        // Mezclar palabras para que aparezcan en orden diferente cada vez
        List<String> palabrasMezcladas = new ArrayList<>(palabras);
        Collections.shuffle(palabrasMezcladas);

        // Lista para almacenar las posiciones de las palabras insertadas
        List<PalabraPosicion> posicionesInsertadas = new ArrayList<>();

        // Intentar insertar todas las palabras
        for (String palabra : palabrasMezcladas) {
            boolean insertada = false;
            int intentos = 0;

            while (!insertada && intentos < 100) {
                int direccion = random.nextInt(3); // 0=horizontal, 1=vertical, 2=diagonal
                int fila = random.nextInt(12);
                int columna = random.nextInt(12);

                if (puedeInsertarPalabra(palabra, fila, columna, direccion, posicionesInsertadas)) {
                    insertarPalabraEnPosicion(palabra, fila, columna, direccion);
                    posicionesInsertadas.add(new PalabraPosicion(palabra, fila, columna, direccion));
                    insertada = true;
                }
                intentos++;
            }

            // Si no se pudo insertar, forzar en alguna posición disponible
            if (!insertada) {
                for (int dir = 0; dir < 3; dir++) {
                    for (int i = 0; i < 12; i++) {
                        for (int j = 0; j < 12; j++) {
                            if (puedeInsertarPalabra(palabra, i, j, dir, posicionesInsertadas)) {
                                insertarPalabraEnPosicion(palabra, i, j, dir);
                                posicionesInsertadas.add(new PalabraPosicion(palabra, i, j, dir));
                                insertada = true;
                                break;
                            }
                        }
                        if (insertada) break;
                    }
                    if (insertada) break;
                }
            }
        }
    }

    // Clase auxiliar para almacenar posiciones de palabras
    private class PalabraPosicion {
        String palabra;
        int fila;
        int columna;
        int direccion;

        PalabraPosicion(String palabra, int fila, int columna, int direccion) {
            this.palabra = palabra;
            this.fila = fila;
            this.columna = columna;
            this.direccion = direccion;
        }
    }

    private boolean puedeInsertarPalabra(String palabra, int fila, int columna, int direccion, List<PalabraPosicion> posicionesExistentes) {
        int longitud = palabra.length();

        // Verificar límites del grid
        switch (direccion) {
            case 0: // Horizontal
                if (columna + longitud > 12) return false;
                break;
            case 1: // Vertical
                if (fila + longitud > 12) return false;
                break;
            case 2: // Diagonal
                if (fila + longitud > 12 || columna + longitud > 12) return false;
                break;
            default:
                return false;
        }

        // Verificar que no se superponga con palabras existentes en la misma posición
        for (PalabraPosicion pos : posicionesExistentes) {
            if (seSuperponen(palabra, fila, columna, direccion, pos)) {
                return false;
            }
        }

        return true;
    }

    private boolean seSuperponen(String nuevaPalabra, int nuevaFila, int nuevaColumna, int nuevaDir, PalabraPosicion existente) {
        // Verificar si la nueva palabra se superpone con una existente
        for (int i = 0; i < nuevaPalabra.length(); i++) {
            int filaNueva = nuevaFila;
            int columnaNueva = nuevaColumna;

            switch (nuevaDir) {
                case 0: columnaNueva += i; break;
                case 1: filaNueva += i; break;
                case 2: filaNueva += i; columnaNueva += i; break;
            }

            for (int j = 0; j < existente.palabra.length(); j++) {
                int filaExistente = existente.fila;
                int columnaExistente = existente.columna;

                switch (existente.direccion) {
                    case 0: columnaExistente += j; break;
                    case 1: filaExistente += j; break;
                    case 2: filaExistente += j; columnaExistente += j; break;
                }

                if (filaNueva == filaExistente && columnaNueva == columnaExistente) {
                    // Solo permitir superposición si las letras son iguales
                    if (nuevaPalabra.charAt(i) != existente.palabra.charAt(j)) {
                        return true; // Superposición conflictiva
                    }
                }
            }
        }
        return false;
    }

    private void insertarPalabraEnPosicion(String palabra, int fila, int columna, int direccion) {
        switch (direccion) {
            case 0: // Horizontal
                for (int i = 0; i < palabra.length(); i++) {
                    matrizLetras[fila][columna + i] = palabra.charAt(i);
                }
                break;

            case 1: // Vertical
                for (int i = 0; i < palabra.length(); i++) {
                    matrizLetras[fila + i][columna] = palabra.charAt(i);
                }
                break;

            case 2: // Diagonal
                for (int i = 0; i < palabra.length(); i++) {
                    matrizLetras[fila + i][columna + i] = palabra.charAt(i);
                }
                break;
        }
    }

    private void reiniciarEstilosPalabras() {
        TextView[] todasPalabras = {palabra1, palabra2, palabra3, palabra4, palabra5,
                palabra6, palabra7, palabra8, palabra9, palabra10};

        for (TextView tv : todasPalabras) {
            tv.setTextColor(getResources().getColor(R.color.md_amber_400));
            tv.setPaintFlags(tv.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }
    }

    private void seleccionarCelda(TextView celda, int fila, int columna) {
        // Si la celda ya está marcada como encontrada (verde), NO permitir deseleccionarla
        if (celdasEncontradas.contains(celda)) {
            // Pero SÍ permitir que se seleccione para otras palabras
            if (!celdasSeleccionadas.contains(celda)) {
                celda.setBackgroundColor(Color.YELLOW);
                celdasSeleccionadas.add(celda);
            }
            return;
        }

        if (celdasSeleccionadas.contains(celda)) {
            // Deseleccionar solo si NO es una celda encontrada
            celda.setBackgroundResource(R.drawable.celda_sopa);
            celdasSeleccionadas.remove(celda);
        } else {
            // Seleccionar
            celda.setBackgroundColor(Color.YELLOW);
            celdasSeleccionadas.add(celda);
        }
    }

    private void comprobarSeleccion() {
        if (celdasSeleccionadas.size() < 2) {
            Toast.makeText(this, "Selecciona al menos 2 letras", Toast.LENGTH_SHORT).show();
            return;
        }

        // Construir la palabra seleccionada
        StringBuilder palabraSeleccionada = new StringBuilder();
        for (TextView celda : celdasSeleccionadas) {
            palabraSeleccionada.append(celda.getText().toString());
        }

        String palabraStr = palabraSeleccionada.toString();
        String palabraReversa = new StringBuilder(palabraStr).reverse().toString();

        // Verificar si coincide con alguna palabra
        for (String palabra : palabras) {
            if (!palabrasEncontradas.contains(palabra) &&
                    (palabra.equals(palabraStr) || palabra.equals(palabraReversa))) {

                palabrasEncontradas.add(palabra);

                // Marcar celdas como encontradas
                for (TextView celda : celdasSeleccionadas) {
                    // Solo cambiar a verde si no está ya en verde
                    if (!celdasEncontradas.contains(celda)) {
                        celda.setBackgroundColor(Color.GREEN);
                        celda.setTextColor(Color.WHITE);
                        celdasEncontradas.add(celda);
                    }
                }

                actualizarEstadisticas();
                actualizarListaPalabras();

                // Limpiar selección actual
                for (TextView celda : celdasSeleccionadas) {
                    if (celdasEncontradas.contains(celda)) {
                        celda.setBackgroundColor(Color.GREEN);
                    }
                }
                celdasSeleccionadas.clear();

                if (palabrasEncontradas.size() == palabrasTotales) {
                    mostrarMensajeGanador();
                }

                Toast.makeText(this, "¡Encontraste: " + palabra + "!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Si no coincide, deseleccionar SOLO las celdas que no están encontradas
        for (TextView celda : celdasSeleccionadas) {
            if (!celdasEncontradas.contains(celda)) {
                celda.setBackgroundResource(R.drawable.celda_sopa);
                celda.setTextColor(Color.BLACK);
            } else {
                // Si es una celda encontrada, mantenerla en verde
                celda.setBackgroundColor(Color.GREEN);
            }
        }
        celdasSeleccionadas.clear();
        Toast.makeText(this, "Palabra no encontrada", Toast.LENGTH_SHORT).show();
    }

    private void mostrarPista() {
        for (String palabra : palabras) {
            if (!palabrasEncontradas.contains(palabra)) {
                Toast.makeText(this,
                        "Pista: " + palabra + " tiene " + palabra.length() + " letras",
                        Toast.LENGTH_SHORT).show();
                return;
            }
        }
        Toast.makeText(this, "¡Ya encontraste todas las palabras!", Toast.LENGTH_SHORT).show();
    }

    private void reiniciarJuego() {
        segundosTranscurridos = 0;
        txtTiempo.setText("Tiempo: 00:00");
        iniciarJuego();

        if (temporizador != null) {
            temporizador.cancel();
        }
        iniciarTemporizador();
    }

    private void iniciarTemporizador() {
        temporizador = new CountDownTimer(Long.MAX_VALUE, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                segundosTranscurridos++;
                int minutos = segundosTranscurridos / 60;
                int segundos = segundosTranscurridos % 60;
                txtTiempo.setText(String.format("Tiempo: %02d:%02d", minutos, segundos));
            }

            @Override
            public void onFinish() {}
        }.start();
    }

    private void actualizarEstadisticas() {
        txtEncontradas.setText("Encontradas: " + palabrasEncontradas.size() + "/" + palabrasTotales);
    }

    private void actualizarListaPalabras() {
        // Marcar palabras encontradas
        if (palabrasEncontradas.contains("EWÇXA")) {
            palabra1.setTextColor(Color.GREEN);
            palabra1.setPaintFlags(palabra1.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("JIBA")) {
            palabra2.setTextColor(Color.GREEN);
            palabra2.setPaintFlags(palabra2.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("KITE")) {
            palabra3.setTextColor(Color.GREEN);
            palabra3.setPaintFlags(palabra3.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("ATALX")) {
            palabra4.setTextColor(Color.GREEN);
            palabra4.setPaintFlags(palabra4.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("UH")) {
            palabra5.setTextColor(Color.GREEN);
            palabra5.setPaintFlags(palabra5.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("LUUÇX")) {
            palabra6.setTextColor(Color.GREEN);
            palabra6.setPaintFlags(palabra6.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("ALKU")) {
            palabra7.setTextColor(Color.GREEN);
            palabra7.setPaintFlags(palabra7.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("PIÇKWE")) {
            palabra8.setTextColor(Color.GREEN);
            palabra8.setPaintFlags(palabra8.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("KIWE")) {
            palabra9.setTextColor(Color.GREEN);
            palabra9.setPaintFlags(palabra9.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        if (palabrasEncontradas.contains("KUBX")) {
            palabra10.setTextColor(Color.GREEN);
            palabra10.setPaintFlags(palabra10.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
    }

    private void mostrarMensajeGanador() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("¡Felicidades!")
                .setMessage("¡Has encontrado todas las " + palabrasTotales + " palabras en " +
                        segundosTranscurridos + " segundos!")
                .setPositiveButton("Jugar de nuevo", (dialog, which) -> reiniciarJuego())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (temporizador != null) {
            temporizador.cancel();
        }
    }
}
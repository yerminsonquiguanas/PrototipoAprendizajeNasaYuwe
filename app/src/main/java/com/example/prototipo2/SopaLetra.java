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
import java.util.List;
import java.util.Random;

public class SopaLetra extends AppCompatActivity {

    private Button buttonSalir, buttonVolver, buttonCerrar;
    private GridLayout gridSopaLetras;
    private TextView txtEncontradas, txtTiempo;
    private Button btnReiniciar, btnPista, btnComprobar;
    private TextView palabra1, palabra2, palabra3;

    private char[][] matrizLetras = new char[12][12];
    private List<String> palabras = Arrays.asList("ANDROID", "JAVA", "KOTLIN");
    private List<String> palabrasEncontradas = new ArrayList<>();
    private List<TextView> celdasSeleccionadas = new ArrayList<>();
    private int palabrasTotales = 3;
    private CountDownTimer temporizador;
    private int segundosTranscurridos = 0;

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
        palabra1 = findViewById(R.id.palabra1);
        palabra2 = findViewById(R.id.palabra2);
        palabra3 = findViewById(R.id.palabra3);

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

        // Inicializar matriz con letras aleatorias
        Random random = new Random();
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matrizLetras[i][j] = (char) ('A' + random.nextInt(26));
            }
        }

        insertarPalabras();

        // TAMAÑO GRANDE FIJO PARA CELDAS
        int cellSize = 70; // Aumentado de 50 a 70 píxeles

        // Crear celdas visuales MÁS GRANDES
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                TextView celda = new TextView(this);
                celda.setText(String.valueOf(matrizLetras[i][j]));
                celda.setTextSize(24);  // Aumentado de 18 a 24 para mejor visualización

                // TRES MÉTODOS PARA CENTRAR:
                celda.setGravity(Gravity.CENTER);  // Centra dentro del TextView
                celda.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);  // Alineación de texto
                celda.setIncludeFontPadding(false);  // Elimina padding extra de fuente

                celda.setTextColor(Color.BLACK);

                // AJUSTAR PADDING - importante para el centrado:
                // Si el texto aún no se centra bien, ajusta estos valores:
                celda.setPadding(0, 0, 0, 0);  // Prueba con 0 primero

                // O si necesitas padding, usa valores simétricos:
                // celda.setPadding(10, 10, 10, 10);

                celda.setBackgroundResource(R.drawable.celda_sopa);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = cellSize;
                params.height = cellSize;
                params.setMargins(16, 6, 6, 16);

                // También asegurar que el LayoutParams tenga gravity:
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

        // Limpiar lista de encontradas
        palabrasEncontradas.clear();
        celdasSeleccionadas.clear();
        actualizarEstadisticas();
        actualizarListaPalabras();
    }

    private void insertarPalabras() {
        // Insertar ANDROID horizontalmente
        String android = "ANDROID";
        for (int i = 0; i < android.length(); i++) {
            matrizLetras[2][i + 2] = android.charAt(i);
        }

        // Insertar JAVA verticalmente
        String java = "JAVA";
        for (int i = 0; i < java.length(); i++) {
            matrizLetras[i + 5][8] = java.charAt(i);
        }

        // Insertar KOTLIN diagonalmente
        String kotlin = "KOTLIN";
        for (int i = 0; i < kotlin.length(); i++) {
            matrizLetras[i + 6][i + 1] = kotlin.charAt(i);
        }
    }

    private void seleccionarCelda(TextView celda, int fila, int columna) {
        if (celdasSeleccionadas.contains(celda)) {
            // Deseleccionar
            celda.setBackgroundResource(R.drawable.celda_sopa);
            celdasSeleccionadas.remove(celda);
        } else {
            // Seleccionar
            celda.setBackgroundColor(Color.YELLOW);
            celdasSeleccionadas.add(celda);
        }
    }

    private void comprobarSeleccion() {
        if (celdasSeleccionadas.size() < 2) return;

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
                    celda.setBackgroundColor(Color.GREEN);
                    celda.setTextColor(Color.WHITE);
                }

                actualizarEstadisticas();
                actualizarListaPalabras();

                if (palabrasEncontradas.size() == palabrasTotales) {
                    mostrarMensajeGanador();
                }

                celdasSeleccionadas.clear();
                return;
            }
        }

        // Si no coincide, deseleccionar
        for (TextView celda : celdasSeleccionadas) {
            celda.setBackgroundResource(R.drawable.celda_sopa);
        }
        celdasSeleccionadas.clear();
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
        if (palabrasEncontradas.contains("ANDROID")) {
            palabra1.setTextColor(Color.GREEN);
            palabra1.setPaintFlags(palabra1.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        if (palabrasEncontradas.contains("JAVA")) {
            palabra2.setTextColor(Color.GREEN);
            palabra2.setPaintFlags(palabra2.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        if (palabrasEncontradas.contains("KOTLIN")) {
            palabra3.setTextColor(Color.GREEN);
            palabra3.setPaintFlags(palabra3.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
    }

    private void mostrarMensajeGanador() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("¡Felicidades!")
                .setMessage("Has encontrado todas las palabras en " +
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
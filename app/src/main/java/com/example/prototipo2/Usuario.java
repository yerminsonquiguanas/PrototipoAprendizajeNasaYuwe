package com.example.prototipo2;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Usuario extends AppCompatActivity {

    private TextView textViewUsuarioActual, textViewPasswordEncriptada;
    private EditText editTextNuevoUsuario, editTextNuevaPassword, editTextConfirmarPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuario);

        // Mantener pantalla encendida
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        // Inicializar vistas
        inicializarVistas();

        // Mostrar datos del usuario actual
        mostrarDatosUsuario();
    }

    private void inicializarVistas() {
        textViewUsuarioActual = findViewById(R.id.textViewUsuarioActual);
        textViewPasswordEncriptada = findViewById(R.id.textViewPasswordEncriptada);
        editTextNuevoUsuario = findViewById(R.id.editTextNuevoUsuario);
        editTextNuevaPassword = findViewById(R.id.editTextNuevaPassword);
        editTextConfirmarPassword = findViewById(R.id.editTextConfirmarPassword);
    }

    private void mostrarDatosUsuario() {
        try {
            // Obtener datos de SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("MisPreferencias", MODE_PRIVATE);
            String usuario = sharedPreferences.getString("usuario", "No registrado");
            String password = sharedPreferences.getString("contrasena", "");

            // Mostrar usuario
            textViewUsuarioActual.setText(usuario);

            // Mostrar contraseña encriptada
            String passwordEncriptada = encriptarPassword(password);
            textViewPasswordEncriptada.setText(passwordEncriptada);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al cargar datos", Toast.LENGTH_SHORT).show();
        }
    }

    private String encriptarPassword(String password) {
        if (password == null || password.isEmpty()) {
            return "••••••••";
        }

        try {
            // Usar SHA-256 para encriptar
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());

            // Convertir a hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            // Mostrar formato enmascarado
            String hashCompleto = hexString.toString();
            int mitad = hashCompleto.length() / 2;
            String primeraMitad = hashCompleto.substring(0, Math.min(4, mitad));
            String segundaMitad = hashCompleto.substring(Math.max(0, hashCompleto.length() - 4));

            return "••" + primeraMitad + "••••" + segundaMitad + "••";

        } catch (NoSuchAlgorithmException e) {
            return "••••••••";
        }
    }

    public void actualizarDatos(View view) {
        try {
            String nuevoUsuario = editTextNuevoUsuario.getText().toString().trim();
            String nuevaPassword = editTextNuevaPassword.getText().toString().trim();
            String confirmarPassword = editTextConfirmarPassword.getText().toString().trim();

            // Validar que al menos un campo tenga datos
            if (nuevoUsuario.isEmpty() && nuevaPassword.isEmpty() && confirmarPassword.isEmpty()) {
                Toast.makeText(this, "Complete al menos un campo para actualizar", Toast.LENGTH_SHORT).show();
                return;
            }

            // Si se ingresa nueva contraseña, validar confirmación
            if (!nuevaPassword.isEmpty()) {
                if (confirmarPassword.isEmpty()) {
                    Toast.makeText(this, "Debe confirmar la nueva contraseña", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!nuevaPassword.equals(confirmarPassword)) {
                    Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (nuevaPassword.length() < 4) {
                    Toast.makeText(this, "La contraseña debe tener al menos 4 caracteres", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            // Obtener datos actuales
            SharedPreferences sharedPreferences = getSharedPreferences("MisPreferencias", MODE_PRIVATE);
            String usuarioActual = sharedPreferences.getString("usuario", "");
            String passwordActual = sharedPreferences.getString("contrasena", "");

            // Preparar nuevos valores
            String usuarioFinal = nuevoUsuario.isEmpty() ? usuarioActual : nuevoUsuario;
            String passwordFinal = nuevaPassword.isEmpty() ? passwordActual : nuevaPassword;

            // Guardar en SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("usuario", usuarioFinal);
            editor.putString("contrasena", passwordFinal);
            editor.apply();

            // Actualizar la vista
            mostrarDatosUsuario();

            // Limpiar campos
            editTextNuevoUsuario.setText("");
            editTextNuevaPassword.setText("");
            editTextConfirmarPassword.setText("");

            Toast.makeText(this, "✓ Datos actualizados", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Error al actualizar datos", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    public void VolMenu(View view) {
        finish(); // Cierra esta actividad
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
}
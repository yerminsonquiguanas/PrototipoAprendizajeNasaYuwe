package com.example.prototipo2;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DiccionarioHelper {
    private static final String TAG = "DiccionarioHelper";
    private Map<String, List<String>> diccionarioEspaniolANasa;
    private Map<String, List<String>> diccionarioNasaAEspaniol;
    private boolean cargado = false;
    private int totalPalabras = 0;

    public DiccionarioHelper() {
        diccionarioEspaniolANasa = new HashMap<>();
        diccionarioNasaAEspaniol = new HashMap<>();
    }

    public boolean cargarDiccionario(AssetManager assetManager) {
        if (cargado) return true;

        BufferedReader reader = null;

        try {
            Log.d(TAG, "Intentando cargar diccionario...");

            InputStream is = assetManager.open("diccionario_nasa_yuwe_final.csv");
            reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));

            String linea;
            boolean primeraLinea = true;
            totalPalabras = 0;

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");
                if (partes.length >= 2) {
                    String definicion = limpiarDefinicion(partes[0].trim());
                    String palabraNasa = partes[1].trim(); // ¡NO limpiar! Mantener completa

                    if (!definicion.isEmpty() && !palabraNasa.isEmpty()) {
                        // Agregar al diccionario Español -> Nasa
                        agregarPalabra(diccionarioEspaniolANasa, definicion, palabraNasa);

                        // Agregar al diccionario Nasa -> Español
                        agregarPalabra(diccionarioNasaAEspaniol, palabraNasa, definicion);

                        totalPalabras++;

                        // DEBUG: Ver palabras compuestas
                        if (palabraNasa.contains(" ")) {
                            Log.d(TAG, "Palabra compuesta: '" + definicion + "' = '" + palabraNasa + "'");
                        }
                    }
                }
            }

            cargado = true;
            Log.d(TAG, " Diccionario cargado: " + totalPalabras + " palabras");
            Log.d(TAG, " Palabras en español: " + diccionarioEspaniolANasa.size());
            Log.d(TAG, " Palabras en Nasa: " + diccionarioNasaAEspaniol.size());
            return true;

        } catch (IOException e) {
            Log.e(TAG, " Error al cargar diccionario: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private String limpiarDefinicion(String texto) {
        // Eliminar puntos al final
        texto = texto.replaceAll("\\.$", "");
        texto = texto.replaceAll("�", "");
        texto = texto.trim();

        // Tomar solo la primera palabra si hay varias (para la definición en español)
        if (texto.contains(",")) {
            texto = texto.split(",")[0].trim();
        }
        if (texto.contains(";")) {
            texto = texto.split(";")[0].trim();
        }
        if (texto.contains(".")) {
            texto = texto.split("\\.")[0].trim();
        }

        return texto.toLowerCase();
    }

    // ¡ELIMINADO! Ya no limpiamos las palabras en Nasa
    // private String limpiarPalabraNasa(String texto) { ... }

    private void agregarPalabra(Map<String, List<String>> diccionario, String clave, String valor) {
        if (!diccionario.containsKey(clave)) {
            diccionario.put(clave, new ArrayList<>());
        }
        List<String> valores = diccionario.get(clave);
        if (!valores.contains(valor)) {
            valores.add(valor);
        }
    }

    /**
     * Busca UNA PALABRA EXACTA en el diccionario
     */
    public String buscarPalabraExacta(String consulta) {
        consulta = consulta.toLowerCase().trim();

        // Buscar coincidencia EXACTA en Español -> Nasa
        if (diccionarioEspaniolANasa.containsKey(consulta)) {
            List<String> traducciones = diccionarioEspaniolANasa.get(consulta);
            String traduccion = traducciones.get(0);

            // Verificar si es palabra compuesta
            if (traduccion.contains(" ")) {
                return "✨ *" + consulta + "* en Nasa Yuwe se dice **\"" + traduccion + "\"**";
            } else {
                return "✨ *" + consulta + "* en Nasa Yuwe se dice **" + traduccion + "**";
            }
        }

        // Buscar coincidencia EXACTA en Nasa -> Español
        if (diccionarioNasaAEspaniol.containsKey(consulta)) {
            List<String> significados = diccionarioNasaAEspaniol.get(consulta);
            String significado = significados.get(0);
            return "✨ *" + consulta + "* significa **" + significado + "** en español";
        }

        return null;
    }

    /**
     * Buscar ignorando tildes y caracteres especiales
     */
    public String buscarPalabraFlexible(String consulta) {
        consulta = consulta.toLowerCase().trim();

        // Normalizar la consulta (quitar tildes)
        String consultaNormalizada = normalizarTexto(consulta);

        // Buscar en español
        for (Map.Entry<String, List<String>> entry : diccionarioEspaniolANasa.entrySet()) {
            String palabraEspaniol = entry.getKey();
            String palabraNormalizada = normalizarTexto(palabraEspaniol);

            if (palabraNormalizada.equals(consultaNormalizada)) {
                List<String> traducciones = entry.getValue();
                String traduccion = traducciones.get(0);

                if (traduccion.contains(" ")) {
                    return "✨ *" + palabraEspaniol + "* en Nasa Yuwe se dice **\"" + traduccion + "\"**";
                } else {
                    return "✨ *" + palabraEspaniol + "* en Nasa Yuwe se dice **" + traduccion + "**";
                }
            }
        }

        // Buscar en Nasa
        for (Map.Entry<String, List<String>> entry : diccionarioNasaAEspaniol.entrySet()) {
            String palabraNasa = entry.getKey();
            String palabraNormalizada = normalizarTexto(palabraNasa);

            if (palabraNormalizada.equals(consultaNormalizada)) {
                List<String> significados = entry.getValue();
                return "✨ *" + palabraNasa + "* significa **" + significados.get(0) + "** en español";
            }
        }

        return null;
    }

    private String normalizarTexto(String texto) {
        return texto
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u")
                .replace("ü", "u")
                .replace("ñ", "n")
                .replace("ç", "c")
                .replace("ã", "a")
                .replace("õ", "o")
                .replace("ũ", "u")
                .replace(" ", ""); // Quitar espacios para comparar
    }

    public String buscarPalabra(String consulta) {
        // Primero intentar búsqueda exacta
        String resultado = buscarPalabraExacta(consulta);
        if (resultado != null) return resultado;

        // Si no, intentar búsqueda flexible
        resultado = buscarPalabraFlexible(consulta);
        if (resultado != null) return resultado;

        return null;
    }

    public boolean estaCargado() {
        return cargado;
    }

    public int getTotalPalabras() {
        return totalPalabras;
    }
}
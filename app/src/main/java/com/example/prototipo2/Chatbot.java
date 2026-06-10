package com.example.prototipo2;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Chatbot extends AppCompatActivity {

    private RecyclerView recyclerViewChat;
    private EditText editTextMensaje;
    private Button buttonEnviar;
    private ProgressBar progressBar;

    private ChatAdapter chatAdapter;
    private List<ChatMessage> mensajes;
    private DiccionarioHelper diccionario;

    // Variables para mantener el contexto de la conversación
    private String ultimaPalabraConsultada = "";
    private int contadorConsultas = 0;
    private Set<String> palabrasAprendidas = new HashSet<>();
    private Handler handler = new Handler();

    // Mensajes de despedida y cierre variados
    private final String[] MENSAJES_DESPEDIDA = {
            "¡pay! (Gracias) ¿En qué más puedo ayudarte?",
            "¡Un placer enseñarte Nasa Yuwe! ¿Otra palabra que quieras aprender?",
            "Siempre es bonito compartir nuestro idioma. ¿Qué más te gustaría saber?",
            "¡weçxa! (Gracias por preguntar) ¿Sigamos aprendiendo?",
            "Weweka siempre aquí para ti. ¿Qué otra palabra buscas?",
            "¡Qué alegría enseñarte! ¿Continuamos con otra palabra?",
            "Nuestro idioma es hermoso, ¿quieres aprender otra palabra?",
            "¡Me encanta que quieras aprender Nasa Yuwe! ¿Otra más?"
    };

    // Mensajes de bienvenida variados
    private final String[] MENSAJES_BIENVENIDA = {
            "¡Hola! Soy Weweka, tu guía en el idioma Nasa Yuwe. Tengo %d palabras en mi diccionario. ¿Qué palabra te gustaría aprender hoy?",
            "¡Weweka aquí! Guardiana de %d palabras en Nasa Yuwe. ¿Qué significado buscas?",
            "¡Bienvenido/a! Conozco %d palabras de nuestro hermoso idioma. ¿Cuál quieres explorar?",
            "¡Qué gusto verte! Tengo %d palabras Nasa Yuwe para compartir. ¿Por dónde empezamos?",
            "¡Hola! Soy tu asistente Weweka. %d palabras me acompañan hoy. ¿Cuál te enseño?"
    };

    // Mensajes cuando no encuentra la palabra
    private final String[] MENSAJES_NO_ENCONTRADA = {
            "Uy, esa palabra no la tengo en mi diccionario aún. ¿Quieres intentar con otra?",
            "Lo siento, no conozco '%s'. ¿Puedes probar con otra palabra?",
            "Todavía no he aprendido '%s'. ¿Me ayudas a aprenderla? Mientras, ¿pruebas con otra?",
            "Esa palabra no está en mi memoria. ¿Qué te parece si buscas otra?",
            "No encontré '%s' en mis registros. Los mayores Nasa tal vez la conozcan. ¿Otra palabra?"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        inicializarVistas();
        configurarRecyclerView();
        configurarListeners();

        // Inicializar diccionario
        diccionario = new DiccionarioHelper();
        boolean exito = diccionario.cargarDiccionario(getAssets());

        // Mensaje de bienvenida personalizado
        String bienvenida;
        if (exito) {
            int totalPalabras = diccionario.getTotalPalabras();
            int randomIndex = new Random().nextInt(MENSAJES_BIENVENIDA.length);
            bienvenida = String.format(MENSAJES_BIENVENIDA[randomIndex], totalPalabras);
        } else {
            bienvenida = "¡Hola! Soy Weweka. Estoy teniendo problemas para cargar mi diccionario.Contactate con el soporte⚠️";
        }

        mensajes.add(new ChatMessage(bienvenida, false));
        chatAdapter.notifyDataSetChanged();

        // Simular que el bot está escribiendo después de 3 segundos
        sugerirAyudaInicial();
    }

    private void sugerirAyudaInicial() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mensajes.size() == 1) { // Solo si no ha interactuado aún
                    mensajes.add(new ChatMessage(
                            "**¿Sabías que...**\n\n" +
                                    "Puedes preguntarme de muchas formas:\n" +
                                    "• ¿Cómo se dice *casa* en Nasa Yuwe?\n" +
                                    "• Traduce *perro* a Nasa Yuwe\n" +
                                    "• Qué significa *atalx*\n\n" +
                                    "¡Inténtalo!", false));
                    chatAdapter.notifyItemInserted(mensajes.size() - 1);
                    recyclerViewChat.smoothScrollToPosition(mensajes.size() - 1);
                }
            }
        }, 3000);
    }

    private void inicializarVistas() {
        recyclerViewChat = findViewById(R.id.recyclerViewChat);
        editTextMensaje = findViewById(R.id.editTextMensaje);
        buttonEnviar = findViewById(R.id.buttonEnviar);
        progressBar = findViewById(R.id.progressBar);

        mensajes = new ArrayList<>();
    }

    private void configurarRecyclerView() {
        chatAdapter = new ChatAdapter(mensajes);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);
        recyclerViewChat.setLayoutManager(layoutManager);
        recyclerViewChat.setAdapter(chatAdapter);
    }

    private void configurarListeners() {
        buttonEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enviarMensaje();
            }
        });

        editTextMensaje.setOnEditorActionListener((v, actionId, event) -> {
            enviarMensaje();
            return true;
        });
    }

    private void enviarMensaje() {
        String mensaje = editTextMensaje.getText().toString().trim();

        if (mensaje.isEmpty()) {
            Toast.makeText(this, "Escribe un mensaje", Toast.LENGTH_SHORT).show();
            return;
        }

        // Agregar mensaje del usuario
        mensajes.add(new ChatMessage(mensaje, true));
        chatAdapter.notifyItemInserted(mensajes.size() - 1);
        recyclerViewChat.smoothScrollToPosition(mensajes.size() - 1);

        editTextMensaje.setText("");
        mostrarCargando(true);

        // Simular que está escribiendo
        editTextMensaje.setHint("Weweka está escribiendo...");

        // Procesar mensaje con delay para simular pensamiento
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                procesarMensajeLocal(mensaje);
                editTextMensaje.setHint("Escribe tu pregunta...");
            }
        }, 600);
    }

    private void procesarMensajeLocal(String mensaje) {
        String respuesta;
        String mensajeLower = mensaje.toLowerCase().trim();

        try {
            // Verificar saludos y agradecimientos
            if (esSaludo(mensajeLower)) {
                respuesta = obtenerSaludoAleatorio();
            }
            else if (esAgradecimiento(mensajeLower)) {
                respuesta = obtenerAgradecimientoAleatorio();
                contadorConsultas = 0; // Resetear contador
            }
            else if (esDespedida(mensajeLower)) {
                respuesta = obtenerDespedidaAleatoria();
            }
            else if (mensajeLower.contains("ayuda") || mensajeLower.contains("help") ||
                    mensajeLower.contains("qué puedes hacer") || mensajeLower.contains("que puedes hacer")) {
                respuesta = mostrarAyuda();
            }
            else if (mensajeLower.contains("cuántas") && mensajeLower.contains("palabras")) {
                respuesta = String.format("Actualmente tengo **%d palabras** en mi diccionario. ¿Quieres aprender alguna?",
                        diccionario.getTotalPalabras());
            }
            else {
                // Extraer la palabra a buscar
                String palabraBuscada = extraerPalabra(mensaje, mensajeLower);

                if (!palabraBuscada.isEmpty()) {
                    ultimaPalabraConsultada = palabraBuscada;
                    contadorConsultas++;
                    palabrasAprendidas.add(palabraBuscada);

                    // Buscar en el diccionario
                    String traduccion = diccionario.buscarPalabra(palabraBuscada);

                    if (traduccion != null && !traduccion.contains("no encontré")) {
                        respuesta = traduccion + "\n\n" + obtenerMensajeSeguimiento();
                    } else {
                        // No encontró la palabra
                        int randomIndex = new Random().nextInt(MENSAJES_NO_ENCONTRADA.length);
                        respuesta = String.format(MENSAJES_NO_ENCONTRADA[randomIndex], palabraBuscada);
                    }
                } else {
                    respuesta = "No entendí qué palabra quieres traducir.\n\n" +
                            "**Ejemplos:**\n" +
                            "• ¿Cómo se dice *casa* en Nasa Yuwe?\n" +
                            "• Traduce *agua*\n" +
                            "• Qué significa *atalx*";
                }
            }

        } catch (Exception e) {
            respuesta = "Lo siento, tuve un problema procesando tu mensaje. ¿Puedes repetirlo? 🔄";
            e.printStackTrace();
        }

        // Agregar respuesta del bot
        mensajes.add(new ChatMessage(respuesta, false));
        chatAdapter.notifyItemInserted(mensajes.size() - 1);
        recyclerViewChat.smoothScrollToPosition(mensajes.size() - 1);
        mostrarCargando(false);

        // Sugerir palabra aleatoria después de 3 interacciones
        if (contadorConsultas % 3 == 0 && contadorConsultas > 0) {
            sugerirPalabraAleatoria();
        }
    }

    private String extraerPalabra(String mensajeOriginal, String mensajeLower) {
        // Eliminar frases comunes
        String consultaLimpia = mensajeLower
                .replace("cómo se dice", "")
                .replace("como se dice", "")
                .replace("cómo se escribe", "")
                .replace("como se escribe", "")
                .replace("qué significa", "")
                .replace("que significa", "")
                .replace("traduce", "")
                .replace("traducir", "")
                .replace("traducción", "")
                .replace("traduccion", "")
                .replace("en nasa yuwe", "")
                .replace("en nasayuwe", "")
                .replace("a nasa yuwe", "")
                .replace("a nasayuwe", "")
                .replace("al nasa yuwe", "")
                .replace("al nasayuwe", "")
                .replace("nasa yuwe", "")
                .replace("nasayuwe", "")
                .replace("significado de", "")
                .replace("?", "")
                .replace("¡", "")
                .replace("¿", "")
                .trim();

        // Eliminar artículos y preposiciones comunes
        consultaLimpia = consultaLimpia
                .replace("la ", "")
                .replace("el ", "")
                .replace("los ", "")
                .replace("las ", "")
                .replace("un ", "")
                .replace("una ", "")
                .replace("unos ", "")
                .replace("unas ", "")
                .trim();

        // Si la consulta tiene comillas, extraer el contenido
        if (mensajeOriginal.contains("\"")) {
            int start = mensajeOriginal.indexOf("\"") + 1;
            int end = mensajeOriginal.indexOf("\"", start);
            if (end > start) {
                return mensajeOriginal.substring(start, end).trim().toLowerCase();
            }
        }

        // Si la consulta tiene comillas simples
        if (mensajeOriginal.contains("'")) {
            int start = mensajeOriginal.indexOf("'") + 1;
            int end = mensajeOriginal.indexOf("'", start);
            if (end > start) {
                return mensajeOriginal.substring(start, end).trim().toLowerCase();
            }
        }

        return consultaLimpia;
    }

    private boolean esSaludo(String mensaje) {
        String[] saludos = {"hola", "buenos", "buenas", "saludos", "qué tal", "que tal",
                "hey", "buen día", "buena", "weweka", "kiwe"};
        for (String saludo : saludos) {
            if (mensaje.contains(saludo)) {
                return true;
            }
        }
        return false;
    }

    private boolean esAgradecimiento(String mensaje) {
        String[] agradecimientos = {"gracias", "thank", "thanks", "pay", "weçxa"};
        for (String gracias : agradecimientos) {
            if (mensaje.contains(gracias)) {
                return true;
            }
        }
        return false;
    }

    private boolean esDespedida(String mensaje) {
        String[] despedidas = {"adiós", "adios", "bye", "hasta luego", "nos vemos", "chao"};
        for (String despedida : despedidas) {
            if (mensaje.contains(despedida)) {
                return true;
            }
        }
        return false;
    }

    private String obtenerSaludoAleatorio() {
        String[] saludos = {
                "¡Hola! ¿Qué palabra te gustaría aprender hoy?",
                "¡Weweka! Cuéntame, ¿qué palabra Nasa Yuwe buscas?",
                "¡Qué bueno verte! ¿En qué palabra puedo ayudarte hoy?",
                "¡Hola, hola! Lista para enseñarte Nasa Yuwe. ¿Qué necesitas?",
                "¡Bienvenido/a! Tengo muchas palabras bonitas para compartir. ¿Cuál quieres?"
        };
        return saludos[new Random().nextInt(saludos.length)];
    }

    private String obtenerAgradecimientoAleatorio() {
        String[] agradecimientos = {
                "¡weçxa! (Gracias a ti) ¿Qué otra palabra te gustaría conocer?",
                "¡Un placer ayudarte! ¿Continuamos con otra palabra?",
                "Siempre es bonito que aprecien nuestro idioma. ¿Otra más? ",
                "¡pay! Me alegra que te interese el Nasa Yuwe. ¿Seguimos? ",
                "Gracias a ti por preguntar. ¿Qué más quieres aprender? "
        };
        return agradecimientos[new Random().nextInt(agradecimientos.length)];
    }

    private String obtenerDespedidaAleatoria() {
        String[] despedidas = {
                "¡Hasta luego! Vuelve cuando quieras aprender más Nasa Yuwe. ",
                "¡Nos vemos! Recuerda, nuestro idioma vive en ti también. ",
                "¡Chao! Fue un gusto compartir contigo. ¡Kiwe weçxa! ",
                "Hasta pronto. Siempre serás bienvenido/a a aprender nuestra lengua. ",
                "¡Adiós! Que los espíritus de los mayores te acompañen. "
        };
        return despedidas[new Random().nextInt(despedidas.length)];
    }

    private String obtenerMensajeSeguimiento() {
        String[] mensajes = {
                "¿En qué más te puedo colaborar? ",
                "¿Quieres aprender otra palabra? ",
                "¿Te gustaría saber cómo se dice algo más? ",
                "¿Qué otra palabra buscas? 🌟",
                "¿Sigamos aprendiendo Nasa Yuwe? ",
                "¿Te enseño otra palabra? ",
                "¿Algo más que quieras traducir? ",
                "¿Continuamos con otra palabra? "
        };
        return mensajes[new Random().nextInt(mensajes.length)];
    }

    private String mostrarAyuda() {
        return " **Weweka - Asistente Nasa Yuwe**\n\n" +
                "**Puedes preguntarme:**\n\n" +
                "🔹 **Traducciones:**\n" +
                "   • ¿Cómo se dice *casa* en Nasa Yuwe?\n" +
                "   • Traduce *perro* a Nasa Yuwe\n" +
                "   • *agua* en Nasa Yuwe\n\n" +
                " **Significados:**\n" +
                "   • ¿Qué significa *atalx*?\n" +
                "   • Significado de *kiwe*\n\n" +
                " **Saludos:**\n" +
                "   • Hola, gracias, adiós\n\n" +
                " **Información:**\n" +
                "   • ¿Cuántas palabras conoces?\n\n" +
                " **Mi diccionario tiene +" + diccionario.getTotalPalabras() + " palabras**\n\n" +
                " **¿Qué palabra te gustaría aprender hoy?**";
    }

    private void sugerirPalabraAleatoria() {
        // Sugerir una palabra aleatoria del diccionario
        String[] palabrasSugeridas = {"gallina", "agua", "casa", "sol", "luna", "tierra", "maíz", "perro"};
        String palabra = palabrasSugeridas[new Random().nextInt(palabrasSugeridas.length)];

        if (!palabrasAprendidas.contains(palabra)) {
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    mensajes.add(new ChatMessage(
                            "**¿Sabías que...**\n\n" +
                                    "Puedo enseñarte cómo se dice **" + palabra + "** en Nasa Yuwe.\n" +
                                    "¿Quieres que te lo muestre?", false));
                    chatAdapter.notifyItemInserted(mensajes.size() - 1);
                    recyclerViewChat.smoothScrollToPosition(mensajes.size() - 1);
                }
            }, 1000);
        }
    }

    private void mostrarCargando(final boolean mostrar) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
                buttonEnviar.setEnabled(!mostrar);
                buttonEnviar.setText(mostrar ? "..." : "Enviar");
            }
        });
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
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
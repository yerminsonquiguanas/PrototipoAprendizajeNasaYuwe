package com.example.prototipo2;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Chatbot extends AppCompatActivity {

    private RecyclerView recyclerViewChat;
    private EditText editTextMensaje;
    private Button buttonEnviar;
    private ProgressBar progressBar;

    private ChatAdapter chatAdapter;
    private List<ChatMessage> mensajes;

    private OkHttpClient client;

    // REEMPLAZA ESTO CON TU API KEY DE GEMINI
    private static final String GEMINI_API_KEY = "AIzaSyCG1_lCqHjbEfKfo_8a9PzkioSPoRF0wHk";
    private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=" + GEMINI_API_KEY;

    // Contexto del diccionario Nasa Yuwe
    private static final String DICCIONARIO_CONTEXTO =
            "Eres un asistente experto en el idioma Nasa Yuwe, la lengua del pueblo indígena Nasa de Colombia. " +
                    "Tu función es ayudar a traducir entre Español y Nasa Yuwe usando el siguiente diccionario:\n\n" +
                    "DICCIONARIO NASA YUWE - ESPAÑOL:\n" +
                    "- Gallina = Atalx\n" +
                    "- Agua = Üus\n" +
                    "- Casa = Nega\n" +
                    "- Comida = Pta\n" +
                    "- Madre = Kiwe\n" +
                    "- Padre = Tata\n" +
                    "- Sol = Seç\n" +
                    "- Luna = Pees\n" +
                    "- Montaña = Pikun\n" +
                    "- Tierra = Kiwe\n" +
                    "- Niño = Ipx\n" +
                    "- Niña = Luuçx\n" +
                    "- Perro = Uus\n" +
                    "- Gato = Misak\n" +
                    "- Árbol = Yat\n" +
                    "- Flor = Yase\n" +
                    "- Río = Uus jxuka\n" +
                    "- Maíz = Aks\n" +
                    "- Papá = Tata\n" +
                    "- Mamá = Kiwe\n" +
                    // AQUÍ PUEDES AGREGAR MÁS PALABRAS DEL DICCIONARIO
                    "\n\nCuando te pregunten cómo se dice algo en Nasa Yuwe, busca la palabra en el diccionario " +
                    "y responde de manera clara y amigable. Si la palabra no está en el diccionario, " +
                    "indica que no la tienes disponible y sugiere palabras similares que sí conoces. " +
                    "Responde siempre en español de manera breve y clara.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        inicializarVistas();
        configurarRecyclerView();
        configurarListeners();

        client = new OkHttpClient();

        // Mensaje de bienvenida
        mensajes.add(new ChatMessage("¡Hola! Soy Weweka, tu asistente de Nasa Yuwe. Pregúntame cómo se dice algo en este hermoso idioma.", false));
        chatAdapter.notifyDataSetChanged();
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

        // Enviar a Gemini
        enviarAGemini(mensaje);
    }

    private void enviarAGemini(String pregunta) {
        try {
            JSONObject requestJson = new JSONObject();
            JSONArray contents = new JSONArray();
            JSONObject content = new JSONObject();
            JSONArray parts = new JSONArray();

            // Incluir contexto del diccionario + pregunta del usuario
            JSONObject part = new JSONObject();
            part.put("text", DICCIONARIO_CONTEXTO + "\n\nPregunta del usuario: " + pregunta);
            parts.put(part);

            content.put("parts", parts);
            contents.put(content);
            requestJson.put("contents", contents);

            // Configurar parámetros de generación
            JSONObject generationConfig = new JSONObject();
            generationConfig.put("temperature", 0.7);
            generationConfig.put("maxOutputTokens", 500);
            requestJson.put("generationConfig", generationConfig);

            RequestBody body = RequestBody.create(
                    MediaType.parse("application/json"),
                    requestJson.toString()
            );

            Request request = new Request.Builder()
                    .url(GEMINI_URL)
                    .post(body)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mostrarCargando(false);
                            Toast.makeText(Chatbot.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                        }
                    });
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    final String respuestaTexto = procesarRespuesta(response.body().string());

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mostrarCargando(false);
                            mensajes.add(new ChatMessage(respuestaTexto, false));
                            chatAdapter.notifyItemInserted(mensajes.size() - 1);
                            recyclerViewChat.smoothScrollToPosition(mensajes.size() - 1);
                        }
                    });
                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
            mostrarCargando(false);
            Toast.makeText(this, "Error al procesar la solicitud", Toast.LENGTH_SHORT).show();
        }
    }

    private String procesarRespuesta(String responseBody) {
        try {
            JSONObject jsonResponse = new JSONObject(responseBody);
            JSONArray candidates = jsonResponse.getJSONArray("candidates");

            if (candidates.length() > 0) {
                JSONObject candidate = candidates.getJSONObject(0);
                JSONObject content = candidate.getJSONObject("content");
                JSONArray parts = content.getJSONArray("parts");

                if (parts.length() > 0) {
                    JSONObject part = parts.getJSONObject(0);
                    return part.getString("text");
                }
            }

            return "Lo siento, no pude procesar la respuesta.";

        } catch (JSONException e) {
            e.printStackTrace();
            return "Error al procesar la respuesta del servidor.";
        }
    }

    private void mostrarCargando(final boolean mostrar) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
                buttonEnviar.setEnabled(!mostrar);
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
}
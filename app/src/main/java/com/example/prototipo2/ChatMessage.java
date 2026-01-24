package com.example.prototipo2;

public class ChatMessage {
    private String mensaje;
    private boolean esUsuario;
    private long timestamp;

    public ChatMessage(String mensaje, boolean esUsuario) {
        this.mensaje = mensaje;
        this.esUsuario = esUsuario;
        this.timestamp = System.currentTimeMillis();
    }

    public String getMensaje() {
        return mensaje;
    }

    public boolean isEsUsuario() {
        return esUsuario;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
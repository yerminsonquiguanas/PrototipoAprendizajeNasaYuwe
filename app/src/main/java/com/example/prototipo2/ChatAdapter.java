package com.example.prototipo2;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private List<ChatMessage> mensajes;

    public ChatAdapter(List<ChatMessage> mensajes) {
        this.mensajes = mensajes;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chat_message, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatMessage mensaje = mensajes.get(position);
        holder.bind(mensaje);
    }

    @Override
    public int getItemCount() {
        return mensajes.size();
    }

    static class ChatViewHolder extends RecyclerView.ViewHolder {
        TextView textViewMensaje;
        LinearLayout layoutMensaje;

        ChatViewHolder(View itemView) {
            super(itemView);
            textViewMensaje = itemView.findViewById(R.id.textViewMensaje);
            layoutMensaje = itemView.findViewById(R.id.layoutMensaje);
        }

        void bind(ChatMessage mensaje) {
            textViewMensaje.setText(mensaje.getMensaje());

            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) layoutMensaje.getLayoutParams();

            if (mensaje.isEsUsuario()) {
                params.gravity = Gravity.END;
                layoutMensaje.setBackgroundResource(R.drawable.user_message_bg);
            } else {
                params.gravity = Gravity.START;
                layoutMensaje.setBackgroundResource(R.drawable.bot_message_bg);
            }

            layoutMensaje.setLayoutParams(params);
        }
    }
}
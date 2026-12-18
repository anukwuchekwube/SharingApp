package com.example.sharingapp;

import android.content.Context;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ChatMessageAdapter extends ArrayAdapter<ChatMessage> {

    private final Context context;

    public ChatMessageAdapter(Context context, ArrayList<ChatMessage> messages) {
        super(context, 0, messages);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        final View view = (convertView == null) ? LayoutInflater.from(context).inflate(R.layout.item_chat_message, parent, false) : convertView;

        ChatMessage message = getItem(position);
        TextView tvMessage = view.findViewById(R.id.tv_message);
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) tvMessage.getLayoutParams();

        if (message != null) {
            tvMessage.setText(message.getMessage());
            if (message.isUser()) {
                params.gravity = Gravity.END;
                tvMessage.setBackgroundColor(0xFF1C1C1D);
                tvMessage.setTextColor(0xFFFFFFFF);
                tvMessage.setTypeface(null, Typeface.NORMAL);
            } else {
                params.gravity = Gravity.START;
                tvMessage.setBackgroundColor(0xFFF0F2F5);
                tvMessage.setTextColor(0xFF111111);
                if (message.getMessage().contains("```") || message.getMessage().contains("class ") || message.getMessage().contains("def ")) {
                    tvMessage.setTypeface(Typeface.MONOSPACE);
                } else {
                    tvMessage.setTypeface(null, Typeface.NORMAL);
                }
            }
            tvMessage.setLayoutParams(params);
        }

        return view;
    }
}

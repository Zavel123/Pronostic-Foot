package com.zavel.pronosticsfoot;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(48, 48, 48, 48);

        TextView texte = new TextView(this);
        texte.setText("Pronostics Foot\n\nCette application est réservée aux personnes de 18 ans et plus.");
        texte.setTextSize(20);
        texte.setGravity(Gravity.CENTER);

        Button bouton = new Button(this);
        bouton.setText("J'ai 18 ans ou plus");
        bouton.setOnClickListener(v -> {
            texte.setText("Bienvenue ! Les pronostics arrivent bientôt.");
            bouton.setVisibility(android.view.View.GONE);
        });

        layout.addView(texte);
        layout.addView(bouton);
        setContentView(layout);
    }
          }

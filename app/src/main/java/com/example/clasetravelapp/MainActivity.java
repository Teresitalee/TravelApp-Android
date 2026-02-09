package com.example.clasetravelapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Habilita el diseño de pantalla completa (EdgeToEdge)
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Ajusta los márgenes para que el contenido no quede debajo de la barra de estado
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Buscamos el botón por el ID que definimos en activity_main.xml
        MaterialButton btnExplore = findViewById(R.id.btnExplore);

        // 2. Configuramos el evento de clic para navegar a HomeActivity
        btnExplore.setOnClickListener(v -> {
            // El Intent es el mensaje que le dice a Android que abra otra pantalla
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            startActivity(intent);
        });
    }
}
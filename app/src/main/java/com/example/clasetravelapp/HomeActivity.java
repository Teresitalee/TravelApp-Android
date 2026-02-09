package com.example.clasetravelapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 1. Referenciamos las tarjetas de la sección "Popular"
        CardView card1 = findViewById(R.id.cardPopular1);
        CardView card2 = findViewById(R.id.cardPopular2);

        // 2. Configuramos el clic para la Card 1 (Alley Palace)
        if (card1 != null) {
            card1.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, DetailActivity.class);
                // Enviamos los datos específicos de esta tarjeta
                intent.putExtra("TITULO", "Alley Palace");
                intent.putExtra("IMAGEN", R.drawable.img2);
                startActivity(intent);
            });
        }

        // 3. Configuramos el clic para la Card 2 (Coeurdes Alpes)
        if (card2 != null) {
            card2.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, DetailActivity.class);
                // Enviamos los datos específicos de esta tarjeta
                intent.putExtra("TITULO", "Coeurdes Alpes");
                intent.putExtra("IMAGEN", R.drawable.img4);
                startActivity(intent);
            });
        }
    }
}
package com.example.clasetravelapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // 1. Referenciar las vistas dinámicas (IDs configurados en el XML)
        ImageView imagenPrincipal = findViewById(R.id.imgDetailHeader);
        TextView tituloPrincipal = findViewById(R.id.txtDetailTitle);

        // 2. Lógica para recibir datos del Home (Punto 6 de la pauta)
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String titulo = extras.getString("TITULO");
            int imagenResId = extras.getInt("IMAGEN");

            // Aplicamos los datos recibidos a la interfaz
            if (tituloPrincipal != null) {
                tituloPrincipal.setText(titulo);
            }
            if (imagenPrincipal != null) {
                imagenPrincipal.setImageResource(imagenResId);
            }
        }

        // 3. Configurar el botón de retroceso (Punto 7 de la pauta)
        View btnBack = findViewById(R.id.btnBackContainer);
        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Finaliza esta actividad para volver al Home
                    finish();
                }
            });
        }

        // 4. Configurar el botón "Book Now"
        MaterialButton btnBookNow = findViewById(R.id.btnBookNow);
        if (btnBookNow != null) {
            btnBookNow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Acción de feedback al usuario
                    Toast.makeText(DetailActivity.this, "Booking Successful!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
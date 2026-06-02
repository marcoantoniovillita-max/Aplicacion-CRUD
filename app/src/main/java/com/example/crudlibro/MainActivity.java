package com.example.crudlibro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnRegistrar, btnBuscar, btnListar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRegistrar = findViewById(R.id.btn_registrar_menu);
        btnBuscar = findViewById(R.id.btn_buscar_menu);
        btnListar = findViewById(R.id.btn_listar_menu);

        btnRegistrar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GestionarLibroActivity.class);
            startActivity(intent);
        });

        // Nota: Necesitarás crear ListadoLibrosActivity para que esto no marque error
        btnListar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListadoLibrosActivity.class);
            startActivity(intent);
        });

        btnBuscar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListadoLibrosActivity.class);
            startActivity(intent);
        });
    }
}
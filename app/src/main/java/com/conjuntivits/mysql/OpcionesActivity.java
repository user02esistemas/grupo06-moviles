package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OpcionesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_opciones);

        Button btnPersonal = findViewById(R.id.btnPersonal);
        Button btnSocios = findViewById(R.id.btnMiembros);

        btnPersonal.setOnClickListener(v ->
                startActivity(new Intent(this, UsuariosActivity.class)));
        btnSocios.setOnClickListener(v ->
                startActivity(new Intent(this, SociosActivity.class)));
    }
}

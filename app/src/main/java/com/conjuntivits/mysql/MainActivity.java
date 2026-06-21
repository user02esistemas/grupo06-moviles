package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import DAO.UsuarioDAO;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText txtUsername = findViewById(R.id.txtUsername);
        EditText txtPassword = findViewById(R.id.txtPassword);
        Button btnIngresar = findViewById(R.id.btnIngresar);

        btnIngresar.setOnClickListener(v -> {
            String username = txtUsername.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();

            if (username.isEmpty()) {
                txtUsername.setError("Ingrese usuario");
                txtUsername.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                txtPassword.setError("Ingrese contrasena");
                txtPassword.requestFocus();
                return;
            }

            btnIngresar.setEnabled(false);
            btnIngresar.setText("Validando...");

            new Thread(() -> {
                String passwordHash = Seguridad.hashearContr(password);
                boolean credencialesCorrectas = new UsuarioDAO()
                        .comprobarCredenciales(username, passwordHash);

                runOnUiThread(() -> {
                    btnIngresar.setEnabled(true);
                    btnIngresar.setText("Iniciar sesion");

                    if (credencialesCorrectas) {
                        Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, OpcionesActivity.class));
                    } else {
                        Toast.makeText(this, "Usuario o contrasena incorrectos", Toast.LENGTH_LONG).show();
                    }
                });
            }, "login").start();


            Intent ingresar = new Intent(MainActivity.this, OpcionesActivity.class);
            startActivity(ingresar);
        });

        Log.d(TAG, "Login visible");
    }
}

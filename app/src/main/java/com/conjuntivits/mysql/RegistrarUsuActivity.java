package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import DAO.PersonalDAO;
import DAO.UsuarioDAO;
import DTO.PersonalDTO;
import DTO.UsuarioDTO;

public class    RegistrarUsuActivity extends AppCompatActivity {
    private Button btnRegistarUsu;
    private EditText txtNombre, txtApellido, txtDNI, txtUser, txtPassword;
    private Spinner spRol;

    private final String[] roles = new String[]{"administrador", "bibliotecario"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrar_usu);

        Button btnCancelarUs = findViewById(R.id.btnCancelarUsu);
        btnRegistarUsu = findViewById(R.id.btnAgregarUsu);
        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        txtDNI = findViewById(R.id.txtDni);
        txtUser = findViewById(R.id.txtUser);
        txtPassword = findViewById(R.id.txtPasswordHash);
        spRol = findViewById(R.id.spRol);

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roles);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRol.setAdapter(adaptador);

        btnCancelarUs.setOnClickListener(v -> {
            startActivity(new Intent(this, UsuariosActivity.class));
            finish();
        });

        btnRegistarUsu.setOnClickListener(v -> registrarUsuario());
    }

    public void registrarUsuario() {
        String nombre = txtNombre.getText().toString().trim();
        String apellido = txtApellido.getText().toString().trim();
        String dni = txtDNI.getText().toString().trim();
        String username = txtUser.getText().toString().trim();
        String password = txtPassword.getText().toString().trim();
        String rol = spRol.getSelectedItem().toString();

        if (nombre.isEmpty()) {
            txtNombre.setError("Ingrese nombre");
            txtNombre.requestFocus();
            return;
        }

        if (apellido.isEmpty()) {
            txtApellido.setError("Ingrese apellido");
            txtApellido.requestFocus();
            return;
        }

        if (dni.isEmpty()) {
            txtDNI.setError("Ingrese DNI");
            txtDNI.requestFocus();
            return;
        }

        if (username.isEmpty()) {
            txtUser.setError("Ingrese usuario");
            txtUser.requestFocus();
            return;
        }

        if (password.length() < 8) {
            txtPassword.setError("Minimo 8 caracteres");
            txtPassword.requestFocus();
            return;
        }

        btnRegistarUsu.setEnabled(false);
        btnRegistarUsu.setText("Guardando...");

        new Thread(() -> {
            PersonalDTO per = new PersonalDTO();
            per.setNombre(nombre);
            per.setApellido(apellido);
            per.setDni(dni);

            PersonalDAO perDAO = new PersonalDAO();
            int idPersonal = perDAO.insertarPersonal(per);
            boolean operacionExitosa = false;

            if (idPersonal > 0) {
                UsuarioDTO usu = new UsuarioDTO();
                usu.setUsername(username);
                usu.setPasswordHash(Seguridad.hashearContr(password));
                usu.setRol(rol);
                UsuarioDAO usuDAO = new UsuarioDAO();
                operacionExitosa = usuDAO.crearCuenta(idPersonal, usu);
            }
            final boolean cuentaCreadaFinal = operacionExitosa;

            runOnUiThread(() -> {
                btnRegistarUsu.setEnabled(true);
                btnRegistarUsu.setText("Crear Acceso");

                if (cuentaCreadaFinal) {
                    Toast.makeText(this, "Personal y acceso creados con exito", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, UsuariosActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "No se pudo guardar. Revise DNI/usuario duplicado o conexion.", Toast.LENGTH_LONG).show();
                }
            });
        }, "registrar-personal").start();
    }
}

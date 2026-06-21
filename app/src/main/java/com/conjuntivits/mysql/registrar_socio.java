package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import DAO.SocioDAO;
import DTO.SocioDTO;

public class registrar_socio extends AppCompatActivity {

    private Button btnRegistrarSocio;
    private EditText txtNombre, txtApellido, txtDni, txtEmail, txtTelefono, txtLimitePrestamos;

    private static final int ID_ESTADO_ACTIVO_SOC = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrar_socio);

        txtNombre = findViewById(R.id.txtNombreSoc);
        txtApellido = findViewById(R.id.txtApellidoSoc);
        txtDni = findViewById(R.id.txtDniSoc);
        txtEmail = findViewById(R.id.txtEmailSoc);
        txtTelefono = findViewById(R.id.txtTelefonoSoc);
        txtLimitePrestamos = findViewById(R.id.txtLimiteSoc);

        Button btnCancelarSocio = findViewById(R.id.btnCancelarSocio);
        btnRegistrarSocio = findViewById(R.id.btnRegistrarSocio);

        btnCancelarSocio.setOnClickListener(v -> {
            startActivity(new Intent(this, SociosActivity.class));
            finish();
        });

        btnRegistrarSocio.setOnClickListener(v -> registrarSocio());
    }

    private void registrarSocio() {
        String nombre = txtNombre.getText().toString().trim();
        String apellido = txtApellido.getText().toString().trim();
        String dni = txtDni.getText().toString().trim();
        String email = txtEmail.getText().toString().trim();
        String telefono = txtTelefono.getText().toString().trim();
        String limiteStr = txtLimitePrestamos.getText().toString().trim();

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
            txtDni.setError("Ingrese DNI");
            txtDni.requestFocus();
            return;
        }

        int limite = 5;
        if (!limiteStr.isEmpty()) {
            try {
                limite = Integer.parseInt(limiteStr);
            } catch (NumberFormatException e) {
                txtLimitePrestamos.setError("Ingrese un numero valido");
                txtLimitePrestamos.requestFocus();
                return;
            }
        }

        SocioDTO dto = new SocioDTO();
        dto.setNombre(nombre);
        dto.setApellido(apellido);
        dto.setDni(dni);
        dto.setEmail(email.isEmpty() ? null : email);
        dto.setTelefono(telefono.isEmpty() ? null : telefono);
        dto.setLimitePrestamos(limite);
        dto.setIdEstado(ID_ESTADO_ACTIVO_SOC);

        btnRegistrarSocio.setEnabled(false);
        btnRegistrarSocio.setText("Registrando...");

        new Thread(() -> {
            boolean exito = new SocioDAO().registrarSocio(dto);

            runOnUiThread(() -> {
                btnRegistrarSocio.setEnabled(true);
                btnRegistrarSocio.setText("Registrar");

                if (exito) {
                    Toast.makeText(this, "Socio registrado con exito", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, SociosActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "No se pudo registrar. Revise DNI duplicado o conexion.", Toast.LENGTH_LONG).show();
                }
            });
        }, "registrar-socio").start();
    }
}

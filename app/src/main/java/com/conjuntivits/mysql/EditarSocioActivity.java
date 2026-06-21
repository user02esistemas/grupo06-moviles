package com.conjuntivits.mysql;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import DAO.EstadoDAO;
import DAO.SocioDAO;
import DTO.EstadoDTO;
import DTO.SocioDTO;

public class EditarSocioActivity extends AppCompatActivity {
    private EditText txtNombre;
    private EditText txtApellido;
    private EditText txtDni;
    private EditText txtEmail;
    private EditText txtTelefono;
    private EditText txtCarnet;
    private EditText txtLimitePrestamos;
    private Button btnActualizar;
    private Button btnEliminar;
    private Spinner spEstado;
    private int idSocio = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_socio);

        txtNombre = findViewById(R.id.txtNombreSocioEd);
        txtApellido = findViewById(R.id.txtApellidoSocioEd);
        txtDni = findViewById(R.id.txtDniSocioEd);
        txtEmail = findViewById(R.id.txtEmailSocioEd);
        txtTelefono = findViewById(R.id.txtTelefonoSocioEd);
        txtCarnet = findViewById(R.id.txtCarnetSocioEd);
        txtLimitePrestamos = findViewById(R.id.txtLimiteSocioEd);
        spEstado = findViewById(R.id.spEstadoSocioEd);
        btnActualizar = findViewById(R.id.btnActualizarSo);
        btnEliminar = findViewById(R.id.btnEliminarSo);

        cargarDatos();
        btnActualizar.setOnClickListener(v -> actualizarSocio());
        btnEliminar.setOnClickListener(v -> eliminarSocio());
    }

    private void cargarDatos() {
        idSocio = getIntent().getIntExtra("ID", -1);
        if (idSocio == -1) {
            Toast.makeText(this, "No se selecciono un socio", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        new Thread(() -> {
            EstadoDAO estadoDAO = new EstadoDAO();
            List<EstadoDTO> estados = estadoDAO.listarEstadoCodigo("SOC");
            SocioDAO dao = new SocioDAO();
            SocioDTO socio = dao.buscarSocio(idSocio);
            runOnUiThread(() -> mostrarDatos(socio, estados));
        }).start();
    }

    private void mostrarDatos(SocioDTO socio, List<EstadoDTO> estados) {
        if (socio == null) {
            Toast.makeText(this, "No se encontro el socio", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ArrayAdapter<EstadoDTO> adaptador = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, estados);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEstado.setAdapter(adaptador);

        txtNombre.setText(socio.getNombre());
        txtApellido.setText(socio.getApellido());
        txtDni.setText(socio.getDni());
        txtEmail.setText(socio.getEmail());
        txtTelefono.setText(socio.getTelefono());
        txtCarnet.setText(socio.getNumeroCarnet());
        txtLimitePrestamos.setText(String.valueOf(socio.getLimitePrestamos()));

        for (int i = 0; i < spEstado.getCount(); i++) {
            EstadoDTO estado = (EstadoDTO) spEstado.getItemAtPosition(i);
            if (estado.getIdEstado() == socio.getIdEstado()) {
                spEstado.setSelection(i);
                break;
            }
        }
    }

    private void actualizarSocio() {
        String limiteTexto = txtLimitePrestamos.getText().toString().trim();
        if (txtNombre.getText().toString().trim().isEmpty()
                || txtApellido.getText().toString().trim().isEmpty()
                || txtDni.getText().toString().trim().isEmpty()
                || limiteTexto.isEmpty()
                || spEstado.getSelectedItem() == null) {
            Toast.makeText(this, "Complete los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int limite;
        try {
            limite = Integer.parseInt(limiteTexto);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El limite debe ser numerico", Toast.LENGTH_SHORT).show();
            return;
        }

        EstadoDTO estado = (EstadoDTO) spEstado.getSelectedItem();
        SocioDTO dto = new SocioDTO();
        dto.setNombre(txtNombre.getText().toString().trim());
        dto.setApellido(txtApellido.getText().toString().trim());
        dto.setDni(txtDni.getText().toString().trim());
        String email = txtEmail.getText().toString().trim();
        String telefono = txtTelefono.getText().toString().trim();
        dto.setEmail(email.isEmpty() ? null : email);
        dto.setTelefono(telefono.isEmpty() ? null : telefono);
        dto.setNumeroCarnet(txtCarnet.getText().toString().trim());
        dto.setLimitePrestamos(limite);
        dto.setIdEstado(estado.getIdEstado());

        setBotonesHabilitados(false);
        btnActualizar.setText("Actualizando...");

        new Thread(() -> {
            SocioDAO dao = new SocioDAO();
            int filas = dao.actualizarSocio(idSocio, dto);
            runOnUiThread(() -> {
                btnActualizar.setText("Actualizar");
                setBotonesHabilitados(true);

                if (filas > 0) {
                    Toast.makeText(this, "Socio actualizado con exito", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "No se pudo actualizar el socio", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void eliminarSocio() {
        setBotonesHabilitados(false);
        btnEliminar.setText("Eliminando...");

        new Thread(() -> {
            SocioDAO dao = new SocioDAO();
            int filas = dao.eliminarSocio(idSocio);
            runOnUiThread(() -> {
                btnEliminar.setText("Eliminar");
                setBotonesHabilitados(true);

                if (filas > 0) {
                    Toast.makeText(this, "Socio eliminado con exito", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "No se pudo eliminar el socio", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void setBotonesHabilitados(boolean habilitado) {
        btnActualizar.setEnabled(habilitado);
        btnEliminar.setEnabled(habilitado);
    }
}

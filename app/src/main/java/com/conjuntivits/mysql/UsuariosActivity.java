package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import DAO.PersonalDAO;
import DTO.PersonalDTO;

public class UsuariosActivity extends AppCompatActivity {

    private TextView txtTotal;
    private TableLayout tbUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuarios);

        txtTotal = findViewById(R.id.txtTotalPersonal);
        tbUsuarios = findViewById(R.id.tbUsuarios);
        Button btnRegistraU = findViewById(R.id.btnAddPersonal);

        btnRegistraU.setOnClickListener(v ->
                startActivity(new Intent(this, RegistrarUsuActivity.class)));

        new Thread(() -> {
            List<PersonalDTO> lista = new PersonalDAO().listarPersonal();
            runOnUiThread(() -> mostrarPersonal(lista));
        }, "listar-personal").start();
    }

    private void mostrarPersonal(List<PersonalDTO> listaPersonal) {
        txtTotal.setText("Total Personal: " + listaPersonal.size());
        tbUsuarios.removeAllViews();
        tbUsuarios.addView(filaEncabezado("ID", "Nombre", "Rol", "Estado"));

        for (PersonalDTO dto : listaPersonal) {
            TableRow fila = new TableRow(this);
            fila.addView(celda(String.valueOf(dto.getIdEmpleado())));
            fila.addView(celda(dto.getNombre() + " " + dto.getApellido()));
            fila.addView(celda(dto.getRolS()));
            fila.addView(celda(dto.getEstado()));

            fila.setOnClickListener(v -> {
                Intent intentEdit = new Intent(UsuariosActivity.this, EditarUsuActivity.class);
                intentEdit.putExtra("ID", dto.getIdEmpleado());
                startActivity(intentEdit);
            });
            tbUsuarios.addView(fila);
        }
    }

    private TableRow filaEncabezado(String id, String nombre, String rol, String estado) {
        TableRow fila = new TableRow(this);
        fila.setBackgroundResource(R.drawable.table_header_bg);
        fila.addView(celdaEncabezado(id));
        fila.addView(celdaEncabezado(nombre));
        fila.addView(celdaEncabezado(rol));
        fila.addView(celdaEncabezado(estado));
        return fila;
    }

    private TextView celdaEncabezado(String texto) {
        TextView tv = celda(texto);
        tv.setTextColor(getResources().getColor(R.color.bibliotech_primary_dark, getTheme()));
        tv.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
        tv.setTypeface(null, android.graphics.Typeface.BOLD);
        return tv;
    }

    private TextView celda(String texto) {
        TextView tv = new TextView(this);
        tv.setText(texto);
        tv.setPadding(14, 12, 14, 12);
        tv.setTextColor(getResources().getColor(R.color.bibliotech_text, getTheme()));
        return tv;
    }
}

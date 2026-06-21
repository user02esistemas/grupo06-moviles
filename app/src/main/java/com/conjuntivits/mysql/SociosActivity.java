package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import DAO.SocioDAO;
import DTO.SocioDTO;

public class SociosActivity extends AppCompatActivity {

    private TextView txtTotalSocios;
    private TableLayout tbSocios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_socios);

        txtTotalSocios = findViewById(R.id.txtTotalSocios);
        tbSocios = findViewById(R.id.tbSocios);
        Button btnRegistrarSocio = findViewById(R.id.btnAddSocio);

        btnRegistrarSocio.setOnClickListener(v ->
                startActivity(new Intent(this, registrar_socio.class)));

        new Thread(() -> {
            List<SocioDTO> lista = new SocioDAO().listarSocios();
            runOnUiThread(() -> mostrarSocios(lista));
        }, "listar-socios").start();
    }

    private void mostrarSocios(List<SocioDTO> listaSocios) {
        txtTotalSocios.setText("Total Socios: " + listaSocios.size());
        tbSocios.removeAllViews();
        tbSocios.addView(filaEncabezado("Carnet", "Nombre", "DNI", "Estado"));

        for (SocioDTO dto : listaSocios) {
            TableRow fila = new TableRow(this);
            fila.addView(celda(dto.getNumeroCarnet() != null ? dto.getNumeroCarnet() : "-"));
            fila.addView(celda(dto.getNombre() + " " + dto.getApellido()));
            fila.addView(celda(dto.getDni()));
            fila.addView(celda(dto.getEstado()));

            fila.setOnClickListener(v -> {
                Intent intentEdit = new Intent(SociosActivity.this, EditarSocioActivity.class);
                intentEdit.putExtra("ID", dto.getId());
                startActivity(intentEdit);
            });
            tbSocios.addView(fila);
        }
    }

    private TableRow filaEncabezado(String carnet, String nombre, String dni, String estado) {
        TableRow fila = new TableRow(this);
        fila.setBackgroundResource(R.drawable.table_header_bg);
        fila.addView(celdaEncabezado(carnet));
        fila.addView(celdaEncabezado(nombre));
        fila.addView(celdaEncabezado(dni));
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

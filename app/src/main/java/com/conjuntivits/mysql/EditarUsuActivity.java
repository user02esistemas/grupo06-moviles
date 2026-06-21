package com.conjuntivits.mysql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import DAO.EstadoDAO;
import DAO.PersonalDAO;
import DAO.UsuarioDAO;
import DTO.EstadoDTO;
import DTO.PersonalDTO;
import DTO.UsuarioDTO;

public class EditarUsuActivity extends AppCompatActivity {

    private Spinner spEstadoEm, spEstadoUs, spRolEd;
    private EditText txtNombreEd, txtApellidoEd, txtDniEd, txtUsernameEd, txtPasswordEd;

    private String[] lista = new String[]{"Admin", "Bibliotecario"};
    private int idPersonla = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_usu);

        txtNombreEd = findViewById(R.id.txtNombreEd);
        txtApellidoEd = findViewById(R.id.txtApellidoEd);
        txtDniEd = findViewById(R.id.txtDniEd);
        txtUsernameEd = findViewById(R.id.txtUsernameEd);
        txtPasswordEd = findViewById(R.id.txtPasswordEd);

        spEstadoEm = findViewById(R.id.spEstadoEm);
        spEstadoUs = findViewById(R.id.spEstadoUs);
        spRolEd = findViewById(R.id.spRolEd);

        EstadoDAO estDAO = new EstadoDAO();
        List<EstadoDTO> listaEstadoEm = estDAO.listarEstadoCodigo("EMP");
        List<EstadoDTO> listaEstadoUs = estDAO.listarEstadoCodigo("USR");

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,lista);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRolEd.setAdapter(adaptador);

        ArrayAdapter<EstadoDTO> adaptador1 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,listaEstadoEm);
        adaptador1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEstadoEm.setAdapter(adaptador1);

        ArrayAdapter<EstadoDTO> adaptador2 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,listaEstadoUs);
        adaptador2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEstadoUs.setAdapter(adaptador2);

        cargarDatos();

        findViewById(R.id.btnActualizarUs).setOnClickListener(v -> ActulizarUs());
        findViewById(R.id.btnEliminarUs).setOnClickListener(v -> EliminarUS());
    }


    public void cargarDatos(){
        Intent intentEdUs = getIntent();
        idPersonla = intentEdUs.getIntExtra("ID",-1);

        if(idPersonla != -1){
            PersonalDAO pDAO = new PersonalDAO();
            PersonalDTO personal = pDAO.buscarPer(idPersonla);

            if(personal != null){

                txtNombreEd.setText(personal.getNombre());
                txtApellidoEd.setText(personal.getApellido());
                txtDniEd.setText(personal.getDni());
                txtUsernameEd.setText(personal.getCuentaUsuario().getUsername());

                for(int i = 0; i < spRolEd.getCount(); i++){
                    if(spRolEd.getItemAtPosition(i).toString().equals(personal.getCuentaUsuario().getRol())){
                        spRolEd.setSelection(i);
                        break;
                    }
                }
                for(int i = 0; i < spEstadoEm.getCount(); i++){
                    if(spEstadoEm.getItemAtPosition(i).toString().equals(personal.getEstado())){
                        spEstadoEm.setSelection(i);
                        break;
                    }
                }
                for(int i = 0; i < spEstadoUs.getCount(); i++){
                    if(spEstadoUs.getItemAtPosition(i).toString().equals(personal.getCuentaUsuario().getEstadoUs())){
                        spEstadoUs.setSelection(i);
                        break;
                    }
                }

            }

        }
    }

    public void ActulizarUs(){
        EstadoDTO estadoEmp = (EstadoDTO) spEstadoEm.getSelectedItem();
        int idEstadoEmp = estadoEmp.getIdEstado();

        EstadoDTO estadoUS = (EstadoDTO) spEstadoUs.getSelectedItem();
        int idEstadoUs = estadoUS.getIdEstado();


        PersonalDTO perDTO = new PersonalDTO();
        perDTO.setNombre(txtNombreEd.getText().toString().trim());
        perDTO.setApellido(txtApellidoEd.getText().toString().trim());
        perDTO.setDni(txtDniEd.getText().toString().trim());
        perDTO.setIdEstado(idEstadoEmp);

        UsuarioDTO usDTO = new UsuarioDTO();
        usDTO.setUsername(txtUsernameEd.getText().toString().trim());
        usDTO.setRol(spRolEd.getSelectedItem().toString());
        usDTO.setIdEstadoUs(idEstadoUs);

        if(txtPasswordEd.getText().toString().isEmpty()){
            usDTO.setPasswordHash("");
        }else{
            String pasHash = Seguridad.hashearContr(txtPasswordEd.getText().toString().trim());
            usDTO.setPasswordHash(pasHash);
        }

        PersonalDAO perDAO = new PersonalDAO();
        int afectado = perDAO.actualizarPersonal(idPersonla,perDTO);

        if(afectado > 0){
            Toast.makeText(this, "Personal actualizado con éxito", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(this, "Error al actualizar personal", Toast.LENGTH_SHORT).show();
        }

        UsuarioDAO usDAO = new UsuarioDAO();
        int afectado2 = usDAO.actualizarDatos(idPersonla, usDTO);

        if(afectado2 > 0){
            Toast.makeText(this, "Usuario actualizado con éxito", Toast.LENGTH_SHORT).show();
        }else {
            Toast.makeText(this, "Error al actualizar usuario", Toast.LENGTH_SHORT).show();
        }


    }
    public void EliminarUS(){
        UsuarioDAO usDAO = new UsuarioDAO();
        int afectado = usDAO.eliminarUsuario(idPersonla);
        PersonalDAO perDAO = new PersonalDAO();
        perDAO.EliminarPersonal(idPersonla);
        if(afectado  > 0 ){
            Toast.makeText(this, "Personal Eliminado con éxito", Toast.LENGTH_SHORT).show();
        }
    }
}

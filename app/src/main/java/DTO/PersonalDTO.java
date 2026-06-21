package DTO;

public class PersonalDTO {
    private int idEmpleado;
    private String nombre;
    private String apellido;
    private String Dni;
    private String estado;
    private String rolS;
    private int idEstado;
    private UsuarioDTO cuentaUsuario;

    public PersonalDTO() {
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return Dni;
    }

    public void setDni(String dni) {
        Dni = dni;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRolS() {
        return rolS;
    }

    public void setRolS(String rolS) {
        this.rolS = rolS;
    }

    public UsuarioDTO getCuentaUsuario() {
        return cuentaUsuario;
    }

    public void setCuentaUsuario(UsuarioDTO cuentaUsuario) {
        this.cuentaUsuario = cuentaUsuario;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }
}

package DTO;

public class UsuarioDTO {
    private int idUsuario;
    private String username;
    private String passwordHash;
    private String rol;
    private int idEstadoUs;
    private String estadoUs;

    public UsuarioDTO() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getIdEstadoUs() {
        return idEstadoUs;
    }

    public void setIdEstadoUs(int idEstadoUs) {
        this.idEstadoUs = idEstadoUs;
    }

    public String getEstadoUs() {
        return estadoUs;
    }

    public void setEstadoUs(String estadoUs) {
        this.estadoUs = estadoUs;
    }
}

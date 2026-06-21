package DTO;

import java.util.Date;

public class PrestamoDTO {
    private int idPrestamo;
    private SocioDTO socio;
    private UsuarioDTO empleado;
    private EjemplarDTO ejemplar;
    private Date fechaPrestamo;
    private Date fechaVencimiento;
    private Date fechaDevolucion;
    private EstadoDTO estado;

    public PrestamoDTO() {
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public SocioDTO getSocio() {
        return socio;
    }

    public void setSocio(SocioDTO socio) {
        this.socio = socio;
    }

    public UsuarioDTO getEmpleado() {
        return empleado;
    }

    public void setEmpleado(UsuarioDTO empleado) {
        this.empleado = empleado;
    }

    public EjemplarDTO getEjemplar() {
        return ejemplar;
    }

    public void setEjemplar(EjemplarDTO ejemplar) {
        this.ejemplar = ejemplar;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public EstadoDTO getEstado() {
        return estado;
    }

    public void setEstado(EstadoDTO estado) {
        this.estado = estado;
    }
}
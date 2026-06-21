package DTO;

import java.math.BigDecimal;
import java.util.Date;

public class PagoDTO {
    private int idPago;
    private MultaDTO multa;
    private PersonalDTO empleado;
    private Date fechaPago;
    private BigDecimal montoPago;
    private String metodoPago;

    public PagoDTO() {
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public MultaDTO getMulta() {
        return multa;
    }

    public void setMulta(MultaDTO multa) {
        this.multa = multa;
    }

    public PersonalDTO getEmpleado() {
        return empleado;
    }

    public void setEmpleado(PersonalDTO empleado) {
        this.empleado = empleado;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public BigDecimal getMontoPago() {
        return montoPago;
    }

    public void setMontoPago(BigDecimal montoPago) {
        this.montoPago = montoPago;
    }
}

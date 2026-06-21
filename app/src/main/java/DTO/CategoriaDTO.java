package DTO;

import java.math.BigDecimal;

public class CategoriaDTO {
    private int idCategoria;
    private String nombre;
    private BigDecimal tarifa_retraso;
    private BigDecimal tarifa_dano;
    private BigDecimal tarifa_perdida;

    public CategoriaDTO() {
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getTarifa_retraso() {
        return tarifa_retraso;
    }

    public void setTarifa_retraso(BigDecimal tarifa_retraso) {
        this.tarifa_retraso = tarifa_retraso;
    }

    public BigDecimal getTarifa_dano() {
        return tarifa_dano;
    }

    public void setTarifa_dano(BigDecimal tarifa_dano) {
        this.tarifa_dano = tarifa_dano;
    }

    public BigDecimal getTarifa_perdida() {
        return tarifa_perdida;
    }

    public void setTarifa_perdida(BigDecimal tarifa_perdida) {
        this.tarifa_perdida = tarifa_perdida;
    }
}

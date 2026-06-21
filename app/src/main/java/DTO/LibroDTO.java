package DTO;

import java.math.BigDecimal;

public class LibroDTO {
    private int idLibro;
    private String titulo;
    private String autor;
    private String isbn;
    private String editorial;
    private EstadoDTO formato;
    private String url_img;
    private int year_pub;
    private GeneroDTO genero;
    private EstadoDTO estado;
    private CategoriaDTO categoria;
    private BigDecimal tarifa_retraso;
    private BigDecimal tarifa_dano;
    private BigDecimal tarifa_perdida;

    public LibroDTO() {
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public EstadoDTO getFormato() {
        return formato;
    }

    public void setFormato(EstadoDTO formato) {
        this.formato = formato;
    }

    public String getUrl_img() {
        return url_img;
    }

    public void setUrl_img(String url_img) {
        this.url_img = url_img;
    }

    public int getYear_pub() {
        return year_pub;
    }

    public void setYear_pub(int year_pub) {
        this.year_pub = year_pub;
    }

    public GeneroDTO getGenero() {
        return genero;
    }

    public void setGenero(GeneroDTO genero) {
        this.genero = genero;
    }

    public EstadoDTO getEstado() {
        return estado;
    }

    public void setEstado(EstadoDTO estado) {
        this.estado = estado;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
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

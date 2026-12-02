package com.globalpositions.api;

public class VacanteApi {

    private int id;
    private String titulo;
    private String empresa;
    private String pais;
    private String modalidad;
    private double salarioOrigen;
    private String moneda;

    public VacanteApi() {
    }

    public VacanteApi(int id, String titulo, String empresa, String pais,
                      String modalidad, double salarioOrigen, String moneda) {
        this.id = id;
        this.titulo = titulo;
        this.empresa = empresa;
        this.pais = pais;
        this.modalidad = modalidad;
        this.salarioOrigen = salarioOrigen;
        this.moneda = moneda;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }

    public double getSalarioOrigen() { return salarioOrigen; }
    public void setSalarioOrigen(double salarioOrigen) { this.salarioOrigen = salarioOrigen; }

    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }
}

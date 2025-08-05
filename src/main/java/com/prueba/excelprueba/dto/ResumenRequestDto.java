package com.prueba.excelprueba.dto;

public class ResumenRequestDto {

    private String nombreClave;
    private String jsonParametros;

    public ResumenRequestDto() {
    }

    // --- ESTE ES EL CONSTRUCTOR QUE NECESITAS AÑADIR ---
    public ResumenRequestDto(String nombreClave, String jsonParametros) {
        this.nombreClave = nombreClave;
        this.jsonParametros = jsonParametros;
    }

    public String getNombreClave() {
        return nombreClave;
    }

    public void setNombreClave(String nombreClave) {
        this.nombreClave = nombreClave;
    }

    public String getJsonParametros() {
        return jsonParametros;
    }

    public void setJsonParametros(String jsonParametros) {
        this.jsonParametros = jsonParametros;
    }
}

package com.prueba.excelprueba.dto;

import java.util.List;

public class ResumenResponseDto {

    private int codigoRespuesta;
    private String mensaje;
    private List<ResumenItemDto> jsonRespuesta;

    public int getCodigoRespuesta() {
        return codigoRespuesta;
    }

    public void setCodigoRespuesta(int codigoRespuesta) {
        this.codigoRespuesta = codigoRespuesta;
    }

    public List<ResumenItemDto> getJsonRespuesta() {
        return jsonRespuesta;
    }

    public void setJsonRespuesta(List<ResumenItemDto> jsonRespuesta) {
        this.jsonRespuesta = jsonRespuesta;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}

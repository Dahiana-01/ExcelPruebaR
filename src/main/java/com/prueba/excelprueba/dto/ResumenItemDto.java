package com.prueba.excelprueba.dto;

import com.fasterxml.jackson.annotation.JsonProperty;


public class ResumenItemDto {

    @JsonProperty("CICLO")
    private int ciclo;

    @JsonProperty("CODIGO_ASESOR")
    private String codigoAsesor;

    @JsonProperty("VALOR_COMISION")
    private double valorComision;

    @JsonProperty("SALDO_ANTERIOR")
    private double saldoAnterior;

    @JsonProperty("VALOR_A_DESCONTAR")
    private double valorADescontar;

    @JsonProperty("NUEVO_SALDO")
    private double nuevoSaldo;

    @JsonProperty("NETO_COMISIONES_SALARIALES")
    private double netoComisionesSalariales;

    @JsonProperty("QCIFIN")
    private long qcifin;

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public String getCodigoAsesor() {
        return codigoAsesor;
    }

    public void setCodigoAsesor(String codigoAsesor) {
        this.codigoAsesor = codigoAsesor;
    }

    public double getNetoComisionesSalariales() {
        return netoComisionesSalariales;
    }

    public void setNetoComisionesSalariales(double netoComisionesSalariales) {
        this.netoComisionesSalariales = netoComisionesSalariales;
    }

    public double getNuevoSaldo() {
        return nuevoSaldo;
    }

    public void setNuevoSaldo(double nuevoSaldo) {
        this.nuevoSaldo = nuevoSaldo;
    }

    public long getQcifin() {
        return qcifin;
    }

    public void setQcifin(long qcifin) {
        this.qcifin = qcifin;
    }

    public double getSaldoAnterior() {
        return saldoAnterior;
    }

    public void setSaldoAnterior(double saldoAnterior) {
        this.saldoAnterior = saldoAnterior;
    }

    public double getValorADescontar() {
        return valorADescontar;
    }

    public void setValorADescontar(double valorADescontar) {
        this.valorADescontar = valorADescontar;
    }

    public double getValorComision() {
        return valorComision;
    }

    public void setValorComision(double valorComision) {
        this.valorComision = valorComision;
    }
}

package com.thunderbird.generadorpjs.dto;

public class PersonajeForm {

    private String nombre;
    private int fisico;
    private int psiquico;
    private int poder;
    private boolean conPoderes;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getFisico() {
        return fisico;
    }

    public void setFisico(int fisico) {
        this.fisico = fisico;
    }

    public int getPsiquico() {
        return psiquico;
    }

    public void setPsiquico(int psiquico) {
        this.psiquico = psiquico;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }

    public boolean isConPoderes() {
        return conPoderes;
    }

    public void setConPoderes(boolean conPoderes) {
        this.conPoderes = conPoderes;
    }
}
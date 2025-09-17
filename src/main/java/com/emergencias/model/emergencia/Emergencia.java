package com.emergencias.model.emergencia;

public abstract class Emergencia {
    protected String ubicacion;
    protected Gravedad gravedad;

    // constructor de la clase Emergencia
    public Emergencia(String ubicacion, Gravedad gravedad) {
        this.ubicacion = ubicacion;
        this.gravedad = gravedad;
    }

    public String getUbicacion() { 
        return ubicacion; 
    }

    public Gravedad getGravedad() { 
        return gravedad; 
    }
}
package com.emergencias.model.emergencia;

// clase para representar un accidente
public class Accidente extends Emergencia {
    public Accidente(String ubicacion, Gravedad gravedad) {
        super(ubicacion, gravedad);
    }
}
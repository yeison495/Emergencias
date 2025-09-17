package com.emergencias.model.recurso;

import com.emergencias.model.emergencia.Emergencia;

// interfaz para representar un recurso
public interface Recurso {
    boolean estaDisponible();
    void asignarEmergencia(Emergencia e);
    void liberar();
    String getTipo();
    int calcularPrioridad(Emergencia e);
    int calcularTiempoAtencion(Emergencia e);
    String getResumen();
}
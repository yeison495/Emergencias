package com.emergencias.observer;

import com.emergencias.model.emergencia.Emergencia;

// interfaz para representar un observador de una emergencia
public interface ObservadorEmergencia {
    void notificar(Emergencia emergencia);
}
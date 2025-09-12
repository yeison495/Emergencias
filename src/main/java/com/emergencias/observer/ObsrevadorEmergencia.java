package com.emergencias.observer;

import com.emergencias.model.emergencia.Emergencia;

public interface ObservadorEmergencia {
    void notificar(Emergencia emergencia);
}
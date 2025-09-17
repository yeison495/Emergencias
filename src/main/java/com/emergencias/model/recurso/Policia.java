package com.emergencias.model.recurso;

import com.emergencias.model.emergencia.Emergencia;
import com.emergencias.observer.ObservadorEmergencia;

public class Policia implements Recurso, ObservadorEmergencia {
    private boolean disponible = true;
    private final String base;
    private Emergencia emergenciaAsignada;
    //colores para impresiones de información
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_RESET = "\u001B[0m";

    public Policia(String base) { 
        this.base = base; 
    }

    public boolean estaDisponible() { 
        return disponible; 
    }

    // asignar a la policía a la emergencia
    public void asignarEmergencia(Emergencia e) {
        disponible = false;
        emergenciaAsignada = e;
        System.out.println(ANSI_GREEN + "[INFO] Policía -> Atendiendo emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    // liberar a la policía de la emergencia
    public void liberar() { 
        disponible = true; 
        emergenciaAsignada = null; 
    }
    
    public String getTipo() { 
        return "Policía"; 
    }

    // notificar a la policía de la emergencia
    public void notificar(Emergencia e) {
        if (estaDisponible())
            System.out.println(ANSI_BLUE + "[NOTIFICACIÓN] Policía -> Notificado de emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    // calcular prioridad de la emergencia
    public int calcularPrioridad(Emergencia e) {
        return Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100 - e.getGravedad().ordinal() * 10;
    }

    // calcular tiempo de atención por nivel de gravedad
    public int calcularTiempoAtencion(Emergencia e) {
        int distancia = Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100;
        int peso = switch (e.getGravedad()) {
            case ALTA -> 2; 
            case MEDIA -> 5; 
            case BAJA -> 10;
        };
        return distancia * peso;
    }

    // obtener resumen de la información del recurso
    public String getResumen() {
        return ANSI_GREEN + "[INFO] Recurso Policía desde " + base +
                (emergenciaAsignada != null ? " asignado a emergencia en " + emergenciaAsignada.getUbicacion() + " (" + emergenciaAsignada.getGravedad() + ")" : " disponible") + ANSI_RESET;
    }
}
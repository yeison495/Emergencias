package com.emergencias.model.recurso;

import com.emergencias.model.emergencia.Emergencia;
import com.emergencias.observer.ObservadorEmergencia;

public class Bombero implements Recurso, ObservadorEmergencia {
    private boolean disponible = true;
    private final String base;
    private Emergencia emergenciaAsignada;
    //colores para impresiones de información
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_RESET = "\u001B[0m";

    public Bombero(String base) { 
        this.base = base; 
    }

    // verificar si el bombero está disponible
    public boolean estaDisponible() { 
        return disponible; 
    }

    // asignar a el bombero a la emergencia
    public void asignarEmergencia(Emergencia e) {
        disponible = false;
        emergenciaAsignada = e;
        System.out.println(ANSI_GREEN + "[INFO] Bombero -> Atendiendo emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    // liberar a el bombero de la emergencia
    public void liberar() { 
        disponible = true; 
        emergenciaAsignada = null; 
    }
    
    public String getTipo() { 
        return "Bombero"; 
    }

    // notificar a el bombero de la emergencia
    public void notificar(Emergencia e) {
        if (estaDisponible())
            System.out.println(ANSI_BLUE + "[NOTIFICACIÓN] Bombero -> Notificado de emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    // calcular prioridad de la emergencia
    public int calcularPrioridad(Emergencia e) {
        return Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100 - e.getGravedad().ordinal() * 10;
    }

    // calcular tiempo de atención por nivel de gravedad
    public int calcularTiempoAtencion(Emergencia e) {
        int distancia = Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100;
        int peso = switch (e.getGravedad()) {
            case ALTA -> 2; case MEDIA -> 5; case BAJA -> 10;
        };
        return distancia * peso;
    }
    
    // obtener resumen de la información del recurso
    public String getResumen() {
        return ANSI_GREEN + "[INFO] Recurso Bombero desde " + base +
                (emergenciaAsignada != null ? " asignado a emergencia en " + emergenciaAsignada.getUbicacion() + " (" + emergenciaAsignada.getGravedad() + ")" : " disponible") + ANSI_RESET;
    }
}
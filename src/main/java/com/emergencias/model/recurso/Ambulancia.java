package com.emergencias.model.recurso;

import com.emergencias.model.emergencia.Emergencia;
import com.emergencias.observer.ObservadorEmergencia;

public class Ambulancia implements Recurso, ObservadorEmergencia {
    private boolean disponible = true;
    private final String base;
    private Emergencia emergenciaAsignada;
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_RESET = "\u001B[0m";

    public Ambulancia(String base) { 
        this.base = base; 
    }

    public boolean estaDisponible() { 
        return disponible; 
    }

    public void asignarEmergencia(Emergencia e) {
        disponible = false;
        emergenciaAsignada = e;
        System.out.println(ANSI_GREEN + "[INFO] Ambulancia -> Atendiendo emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    public void liberar() { 
        disponible = true; 
        emergenciaAsignada = null; 
    }

    public String getTipo() { 
        return "Ambulancia"; 
    }

    public void notificar(Emergencia e) {
        if (estaDisponible())
            System.out.println(ANSI_BLUE + "[NOTIFICACIÓN] Ambulancia -> Notificada de emergencia en: " + e.getUbicacion() + ANSI_RESET);
    }

    public int calcularPrioridad(Emergencia e) {
        return Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100 - e.getGravedad().ordinal() * 10;
    }
    
    public int calcularTiempoAtencion(Emergencia e) {
        int distancia = Math.abs(base.hashCode() - e.getUbicacion().hashCode()) % 100;
        int peso = switch (e.getGravedad()) {
            case ALTA -> 2; case MEDIA -> 5; case BAJA -> 10;
        };
        return distancia * peso;
    }
    public String getResumen() {
        return ANSI_GREEN + "[INFO] Recurso Ambulancia desde " + base +
                (emergenciaAsignada != null ? " asignada a emergencia en " + emergenciaAsignada.getUbicacion() + " (" + emergenciaAsignada.getGravedad() + ")" : " disponible") + ANSI_RESET;
    }
}
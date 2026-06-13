package TPE_PROG_3_2026.src.model;

import java.util.Collection;
import java.util.HashMap;

public class Camion {
  private int id;
  private String patente;
  private boolean refrigerado;
  private int capacidadMaxima;
  private int capacidadDisponible;
  private HashMap<Integer, Paquete> paquetes;

  public Camion(int id, String patente, boolean refrigerado, int capacidadMaxima) {
    this.id = id;
    this.patente = patente;
    this.refrigerado = refrigerado;
    this.capacidadMaxima = capacidadMaxima;
    this.capacidadDisponible = capacidadMaxima;
    this.paquetes = new HashMap<>();
  }

  public void asignarPaquete(Paquete paquete) {
    paquetes.put(paquete.getId(), paquete);
    capacidadDisponible -= paquete.getPeso();
  }

  public void desasignarPaquete(Paquete paquete) {
    paquetes.remove(paquete.getId());
    capacidadDisponible += paquete.getPeso();
  }

  public Collection<Paquete> getPaquetes() {
    return paquetes.values();
  }

  public int getCapacidadDisponible() {
    return capacidadDisponible;
  }

  public int getId() {
    return id;
  }

  public String getPatente() {
    return patente;
  }

  public boolean isRefrigerado() {
    return refrigerado;
  }

  public int getCapacidadMaxima() {
    return capacidadMaxima;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();

    sb.append("Camion ")
        .append(id)
        .append(" (")
        .append(patente)
        .append(") ")
        .append(isRefrigerado() ? "Refrigerado" : "No refrigerado")
        .append("\n");

    sb.append("Capacidad maxima: ")
        .append(capacidadMaxima)
        .append(" kg\n");

    sb.append("Capacidad restante: ")
        .append(capacidadDisponible)
        .append(" kg\n");

    if (!paquetes.isEmpty()) {
      sb.append("Paquetes:\n");

      for (Paquete p : paquetes.values()) {
        sb.append("  - ")
            .append(p.getId())
            .append(" ")
            .append(p.isContieneAlimentos() ? "Contiene alimentos" : "No contiene alimentos")
            .append("\n");
      }
    }

    return sb.toString();
  }

}

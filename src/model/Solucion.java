package TPE_PROG_3_2026.src.model;

import java.util.List;

public class Solucion {
  private List<Camion> camiones;
  private int pesoNoAsignado;
  private int cantidadEvaluaciones;

  public Solucion(List<Camion> camiones, int cantidadEvaluaciones, int pesoNoAsignado) {
    this.camiones = camiones;
    this.pesoNoAsignado = pesoNoAsignado;
    this.cantidadEvaluaciones = cantidadEvaluaciones;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();

    sb.append("=== SOLUCION OBTENIDA ===\n\n");

    for (Camion camion : camiones) {
      sb.append(camion).append("\n");
    }

    sb.append("\nPeso no asignado: ")
        .append(pesoNoAsignado)
        .append(" kg\n");

    sb.append("Cantidad de evaluaciones: ")
        .append(cantidadEvaluaciones)
        .append("\n");

    return sb.toString();
  }
}
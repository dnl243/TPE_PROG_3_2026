package TPE_PROG_3_2026.src.model;

import java.util.List;

public class Solucion {
  private List<Camion> camiones;
  private int pesoNoAsignado;
  private int estadosGenerados;

  public Solucion(List<Camion> camiones, int estadosGenerados, int pesoNoAsignado) {
    this.camiones = camiones;
    this.pesoNoAsignado = pesoNoAsignado;
    this.estadosGenerados = estadosGenerados;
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

    sb.append("Estados generados: ")
        .append(estadosGenerados)
        .append("\n");

    return sb.toString();
  }
}
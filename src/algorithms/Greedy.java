package TPE_PROG_3_2026.src.algorithms;

import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.model.Solucion;

public class Greedy {
  private List<Camion> camiones;
  private List<Paquete> paquetes;
  private int pesoNoAsignado;
  private int candidatosConsiderados;

  public Greedy(List<Camion> camiones, List<Paquete> paquetes) {
    this.camiones = camiones;
    this.paquetes = paquetes;
    this.pesoNoAsignado = obtenerPesoTotalPaquetes();
    this.candidatosConsiderados = 0;
  }

  /*
   * Estrategia greedy:
   * Se ordenan los paquetes por peso descendente y se asigna cada paquete
   * al primer camión que cumpla las restricciones. *
   * La idea es ubicar primero los paquetes más pesados para evitar que
   * queden sin asignar cuando las capacidades restantes sean insuficientes. *
   * Esta estrategia no garantiza encontrar la solución óptima.
   */

  // Complejidad: O(n log n + n*m)
  public Solucion asignarPaquetes() {
    // O(n log n) n -> cant paquetes
    ordenarPaquetesPorPesoDesc();

    // O(n*m) n -> cant paquetes, m -> cant camiones
    for (Paquete paquete : paquetes) {

      for (Camion camion : camiones) {
        candidatosConsiderados++;

        if (puedeAsignarse(paquete, camion)) {
          camion.asignarPaquete(paquete);
          pesoNoAsignado -= paquete.getPeso();
          break;
        }
      }
    }

    Solucion solucion = new Solucion(camiones, candidatosConsiderados, pesoNoAsignado);

    return solucion;
  }

  private void ordenarPaquetesPorPesoDesc() {
    paquetes.sort((a, b) -> b.getPeso() - a.getPeso());
  }

  private boolean puedeAsignarse(Paquete p, Camion c) {
    return c.getCapacidadDisponible() >= p.getPeso() && (!p.isContieneAlimentos() || c.isRefrigerado());
  }

  private int obtenerPesoTotalPaquetes() {
    int peso = 0;

    for (Paquete p : paquetes) {
      peso += p.getPeso();
    }

    return peso;
  }
}

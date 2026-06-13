package TPE_PROG_3_2026.src.algorithms;

import java.util.ArrayList;
import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.model.Solucion;

public class Backtracking {
  private List<Camion> camiones;
  private List<Paquete> paquetes;
  private int menorPesoNoAsignado;
  private List<Camion> mejorAsignacion;
  private int estadosGenerados;
  
  public Backtracking(List<Camion> camiones, List<Paquete> paquetes) {
    this.paquetes = paquetes;
    this.camiones = camiones;
    this.menorPesoNoAsignado = obtenerPesoTotalPaquetes();
    this.mejorAsignacion = new ArrayList<>();
    this.estadosGenerados = 0;
  }

  public Solucion asignarPaquetes() {

    backtracking(0, menorPesoNoAsignado);

    Solucion solucion = new Solucion(mejorAsignacion, estadosGenerados, menorPesoNoAsignado);

    return solucion;
  }

  /*
   * Estrategia backtracking:
   * Se utiliza Backtracking para explorar todas las posibles asignaciones
   * de paquetes a camiones buscando la optimización del resultado.
   * Para cada paquete se intenta asignarlo a cada
   * camión válido según las restricciones de capacidad y refrigeración, y
   * luego se retrocede para probar otras alternativas.
   *
   * Se mantiene la mejor solución encontrada hasta el momento, buscando
   * minimizar el peso total de paquetes no asignados. Como poda, si se
   * encuentra una solución donde todos los paquetes fueron asignados,
   * se finaliza la búsqueda ya que no existe una solución mejor posible.
   */

  // Complejidad O(n^m) n -> cant paquetes, m -> cant camiones
  private void backtracking(int indice, int pesoNoAsignado) {
    estadosGenerados++;

    // poda cuando encuentra la mejor solucion
    if (menorPesoNoAsignado == 0)
      return;

    if (indice == paquetes.size()) {
      if (mejorAsignacion.isEmpty() || pesoNoAsignado < menorPesoNoAsignado) {
        menorPesoNoAsignado = pesoNoAsignado;
        mejorAsignacion.clear();
        for (Camion camion : camiones) {
          mejorAsignacion.add(copiarCamion(camion));
        }
      }
    } else {
      Paquete paqueteActual = paquetes.get(indice);
      for (Camion camion : camiones) {
        if (puedeAsignarse(paqueteActual, camion)) {
          camion.asignarPaquete(paqueteActual);
          backtracking(indice + 1, pesoNoAsignado - paqueteActual.getPeso());
          camion.desasignarPaquete(paqueteActual);
        }
      }
      backtracking(indice + 1, pesoNoAsignado);
    }

  }

  private Camion copiarCamion(Camion original) {
    Camion copia = new Camion(original.getId(), original.getPatente(), original.isRefrigerado(),
        original.getCapacidadMaxima());

    for (Paquete p : original.getPaquetes()) {
      copia.asignarPaquete(p);
    }

    return copia;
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

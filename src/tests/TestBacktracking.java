package TPE_PROG_3_2026.src.tests;

import TPE_PROG_3_2026.src.algorithms.Backtracking;
import TPE_PROG_3_2026.src.model.Solucion;
import TPE_PROG_3_2026.src.services.Servicios;

public class TestBacktracking {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("\n===== BACKTRACKING =====");

    Backtracking bt = new Backtracking(
        servicios.getCamiones(),
        servicios.getPaquetes());

    Solucion solucion = bt.asignarPaquetes();

    System.out.println(solucion);
  }
}
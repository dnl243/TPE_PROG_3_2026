package TPE_PROG_3_2026.src.tests;

import TPE_PROG_3_2026.src.algorithms.Greedy;
import TPE_PROG_3_2026.src.model.Solucion;
import TPE_PROG_3_2026.src.services.Servicios;

public class TestGreedy {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("\n===== GREEDY =====");

    Greedy greedy = new Greedy(servicios.getCamiones(), servicios.getPaquetes());

    Solucion solucion = greedy.asignarPaquetes();

    System.out.println(solucion);

  }
}

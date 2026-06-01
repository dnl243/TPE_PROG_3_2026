package TPE_PROG_3_2026.src.tests;

import TPE_PROG_3_2026.src.services.Servicios;
import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;

public class TestCargaDatos {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("===== CAMIONES =====");

    for (Camion camion : servicios.getCamiones()) {
      System.out.println(camion);
    }

    System.out.println("\n===== PAQUETES =====");

    for (Paquete paquete : servicios.getPaquetes()) {
      System.out.println(paquete);
    }
  }
}
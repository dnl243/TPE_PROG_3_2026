package TPE_PROG_3_2026.src.tests;

import java.util.List;

import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.services.Servicios;

public class TestServicio2 {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("\n===== SERVICIO 2 =====");

    List<Paquete> conAlimentos = servicios.servicio2(true);

    System.out.println("\nPaquetes con alimentos:");

    for (Paquete p : conAlimentos) {
      System.out.println(p);
    }

    List<Paquete> sinAlimentos = servicios.servicio2(false);

    System.out.println("\nPaquetes sin alimentos:");

    for (Paquete p : sinAlimentos) {
      System.out.println(p);
    }
  }
}
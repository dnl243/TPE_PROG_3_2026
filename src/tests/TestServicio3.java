package TPE_PROG_3_2026.src.tests;

import java.util.List;

import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.services.Servicios;

public class TestServicio3 {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("\n===== SERVICIO 3 =====");

    List<Paquete> rango1 = servicios.servicio3(1, 50);

    System.out.println("\nUrgencia 1-50");

    for (Paquete p : rango1) {
      System.out.println(p);
    }

    List<Paquete> rango2 = servicios.servicio3(51, 100);

    System.out.println("\nUrgencia 51-100");

    for (Paquete p : rango2) {
      System.out.println(p);
    }
  }
}
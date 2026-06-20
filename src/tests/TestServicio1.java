package TPE_PROG_3_2026.src.tests;

import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.services.Servicios;

public class TestServicio1 {

  public static void ejecutar(String pathCamiones, String pathPaquetes) {

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    System.out.println("\n===== SERVICIO 1 =====");

    Paquete p1 = servicios.servicio1("P003");
    System.out.println("\nCodigo de paquete: P003");
    System.out.println(p1);
    
    Paquete p2 = servicios.servicio1("P005");
    System.out.println("\nCodigo de paquete: P005");
    System.out.println(p2);

  }
}
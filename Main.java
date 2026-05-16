package TPE_PROG_3_2026;

import TPE_PROG_3_2026.src.services.Servicios;

public class Main {
  public static void main(String[] args) {

    String pathCamiones = "./TPE_PROG_3_2026/data/camiones.csv";
    String pathPaquetes = "./TPE_PROG_3_2026/data/paquetes.csv";

    Servicios s = new Servicios(pathCamiones, pathPaquetes);
    s.imprimirCamiones();
    s.imprimirPaquetes();

  }
}

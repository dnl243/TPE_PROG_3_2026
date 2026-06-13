package TPE_PROG_3_2026;

import TPE_PROG_3_2026.src.tests.TestBacktracking;
import TPE_PROG_3_2026.src.tests.TestCargaDatos;
import TPE_PROG_3_2026.src.tests.TestGreedy;
import TPE_PROG_3_2026.src.tests.TestServicio1;
import TPE_PROG_3_2026.src.tests.TestServicio2;
import TPE_PROG_3_2026.src.tests.TestServicio3;

public class Main {

  public static void main(String[] args) {

    String pathCamiones = "./TPE_PROG_3_2026/data/camiones.csv";
    String pathPaquetes = "./TPE_PROG_3_2026/data/paquetes.csv";

    TestCargaDatos.ejecutar(pathCamiones, pathPaquetes);
    TestServicio1.ejecutar(pathCamiones, pathPaquetes);
    TestServicio2.ejecutar(pathCamiones, pathPaquetes);
    TestServicio3.ejecutar(pathCamiones, pathPaquetes);
    TestBacktracking.ejecutar(pathCamiones, pathPaquetes);
    TestGreedy.ejecutar(pathCamiones, pathPaquetes);
  }
}
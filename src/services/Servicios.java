package TPE_PROG_3_2026.src.services;

import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.utils.CSVReader;

public class Servicios {
  // Completar con las estructuras y métodos privados que se requieran.
  private List<Camion> camiones;
  private List<Paquete> paquetes;

  /*
   * Expresar la complejidad temporal del constructor.
   */
  public Servicios(String pathCamiones, String pathPaquetes) {

    CSVReader reader = new CSVReader();

    this.camiones = reader.leerCamiones(pathCamiones);
    this.paquetes = reader.leerPaquetes(pathPaquetes);

  }

  public void imprimirCamiones() {
    System.out.println(camiones);
  }

  public void imprimirPaquetes() {
    System.out.println(paquetes);
  }

  /*
   * Expresar la complejidad temporal del servicio 1.
   */
  // public Paquete servicio1(String codigoPaquete) {
  // }

  /*
   * Expresar la complejidad temporal del servicio 2.
   */
  // public List<Paquete> servicio2(boolean contieneAlimentos) {
  // }

  /*
   * Expresar la complejidad temporal del servicio 3.
   */
  // public List<Paquete> servicio3(int urgenciaMinima, int urgenciaMaxima) {
  // }
}
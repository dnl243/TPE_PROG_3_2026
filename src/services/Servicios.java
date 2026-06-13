package TPE_PROG_3_2026.src.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.utils.CSVReader;

public class Servicios {
  // Completar con las estructuras y métodos privados que se requieran.

  // Estructuras principales
  private List<Camion> camiones;
  private List<Paquete> paquetes;

  // Estructuras auxiliares que permiten resolver Servicios
  private HashMap<String, Paquete> paquetesPorCodigo;
  private List<Paquete> paquetesConAlimentos;
  private List<Paquete> paquetesSinAlimentos;
  private List<List<Paquete>> paquetesPorUrgencia;

  /*
   * Expresar la complejidad temporal del constructor.
   * O(m + n)
   * m -> cant camiones
   * n -> cant paquetes
   */
  public Servicios(String pathCamiones, String pathPaquetes) {

    CSVReader reader = new CSVReader();

    this.camiones = reader.leerCamiones(pathCamiones); // O(m) m -> cantidad de camiones
    this.paquetes = reader.leerPaquetes(pathPaquetes); // O(n) n -> cantidad de paquetes

    this.inicializarMapaCodigo(); // O(n) n -> cantidad de paquetes
    this.inicializarListasAlimentos(); // O(n) n -> cantidad de paquetes
    this.inicializarMapaUrgencia(); // O(n) n -> cantidad de paquetes
  }

  // O(n) n -> cantidad de paquetes
  private void inicializarMapaCodigo() {
    this.paquetesPorCodigo = new HashMap<>();

    for (Paquete p : paquetes) {
      paquetesPorCodigo.put(p.getCodigo(), p);
    }
  }

  // O(n) n -> cantidad de paquetes
  private void inicializarListasAlimentos() {
    this.paquetesConAlimentos = new ArrayList<>();
    this.paquetesSinAlimentos = new ArrayList<>();

    for (Paquete p : paquetes) {
      if (p.isContieneAlimentos()) {
        paquetesConAlimentos.add(p);
      } else {
        paquetesSinAlimentos.add(p);
      }
    }
  }

  // O(n) n -> cantidad de paquetes
  private void inicializarMapaUrgencia() {
    this.paquetesPorUrgencia = new ArrayList<>(101);

    for (int i = 0; i < 101; i++) {
      paquetesPorUrgencia.add(new ArrayList<>());
    }

    for (Paquete p : paquetes) {
      int urgencia = p.getNivelUrgencia();
      paquetesPorUrgencia.get(urgencia).add(p);
    }
  }

  /*
   * Expresar la complejidad temporal del servicio 1.
   * O(1) -> complejidad promedio de busqueda en un Hashmap
   */
  public Paquete servicio1(String codigoPaquete) {
    return paquetesPorCodigo.get(codigoPaquete);
  }

  /*
   * Expresar la complejidad temporal del servicio 2.
   * O(1) -> devolucion de lista completa
   */
  public List<Paquete> servicio2(boolean contieneAlimentos) {
    if (contieneAlimentos) {
      return paquetesConAlimentos;
    } else {
      return paquetesSinAlimentos;
    }
  }

  /*
   * O(r + k)
   * r -> cantidad de niveles de urgencia recorridos
   * k -> cantidad de paquetes retornados
   */
  public List<Paquete> servicio3(int urgenciaMinima, int urgenciaMaxima) {
    List<Paquete> resultado = new ArrayList<>();

    for (int i = urgenciaMinima; i <= urgenciaMaxima; i++) {
      resultado.addAll(paquetesPorUrgencia.get(i));
    }

    return resultado;
  }

  // getters para probar carga de datos
  public List<Camion> getCamiones() {
    return camiones;
  }

  public List<Paquete> getPaquetes() {
    return paquetes;
  }

}
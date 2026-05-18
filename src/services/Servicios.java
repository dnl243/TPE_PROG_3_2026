package TPE_PROG_3_2026.src.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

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
  private TreeMap<Integer, List<Paquete>> paquetesPorUrgencia;

  /*
   * Expresar la complejidad temporal del constructor.
   * O(m + n log n)
   * m -> cant camiones
   * n -> cant paquetes
   */
  public Servicios(String pathCamiones, String pathPaquetes) {

    CSVReader reader = new CSVReader();

    this.camiones = reader.leerCamiones(pathCamiones); // O(m) m -> cantidad de camiones
    this.paquetes = reader.leerPaquetes(pathPaquetes); // O(n) n -> cantidad de paquetes

    this.inicializarMapaCodigo(); // O(n) n -> cantidad de paquetes
    this.inicializarListasAlimentos(); // O(n) n -> cantidad de paquetes
    this.inicializarMapaUrgencia(); // O(n log n) n -> cantidad de paquetes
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

  // O(n * log n) n -> cantidad de paquetes
  // dado que cada insercion es O(log n)
  private void inicializarMapaUrgencia() {
    this.paquetesPorUrgencia = new TreeMap<>();

    for (Paquete p : paquetes) {
      int urgencia = p.getNivelUrgencia();
      if (!paquetesPorUrgencia.containsKey(urgencia)) {
        paquetesPorUrgencia.put(urgencia, new ArrayList<>());
      }
      paquetesPorUrgencia.get(urgencia).add(p);
    }
  }

  /*
   * Expresar la complejidad temporal del servicio 1.
   * O(1)
   */
  public Paquete servicio1(String codigoPaquete) {
    return paquetesPorCodigo.get(codigoPaquete);
  }

  /*
   * Expresar la complejidad temporal del servicio 2.
   * O(1)
   */
  public List<Paquete> servicio2(boolean contieneAlimentos) {
    if (contieneAlimentos) {
      return paquetesConAlimentos;
    } else {
      return paquetesSinAlimentos;
    }
  }

  /*
   * Expresar la complejidad temporal del servicio 3.
   * O(log n + k)
   * n -> cantidad de niveles de urgencia en el TreeMap
   * k -> cantidad de paquetes retornados
   */
  public List<Paquete> servicio3(int urgenciaMinima, int urgenciaMaxima) {
    List<Paquete> resultado = new ArrayList<>();

    SortedMap<Integer, List<Paquete>> rango = paquetesPorUrgencia.subMap(urgenciaMinima, true, urgenciaMaxima, true);

    rango.forEach((key, value) -> {
      resultado.addAll(value);
    });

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
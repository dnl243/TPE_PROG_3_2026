package TPE_PROG_3_2026;

import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;
import TPE_PROG_3_2026.src.services.Servicios;

public class Main {

  public static void main(String[] args) {

    String pathCamiones = "./TPE_PROG_3_2026/data/camiones.csv";
    String pathPaquetes = "./TPE_PROG_3_2026/data/paquetes.csv";

    Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

    // =========================
    // TEST CARGA DE DATOS
    // =========================
    System.out.println("===== CAMIONES =====");
    List<Camion> camiones = servicios.getCamiones();

    for (Camion camion : camiones) {
      System.out.println(camion);
    }

    System.out.println("\n===== PAQUETES =====");
    List<Paquete> paquetes = servicios.getPaquetes();

    for (Paquete paquete : paquetes) {
      System.out.println(paquete);
    }

    // =========================
    // TEST SERVICIO 1
    // =========================
    System.out.println("\n===== SERVICIO 1 =====");
    System.out.println("Buscar paquete por codigo:");

    Paquete paquete = servicios.servicio1("P001");

    if (paquete != null) {
      System.out.println(paquete);
    } else {
      System.out.println("No se encontro el paquete.");
    }

    // =========================
    // TEST SERVICIO 2
    // =========================
    System.out.println("\n===== SERVICIO 2 =====");

    System.out.println("\nPaquetes con alimentos:");
    List<Paquete> conAlimentos = servicios.servicio2(true);

    for (Paquete p : conAlimentos) {
      System.out.println(p);
    }

    System.out.println("\nPaquetes sin alimentos:");
    List<Paquete> sinAlimentos = servicios.servicio2(false);

    for (Paquete p : sinAlimentos) {
      System.out.println(p);
    }

    // =========================
    // TEST SERVICIO 3
    // =========================
    System.out.println("\n===== SERVICIO 3 =====");
    System.out.println("Paquetes con urgencia entre 1 y 50:");

    List<Paquete> rangoUrgencia = servicios.servicio3(1, 50);

    for (Paquete p : rangoUrgencia) {
      System.out.println(p);
    }

    System.out.println("\nPaquetes con urgencia entre 51 y 100:");

    List<Paquete> rangoUrgencia2 = servicios.servicio3(51, 100);

    for (Paquete p : rangoUrgencia2) {
      System.out.println(p);
    }
  }
}
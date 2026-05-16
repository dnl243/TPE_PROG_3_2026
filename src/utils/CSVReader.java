package TPE_PROG_3_2026.src.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import TPE_PROG_3_2026.src.model.Camion;
import TPE_PROG_3_2026.src.model.Paquete;

public class CSVReader {

  // O(n) n -> cantidad de camiones
  public List<Camion> leerCamiones(String path) {
    List<Camion> camiones = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {

      // saltamos 1ra linea
      br.readLine();

      String linea;
      while ((linea = br.readLine()) != null) {
        String[] datos = linea.split(";");

        int id = Integer.parseInt(datos[0]);
        String patente = datos[1];
        boolean refrigerado = datos[2].equals("1");
        double capacidad = Double.parseDouble(datos[3]);

        Camion camion = new Camion(id, patente, refrigerado, capacidad);

        camiones.add(camion);
      }

    } catch (IOException e) {
      e.printStackTrace();
    }

    return camiones;
  }

  // O(n) n -> cantidad de paquetes
  public List<Paquete> leerPaquetes(String path) {
    List<Paquete> paquetes = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {

      // saltamos 1ra linea
      br.readLine();

      String linea;
      while ((linea = br.readLine()) != null) {
        String[] datos = linea.split(";");

        int id = Integer.parseInt(datos[0]);
        String codigo = datos[1];
        double peso = Double.parseDouble(datos[2]);
        boolean contieneAlimentos = datos[3].equals("1");
        int nivelUrgencia = Integer.parseInt(datos[4]);

        Paquete paquete = new Paquete(id, codigo, peso, contieneAlimentos, nivelUrgencia);

        paquetes.add(paquete);
      }

    } catch (IOException e) {
      e.printStackTrace();
    }

    return paquetes;
  }
}

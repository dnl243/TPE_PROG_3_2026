package tpe.src.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import tpe.src.model.Camion;
import tpe.src.model.Paquete;

public class CSVReader {

  public List<Camion> leerCamiones(String path) {
    List<Camion> camiones = new LinkedList<>();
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

  public List<Paquete> leerPaquetes(String path) {
    List<Paquete> paquetes = new LinkedList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {

      // saltamos 1ra linea
      br.readLine();

      String linea;
      while ((linea = br.readLine()) != null) {
        String[] datos = linea.split(";");
      }

    } catch (IOException e) {
      e.printStackTrace();
    }

    return paquetes;
  }
}

package TPE_PROG_3_2026.src.model;

public class Paquete {
  private int id;
  private String codigo;
  private double peso;
  private boolean contieneAlimentos;
  private int nivelUrgencia;

  public Paquete(int id, String codigo, double peso, boolean contieneAlimentos, int nivelUrgencia) {
    this.id = id;
    this.codigo = codigo;
    this.peso = peso;
    this.contieneAlimentos = contieneAlimentos;
    this.nivelUrgencia = nivelUrgencia;
  }

  public int getId() {
    return id;
  }

  public String getCodigo() {
    return codigo;
  }

  public double getPeso() {
    return peso;
  }

  public boolean isContieneAlimentos() {
    return contieneAlimentos;
  }

  public int getNivelUrgencia() {
    return nivelUrgencia;
  }

  @Override
  public String toString() {
    return "Paquete [id=" + id + ", codigo=" + codigo + ", peso=" + peso + ", contieneAlimentos=" + contieneAlimentos
        + ", nivelUrgencia=" + nivelUrgencia + "]";
  }

}

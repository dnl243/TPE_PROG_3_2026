package TPE_PROG_3_2026.src.model;

public class Paquete {
  private int id;
  private String codigo;
  private int peso;
  private boolean contieneAlimentos;
  private int nivelUrgencia;

  public Paquete(int id, String codigo, int peso, boolean contieneAlimentos, int nivelUrgencia) {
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

  public int getPeso() {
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
    StringBuilder sb = new StringBuilder();

    sb.append("Paquete ")
        .append("[id=")
        .append(id)
        .append(", codigo=")
        .append(codigo)
        .append(", peso=")
        .append(peso)
        .append(", contieneAlimentos=")
        .append(contieneAlimentos)
        .append(", nivelUrgencia=")
        .append(nivelUrgencia)
        .append("]");

    return sb.toString();
  }

}

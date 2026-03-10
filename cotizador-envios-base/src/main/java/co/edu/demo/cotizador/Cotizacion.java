package co.edu.demo.cotizador;

// A PROPÓSITO: versión 0 sin encapsulación (campos públicos), sin constructores propios, sin paquetes por capas.
public class Cotizacion {
  private String origen;
  private String destino;
  private double pesoKg;
  private String empresa;
  private String prioridad;   // "NORMAL" o "EXPRESS"
  private boolean seguro;
  
  public String getEmpresa(){
      return empresa;
  }
  
  public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
  
  public String getOrigen(){
      return origen;
  }
  
  public void setOrigen(String origen) {
        this.origen = origen;
    }
  
  public String getDestino(){
      return destino;
  }
  
  public void setDestino(String destino) {
        this.destino = destino;
    }
  
  public double getPesoKg(){
      return pesoKg;
  }
  
  public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }
  
  public String getPrioridad(){
      return prioridad;
  }
  
  public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
  
  public boolean isSeguro(){
      return seguro;
  }
  
  public void setSeguro(boolean seguro){
      this.seguro = seguro;
  }

  // Cálculo (COPS)
  public double base;
  public double porPeso;
  public double recargo;
  public double valorSeguro;
  public double total;
}

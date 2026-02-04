package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class Selector {
  private String typeRequest;

  public Selector(String typeRequest) {
    this.typeRequest = typeRequest;
  }

  public String getTypeRequest() {
    return typeRequest;
  }
}

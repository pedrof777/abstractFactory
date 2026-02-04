package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class FactorySedan extends Factory{
  @Override
  Car typeCar(String getType) {
    if ("Sedan".equalsIgnoreCase(getType)){
      return new Civic("Branco", true, "Sedan");
    }else{
      System.out.println("Tipo não encontrado");
      return null;
    }
  }
}

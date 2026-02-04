package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class FactorySuv extends Factory{
  @Override
  Car typeCar(String getType) {
    if ("SUV".equalsIgnoreCase(getType)){
      return new Jeep("Verde", true, "Suv");
    }else {
      System.out.println("Tipo não encontrado");
      return null;
    }
  }
}

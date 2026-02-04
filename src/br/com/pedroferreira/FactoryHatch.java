package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class FactoryHatch extends Factory{
  @Override
  Car typeCar(String getType) {
    if ("Hatch".equalsIgnoreCase(getType)){
      return new Onix("Prata", true, "Hatch");
    }else {
      System.out.println("Tipo não encontrado");
      return null;
    }
  }
}

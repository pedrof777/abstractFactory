package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class App {
  public static void main(String[] args){
    Selector pedido = new Selector("Hatch");
    Factory factory = getFactory(pedido);
    Car car = factory.create(pedido.getTypeRequest());
  }

  private static Factory getFactory(Selector pedido){
    if (pedido.getTypeRequest().equalsIgnoreCase("Hatch")){
      return new FactoryHatch();
    } else if (pedido.getTypeRequest().equalsIgnoreCase("Suv")) {
      return new FactorySuv();
    } else if (pedido.getTypeRequest().equalsIgnoreCase("Sedan")) {
      return new FactorySedan();
    }else {
      System.out.println("Tipo não encontrado");
      return null;
    }
  }
}

package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public abstract class Car {
  private String color;
  private Boolean isComplete;
  private String tipo;

  public Car(String color, Boolean isComplete, String tipo){
    this.color = color;
    this.isComplete = isComplete;
    this.tipo = tipo;
  }

  public void carComplete(){
    System.out.println(getClass().getSimpleName());
    System.out.println("Carro completo: " + isComplete);
  }
  public void paint(){
    System.out.println("A cor selecionado para pintura foi: " + color);
  }
  public void type(){
    System.out.println("O tipo de carro selecionado: "+ tipo);
  }
}

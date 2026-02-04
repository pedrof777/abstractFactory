package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public abstract class Factory {
  public Car create(String getType){
    Car car = typeCar(getType);
    car = createCar(car);
    return car;

  }

  private Car createCar(Car car) {
    car.carComplete();
    car.type();
    car.paint();
    return car;
  }


  abstract Car typeCar(String getType);
}

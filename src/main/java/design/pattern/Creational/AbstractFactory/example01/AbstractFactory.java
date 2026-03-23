package design.pattern.Creational.AbstractFactory.example01;

public interface AbstractFactory<T>{
  T create(String type);
}

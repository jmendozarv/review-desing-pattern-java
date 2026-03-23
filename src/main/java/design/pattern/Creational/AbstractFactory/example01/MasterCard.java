package design.pattern.Creational.AbstractFactory.example01;

public class MasterCard implements Card {

  @Override
  public String getCardType() {
    return "MASTERCARD";
  }

  @Override
  public String getCardNumber() {
    return "5500 0000 0000 0004";
  }
}

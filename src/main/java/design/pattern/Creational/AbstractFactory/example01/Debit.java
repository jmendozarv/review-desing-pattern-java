package design.pattern.Creational.AbstractFactory.example01;

public class Debit implements PaymentMethod {
  @Override
  public String doPayment() {
    return "Payment done using Debit Card";
  }
}

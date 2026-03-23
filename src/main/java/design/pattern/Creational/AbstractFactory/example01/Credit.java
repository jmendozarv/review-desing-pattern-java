package design.pattern.Creational.AbstractFactory.example01;

public class Credit implements PaymentMethod {
  @Override
  public String doPayment() {
    return "Payment done using Credit Card";
  }
}

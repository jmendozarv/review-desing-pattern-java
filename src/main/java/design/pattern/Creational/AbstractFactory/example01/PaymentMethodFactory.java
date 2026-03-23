package design.pattern.Creational.AbstractFactory.example01;

public class PaymentMethodFactory implements AbstractFactory<PaymentMethod> {
  @Override
  public PaymentMethod create(String type) {
    if (type.equals("Credit Card")) {
      return new Credit();
    } else if (type.equals("Debit Card")) {
      return new Debit();
    }
    return null;
  }
}

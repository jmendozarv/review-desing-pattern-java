package design.pattern.Creational.AbstractFactory.example01;

public class FactoryProvider {
  public static AbstractFactory getFactory(String type) {
    if ("CARD".equalsIgnoreCase(type)) {
      return new CardFactory();
    } else if ("PAYMENT_METHOD".equalsIgnoreCase(type)) {
      return new PaymentMethodFactory();
    }
    return null;
  }
}

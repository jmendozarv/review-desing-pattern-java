package design.pattern.Creational.AbstractFactory.example01;

public class Example01Main {

  public static void main(String[] args) {
    testCardFactory();
  }

  private static void testCardFactory() {
    AbstractFactory<Card> cardFactory = FactoryProvider.getFactory("CARD");
    Card card = cardFactory.create("MASTERCARD");
    System.out.println("Card Type: " + card.getCardType());

    AbstractFactory<PaymentMethod> paymentMethodFactory =
        FactoryProvider.getFactory("PAYMENT_METHOD");
    PaymentMethod paymentMethod = paymentMethodFactory.create("Credit Card");
    System.out.println(paymentMethod.doPayment());
  }
}

package design.pattern.Creational.AbstractFactory.example01;


// Concrete Factory
public class CardFactory implements AbstractFactory<Card> {

  @Override
  public Card create(String type) {
    if ("VISA".equalsIgnoreCase(type)) {
      return new Visa();
    } else if ("MASTERCARD".equalsIgnoreCase(type)) {
      return new MasterCard();
    }
    return null;
  }
}

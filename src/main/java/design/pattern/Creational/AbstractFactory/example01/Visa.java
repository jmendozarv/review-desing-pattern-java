package design.pattern.Creational.AbstractFactory.example01;

public class Visa implements Card {
    @Override
    public String getCardType() {
        return "VISA";
    }

    @Override
    public String getCardNumber() {
        return "4111 1111 1111 1111";
    }
}

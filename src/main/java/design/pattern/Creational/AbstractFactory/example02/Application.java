package design.pattern.Creational.AbstractFactory.example02;

import design.pattern.Creational.AbstractFactory.example02.factory.GUIFactory;
import design.pattern.Creational.AbstractFactory.example02.products.Button;

public class Application {
  private final Button button;
  private final Checkbox checkbox;

  public Application(GUIFactory factory) {
    this.button = factory.createButton();
    this.checkbox = factory.createCheckBox();
  }

  public void render() {
    button.paint();
    checkbox.paint();
  }
}

package design.pattern.Creational.AbstractFactory.example02.concret;

import design.pattern.Creational.AbstractFactory.example02.products.Button;
import design.pattern.Creational.AbstractFactory.example02.products.CheckBox;
import design.pattern.Creational.AbstractFactory.example02.factory.GUIFactory;
import design.pattern.Creational.AbstractFactory.example02.WindowsButton;
import design.pattern.Creational.AbstractFactory.example02.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {

  public Button createButton() {
    return new WindowsButton();
  }

  public CheckBox createCheckBox() {
    return new WindowsCheckbox();
  }
}

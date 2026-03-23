package design.pattern.Creational.AbstractFactory.example02.factory;


import design.pattern.Creational.AbstractFactory.example02.products.Button;
import design.pattern.Creational.AbstractFactory.example02.products.CheckBox;

// ===== Abstract Factory =====
public interface GUIFactory {
  Button createButton();

  CheckBox createCheckBox();
}

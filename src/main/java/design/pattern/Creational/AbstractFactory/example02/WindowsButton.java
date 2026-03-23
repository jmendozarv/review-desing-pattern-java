package design.pattern.Creational.AbstractFactory.example02;

import design.pattern.Creational.AbstractFactory.example02.products.Button;

// ===== Productos concretos: Windows =====
public class WindowsButton implements Button {

  @Override
  public void paint() {
    System.out.println("You have created WindowsButton.");
  }

}

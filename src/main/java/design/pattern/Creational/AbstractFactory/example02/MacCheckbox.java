package design.pattern.Creational.AbstractFactory.example02;


import design.pattern.Creational.AbstractFactory.example02.products.CheckBox;

// ===== Productos concretos: Mac =====
public class MacCheckbox implements CheckBox {

  public void paint() {
    System.out.println("You have created MacCheckbox.");
  }

}


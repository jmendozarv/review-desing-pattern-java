package design.pattern.Creational.AbstractFactory.example02;

import design.pattern.Creational.AbstractFactory.example02.products.CheckBox;

// ===== Productos concretos: Windows =====
public class WindowsCheckbox implements CheckBox {
    @Override
    public void paint() {
        System.out.println("You have created WindowsCheckbox.");
    }
}

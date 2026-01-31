package org.example;

import org.example.animals.Animal;
import org.example.animals.Cat;
import org.example.animals.Dog;
import org.example.animals.Duck;
import org.example.figures.GeometricFigure;
import org.example.figures.Rectangle;
import org.example.figures.Trapezium;
import org.example.figures.Triangle;

public class Main {
    public static void main(String[] args) {

        // A FILE
        GeometricFigure f1 = new Triangle(3, 4, 5);
        GeometricFigure f2 = new Rectangle(4, 6);
        GeometricFigure f3 = new Trapezium(6, 4, 5);

        System.out.println("Triangle area: " + f1.area());
        System.out.println("Rectangle area: " + f2.area());
        System.out.println("Trapezium area: " + f3.area());

        System.out.println("-------------------");

        // B FILE
        Animal a1 = new Dog("Rex");
        Animal a2 = new Cat("Mosh");
        Animal a3 = new Duck("Donald");

        System.out.print(a1.getName() + ": ");
        a1.sound();

        System.out.print(a2.getName() + ": ");
        a2.sound();

        System.out.print(a3.getName() + ": ");
        a3.sound();
    }
}

package org.example.figures;

public class Trapezium extends GeometricFigure{

    private double sideA;
    private double sideB;
    private double high;

    public Trapezium(double sideA, double sideB, double high) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.high = high;
    }

    @Override
    public double area() {
        return (sideA + sideB) * high / 2;
    }

    @Override
    public double perimeter() {
        // soddalashtirilgan (faqat misol uchun)
        return sideA + sideB + 2 * high;
    }
}

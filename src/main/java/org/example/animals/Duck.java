package org.example.animals;

public class Duck extends Animal {

    public Duck(String name) {
        super(name);
    }

    @Override
    public void sound() {
        System.out.println("G'aq G'aq");
    }
}


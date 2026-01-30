package org.example;

public class Pig extends Animal {
    public Pig(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println("Pig " + name + " says: Oink!");
    }

    @Override
    public void picture() {
        System.out.println("   _____  \n" +
                "^..^     \\9\n" +
                "(oo)_____/ \n" +
                "   WW  WW");
    }
}

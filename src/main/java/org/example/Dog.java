package org.example;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println("Dog " + name + " says: Woof!");
    }
    @Override
    public void picture() {
        System.out.println("  ,_-~~~-,    _-~~-_\n" +
                " /        ^-_/      \\_    _-~-.\n" +
                "|      /\\  ,          `-_/     \\\n" +
                "|   /~^\\ '/  /~\\  /~\\   / \\_    \\\n" +
                " \\_/    }/  /        \\  \\ ,_\\    }\n" +
                "        Y  /  /~  /~  |  Y   \\   |\n" +
                "       /   | {Q) {Q)  |  |    \\_/\n" +
                "       |   \\  _===_  /   |\n" +
                "       /  >--{     }--<  \\\n" +
                "     /~       \\_._/       ~\\\n" +
                "    /    *  *   Y    *      \\\n" +
                "    |      * .: | :.*  *    |\n" +
                "    \\    )--__==#==__--     /\n" +
                "     \\_      \\  \\  \\      ,/\n" +
                "       '~_    | |  }   ,~'\n" +
                "          \\   {___/   /\n" +
                "           \\   ~~~   /\n" +
                "           /\\._._._./\\\n" +
                "          {    ^^^    }\n" +
                "           ~-_______-~\n" +
                "            /       \\");
    }
}


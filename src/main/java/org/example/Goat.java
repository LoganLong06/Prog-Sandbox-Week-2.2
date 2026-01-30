package org.example;

public class Goat extends Animal {
    public Goat(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println("Dog " + name + " says: BAAAH!");
    }
    @Override
    public void picture() {
        System.out.println("             ,--._,--.\n" +
                "           ,'  ,'   ,-`.\n" +
                "(`-.__    /  ,'   /\n" +
                " `.   `--'        \\__,--'-.\n" +
                "   `--/       ,-.  ______/\n" +
                "     (o-.     ,o- /\n" +
                "      `. ;        \\\n" +
                "       |:          \\\n" +
                "      ,'`       ,   \\\n" +
                "     (o o ,  --'     :\n" +
                "      \\--','.        ;\n" +
                "       `;;  :       /\n" +
                " -hrr-  ;'  ;  ,' ,'\n" +
                "        ,','  :  '\n" +
                "        \\ \\   :\n" +
                "         `");
    }
}

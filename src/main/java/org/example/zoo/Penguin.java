package org.example.zoo;

public class Penguin  extends  Bird implements Flying, SpecialTrick {
    Penguin(String name, String species, int age) {
        super(name, species, age);
    }



    @Override
    public void feed() {

    }

    @Override
    public void fly() {
        System.out.printf("Penguin %s does not fly.\n", name);
    }

    @Override
    public void trick() {
        System.out.printf("Penguin %s slides on their belly.\n", name);
    }
}

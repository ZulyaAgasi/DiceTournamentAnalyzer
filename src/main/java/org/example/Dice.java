package org.example;

import java.util.Random;

public class Dice {

    private final Random random = new Random();
    private int face;

    public void roll() {
        face = random.nextInt(6)+1;
    }

    public Dice() {}

    public int getFace() {
        return face;
    }

    @Override
    public String toString() {
        return String.valueOf(face);
    }

}

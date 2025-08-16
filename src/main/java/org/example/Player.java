package org.example;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private final Dice dice;
    private final int chips; // количество фишек
    private final List<Integer> rollsHistory = new ArrayList<>();

    public Player(String name, Dice dice, int chips) {
        this.name = name;
        this.dice = dice;
        this.chips = chips;
    }

    public String getName() {
        return name;
    }

    public Dice getDice() {
        return dice;
    }

    public int getChips() {
        return chips;
    }

    public List<Integer> getRollsHistory() {
        return rollsHistory;
    }

    public void addRollInHistory() {
        dice.roll();
        rollsHistory.add(dice.getFace());
    }

    @Override
    public String toString() {
        return this.name;
    }
}

package org.example;

import java.util.List;

public class PlayersList {
    List<Player> players = List.of(
            new Player("Alice", new Dice(), 1000),
            new Player("Bob", new Dice(), 750),
            new Player("Charlie", new Dice(), 500),
            new Player("David", new Dice(), 1200),
            new Player("Eva", new Dice(), 300)
    );

    public List<Player> getPlayers() {
        return players;
    }

}

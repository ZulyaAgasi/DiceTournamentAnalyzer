package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Player> players = new ArrayList<>(new PlayersList().getPlayers());
        DiceTournamentAnalyzer diceTournamentAnalyzer = new DiceTournamentAnalyzer(players);

        // Симулируем 10 бросков для каждого игрока
        int cast = 10;
        players.forEach(player -> {
            for (int i = 0; i < cast; i++) {
                player.addRollInHistory();  // Броски сохраняются в игроке
            }
        });

        System.out.println(diceTournamentAnalyzer.calculateAverageCast());
        System.out.println(diceTournamentAnalyzer.getTheLosersPlayers());
        System.out.println(diceTournamentAnalyzer.getTheLuckyPlayers());
        System.out.println(diceTournamentAnalyzer.getGroupingPlayersByChips());
        System.out.println(diceTournamentAnalyzer.getStablePlayers());
        System.out.println(diceTournamentAnalyzer.getTopThreePlayers());
        System.out.println(diceTournamentAnalyzer.getRiskyPlayers());
        System.out.println(diceTournamentAnalyzer.getPlayersBalancedBones());
        System.out.println(diceTournamentAnalyzer.calculateLuckIndex());

    }
}

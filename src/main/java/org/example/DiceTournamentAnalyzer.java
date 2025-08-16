package org.example;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DiceTournamentAnalyzer {

    private final List<Player> players;

    public DiceTournamentAnalyzer(List<Player> players) {
        this.players = players;
    }

    //Средний результат бросков(Map<Player, Double>).
    public Map<Player, Double> calculateAverageCast() {
        return players.stream()
                .collect(Collectors.toMap(
                        player -> player,
                        player -> player.getRollsHistory().stream()
                                .mapToInt(Integer::intValue)
                                .average()
                                .orElse(0.0)));
    }

    //    Топ-3 игроков с самым высоким средним.
    public List<Player> getTopThreePlayers() {
        return calculateAverageCast().entrySet().stream()
                .sorted(Map.Entry.<Player, Double>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }

    // Неудачники игроки, у которых ≥3 раза выпала 1.
    public List<Player> getTheLosersPlayers() {
        return players.stream()
                .filter(player -> isResultThrows1(player, 3, 1))
                .toList();
    }

    //"Везунчики"– игроки, у которых≥4 раза выпала 6.
    public List<Player> getTheLuckyPlayers() {
        return players.stream()
                .filter(player -> isResultThrows1(player, 4, 6))
                .toList();
    }

    //    Группировка игроков по фишкам(>1000,500-1000,<500).
    public Map<String, List<Player>> getGroupingPlayersByChips() {
        return players.stream()
                .collect(Collectors.groupingBy(player -> player.getChips() < 500 ? "<500" :
                        (player.getChips() > 1000 ? ">1000" : "500-1000")));
    }

    //"Стабильные кости"– у которых ≥8 бросков ≥4.
    public List<Player> getStablePlayers() {
        return players.stream()
                .filter(player -> isResultThrows2(player, 8, 4))
                .toList();
    }

    //"Рисковые игроки"– у которых≥2 раза подряд выпадала 1.
    public List<Player> getRiskyPlayers() {
        return players.stream()
                .filter(player -> Collections.indexOfSubList(player.getRollsHistory(), List.of(1, 1)) != -1)
                .toList();
    }

    //"Сбалансированные кости"– все числа от 1 до 6 выпали хотя бы раз.
    public List<Player> getPlayersBalancedBones() {
        return players.stream()
                .filter(player -> player.getRollsHistory().stream()
                        .distinct()
                        .toList()
                        .size() == 6)
                .toList();
    }

    //"Индекс удачи"=(сумма бросков) / (6 × 10) × chips.
    public Map<Player, Double> calculateLuckIndex() {
        return players.stream()
                .collect(Collectors.toMap(player -> player,
                        player -> player.getRollsHistory().stream()
                                .mapToInt(roll -> roll)
                                .sum() / (6.0 * 10.0) * player.getChips()));
    }
    //    Игрок с наибольшей дисперсией.
//    public List<Player> getMaxVariancePlayers() {
//   }

    private boolean isResultThrows1(Player players, int sum, int value) {
        return players.getRollsHistory().stream()
                .filter(i -> i == value)
                .count() >= sum;
    }

    private boolean isResultThrows2(Player players, int sum, int value) {
        return players.getRollsHistory().stream()
                .filter(i -> i >= value)
                .count() >= sum;
    }

}

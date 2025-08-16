import org.example.Dice;
import org.example.DiceTournamentAnalyzer;
import org.example.Player;
import org.example.PlayersList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DiceTournamentAnalyzerTest {

    private Player makePlayer(String name, int chips, int... rolls) {

        Player p = new Player(name, new Dice(), chips);

        Arrays.stream(rolls).forEach(r -> p.getRollsHistory().add(r));

        return p;

    }

    private DiceTournamentAnalyzer analyzerOff(Player... players) {
        return new DiceTournamentAnalyzer(Arrays.asList(players));
    }


    @Test
    void calculateAverageCast_whenPlayersHaveAreCast_thenGetAverageCast() {

        Player player1 = makePlayer("Alice", 1000, 2, 2);
        Player player2 = makePlayer("Bob", 500, 3, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 4);

        Map<Player, Double> avg1 = analyzerOff(player1).calculateAverageCast();
        Map<Player, Double> avg2 = analyzerOff(player2).calculateAverageCast();
        Map<Player, Double> avg3 = analyzerOff(player3).calculateAverageCast();

        assertEquals(2, avg1.get(player1));
        assertEquals(3, avg2.get(player2));
        assertEquals(4, avg3.get(player3));

    }

    @Test
    void calculateAverageCast_whenPlayersDoNotHaveAreCast_thenNotGetAverageCast() {

        Player player1 = makePlayer("Alice", 1000, 0);

        Map<Player, Double> avg1 = analyzerOff(player1).calculateAverageCast();

        assertEquals(0, avg1.get((player1)));

    }

    @Test
    void getTopThreePlayers_whenPlayersHaveAreCast_thenGetTopThreePlayers() {

        Player player1 = makePlayer("Alice", 1000, 5, 2);
        Player player2 = makePlayer("Bob", 500, 3, 1);
        Player player3 = makePlayer("Jack", 2500, 4, 5);

        List<Player> topThreePlayers = analyzerOff(player1, player2, player3).getTopThreePlayers();

        Player player1Top = topThreePlayers.get(0);
        Player player2Top = topThreePlayers.get(1);
        Player player3Top = topThreePlayers.get(2);

        assertEquals(player3, player1Top);
        assertEquals(player1, player2Top);
        assertEquals(player2, player3Top);

    }

    @Test
    void getTheLosersPlayers_whenTheLosersPlayersExist_thenListIsNotEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 1, 1, 1, 2, 5);
        Player player2 = makePlayer("Bob", 500, 3, 1, 1, 2, 5, 6, 1, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5);

        List<Player> losersPlayers = analyzerOff(player1, player2, player3).getTheLosersPlayers();

        assertEquals(2, losersPlayers.size());

    }

    @Test
    void getTheLosersPlayers_whenTheLosersPlayersNotExist_thenListIsEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 2, 3, 1, 2, 5);
        Player player2 = makePlayer("Bob", 500, 3, 1, 6, 2, 5, 6, 1, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5);

        List<Player> losersPlayers = analyzerOff(player1, player2, player3).getTheLosersPlayers();

        assertEquals(0, losersPlayers.size());

    }

    @Test
    void getTheLuckyPlayers_whenTheLuckyPlayersExist_thenListIsNotEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 6, 6, 6, 6, 6, 5);
        Player player2 = makePlayer("Bob", 500, 3, 1, 6, 6, 6, 6, 1, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5);

        List<Player> luckyPlayers = analyzerOff(player1, player2, player3).getTheLuckyPlayers();

        assertEquals(2, luckyPlayers.size());

    }

    @Test
    void getTheLuckyPlayers_whenTheLuckyPlayersNotExist_thenListIsEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 6, 1, 4, 4, 6, 5);
        Player player2 = makePlayer("Bob", 500, 3, 1, 5, 5, 5, 6, 1, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5);

        List<Player> luckyPlayers = analyzerOff(player1, player2, player3).getTheLuckyPlayers();

        assertEquals(0, luckyPlayers.size());

    }

    @Test
    void getGroupingPlayersByChips_whenChipCategoryPlayers_thenReturnListOfPlayers() {

        Player player1 = makePlayer("Alice", 400, 2, 2, 1, 5, 3, 4);
        Player player2 = makePlayer("Bob", 800, 3, 1, 5, 5, 5, 6, 1, 3);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 5, 1, 5);
        Player player4 = makePlayer("Kate", 1300, 4, 5, 1, 5, 5, 5);

        Map<String, List<Player>> groupingPlayersByChips = analyzerOff(player1, player2, player3, player4).getGroupingPlayersByChips();

        int low = groupingPlayersByChips.get("<500").size();
        int high = groupingPlayersByChips.get(">1000").size();
        int medium = groupingPlayersByChips.get("500-1000").size();

        assertEquals(2, high);
        assertEquals(1, low);
        assertEquals(1, medium);

    }

    @Test
    void getStablePlayers_whenStablePlayersExist_thenGetListIsNotEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 6, 6, 4, 4, 6, 5, 6, 2);
        Player player2 = makePlayer("Bob", 500, 3, 5, 5, 5, 5, 6, 1, 3, 4, 5, 6);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5);

        List<Player> stablePlayers = analyzerOff(player1, player2, player3).getStablePlayers();

        assertEquals(2, stablePlayers.size());
        assertEquals(player1, stablePlayers.get(0));

    }

    @Test
    void getStablePlayers_whenStablePlayersNotExist_thenReturnListIsEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 1, 1, 4, 6, 1, 6, 2, 1);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5, 2, 3, 2, 1, 1, 4, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5, 1, 1);

        List<Player> stablePlayers = analyzerOff(player1, player2, player3).getStablePlayers();

        assertEquals(0, stablePlayers.size());

    }

    @Test
    void getRiskyPlayers_whenRiskyPlayersExist_thenReturnListIsNotEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 1, 1, 4, 6, 1, 6, 2, 1);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5, 2, 3, 2, 1, 1, 4, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5, 6, 3);

        List<Player> riskyPlayers = analyzerOff(player1, player2, player3).getRiskyPlayers();

        assertEquals(2, riskyPlayers.size());

    }

    @Test
    void getRiskyPlayers_whenRiskyPlayersIsNotExist_thenReturnListIsEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 2, 1, 4, 6, 1, 6, 2, 1);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5, 2, 3, 2, 1, 3, 4, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5, 6, 3);

        List<Player> riskyPlayers = analyzerOff(player1, player2, player3).getRiskyPlayers();

        assertEquals(0, riskyPlayers.size());

    }

    @Test
    void getPlayersBalancedBones_whenPlayersHaveAreBalanceBonesExist_thenReturnListIsNotEmpty() {

        Player player1 = makePlayer("Alice", 1000, 5, 1, 2, 3, 4, 6, 1, 6, 2, 1);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5, 2, 3, 2, 1, 3, 4, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 1, 5, 2, 2, 2, 5, 6, 3);

        List<Player> balancedBones = analyzerOff(player1, player2, player3).getPlayersBalancedBones();

        assertEquals(2, balancedBones.size());

    }

    @Test
    void getPlayersBalancedBones_whenPlayersHaveAreBalanceBonesIsNotExist_thenReturnEmptyList() {

        Player player1 = makePlayer("Alice", 1000, 2, 1, 2, 3, 4, 6, 1, 6, 2, 1);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5, 2, 3, 2, 1, 3, 4, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 3, 5, 2, 2, 2, 5, 6, 3);

        List<Player> balancedBones = analyzerOff(player1, player2, player3).getPlayersBalancedBones();

        boolean balancedBonesIsEmpty = balancedBones.isEmpty();

        assertTrue(balancedBonesIsEmpty);

    }

    @Test
    void calculateLuckIndex_whenPlayersHaveAreRolls_thenReturnLuckIndex() {

        Player player1 = makePlayer("Alice", 1000, 2, 1, 2);
        Player player2 = makePlayer("Bob", 500, 3, 2, 5);
        Player player3 = makePlayer("Jack", 2500, 4, 5, 3);

        Map<Player, Double> luckIndex = analyzerOff(player1, player2, player3).calculateLuckIndex();

        boolean containsValue = luckIndex.containsValue(500.0);

        assertTrue(containsValue);

    }

}

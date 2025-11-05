import java.util.HashMap;
import java.util.Map;

/**
 * Bare-bones simulation of Crazy Eights strategies.
 */
public class GameSimulator {

    public static void main(String[] args) {
        int totalGames = 100; // adjust as needed
        Map<String, Integer> wins = new HashMap<>();

        for (int i = 0; i < totalGames; i++) {
            Eights game = new Eights();

            // play until someone wins
            while (!game.isDone()) {
                for (Player p : game.getPlayers()) {
                    if (!game.isDone()) {
                        game.takeTurn(p);
                    }
                }
            }

            // find the winner
            for (Player p : game.getPlayers()) {
                if (p.getHand().isEmpty()) {
                    wins.put(p.getName(), wins.getOrDefault(p.getName(), 0) + 1);
                    break; // only one winner per game
                }
            }
        }

        // print results
        System.out.println("After " + totalGames + " games:");
        for (String name : wins.keySet()) {
            System.out.println(name + " wins: " + wins.get(name));
        }
    }
}

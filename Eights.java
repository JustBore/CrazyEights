import java.util.ArrayList;
import java.util.Scanner;

/**
 * Simulates a game of Crazy Eights.
 * See https://en.wikipedia.org/wiki/Crazy_Eights.
 */
public class Eights {

    private ArrayList<Player> players;  // now supports multiple players
    private int currentPlayerIndex;     // tracks whose turn it is
    private EightsHand drawPile;
    private EightsHand discardPile;
    private Scanner in;

    /**
     * Initializes the state of the game.
     */
    public Eights() {
        EightsDeck deck = new EightsDeck("Deck");
        deck.shuffle();

        // create players
        players = new ArrayList<>();
        players.add(new SmartPlayer("Allen"));
        players.add(new GeniusPlayer("Chris"));
        players.add(new SmartPlayer("Frank"));
        players.add(new GeniusPlayer("Jimmy"));
        // add more players here if desired

        // deal cards to each player
        for (Player p : players) {
            EightsHand hand = new EightsHand(p.getName());
            deck.deal(hand, 5);
            p.setHand(hand);
        }

        // turn one card face up
        discardPile = new EightsHand("Discards");
        deck.deal(discardPile, 1);

        // put the rest of the deck face down
        drawPile = new EightsHand("Draw pile");
        deck.dealAll(drawPile);

        // start with the first player
        currentPlayerIndex = 0;

        // create the scanner we'll use to wait for the user
        in = new Scanner(System.in);
    }

    /**
     * Returns true if any player's hand is empty.
     */
    public boolean isDone() {
        for (Player p : players) {
            if (p.getHand().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Moves cards from the discard pile to the draw pile and shuffles.
     */
    public void reshuffle() {
        // save the top card
        EightsCard prev = (EightsCard) discardPile.popCard();

        // move the rest of the cards
        discardPile.dealAll(drawPile);

        // put the top card back
        discardPile.addCard(prev);

        // shuffle the draw pile
        drawPile.shuffle();
    }

    /**
     * Returns a card from the draw pile.
     */
    public EightsCard drawCard() {
        if (drawPile.isEmpty()) {
            reshuffle();
        }
        return (EightsCard) drawPile.popCard();
    }

    /**
     * Returns the next player in turn order.
     */
    public Player nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return players.get(currentPlayerIndex);
    }

    /**
     * Displays the state of the game.
     */
    public void displayState() {
        for (Player p : players) {
            p.display();
        }
        discardPile.display();
        System.out.print("Draw pile: ");
        System.out.println(drawPile.size() + " cards");
        in.nextLine();
    }

    /**
     * One player takes a turn.
     */
    public void takeTurn(Player player) {
        EightsCard prev = (EightsCard) discardPile.lastCard();
        EightsCard next = (EightsCard) player.play(this, prev);
        discardPile.addCard(next);

        System.out.println(player.getName() + " plays " + next);
        System.out.println();
    }

    /**
     * Plays the game.
     */
    public void playGame() {
        Player player = players.get(currentPlayerIndex);

        // keep playing until there's a winner
        while (!isDone()) {
            displayState();
            takeTurn(player);
            player = nextPlayer();
        }

        // display the final score
        for (Player p : players) {
            p.displayScore();
        }
    }

    /**
     * Returns the list of all players (needed for GameSimulator).
     */
    public ArrayList<Player> getPlayers() {
        return players;
    }

    /**
     * Creates the game and runs it.
     */
    public static void main(String[] args) {
        Eights game = new Eights();
        game.playGame();
    }

}

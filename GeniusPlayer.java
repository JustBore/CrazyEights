public class GeniusPlayer extends Player {

    public GeniusPlayer(String name) {
        super(name);
    }

    @Override
    public Card play(Eights eights, Card prev) {
        Hand hand = getHand();
        Card bestMatch = null;

        // Search for a non-eight matching card with highest rank
        for (int i = 0; i < hand.size(); i++) {
            Card card = hand.getCard(i);
            if (cardMatches(card, prev) && card.getRank() != 8) {
                if (bestMatch == null || card.getRank() > bestMatch.getRank()) {
                    bestMatch = card;
                }
            }
        }

        // If no non-eight match, look for an eight
        if (bestMatch == null) {
            for (int i = 0; i < hand.size(); i++) {
                Card card = hand.getCard(i);
                if (cardMatches(card, prev)) {
                    bestMatch = card;
                    break;
                }
            }
        }

        // Play the chosen card
        if (bestMatch != null) {
            for (int i = 0; i < hand.size(); i++) {
                if (hand.getCard(i).equals(bestMatch)) {
                    return hand.popCard(i);
                }
            }
        }

        // Draw if no match found
        return drawForMatch(eights, prev);
    }
}

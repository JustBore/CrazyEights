public class SmartPlayer extends Player {

    public SmartPlayer(String name) {
        super(name);
    }

    @Override
    public Card play(Eights eights, Card prev) {
        Hand hand = getHand();
        Card bestMatch = null;

        // search for a matching card
        for (int i = 0; i < hand.size(); i++) {
            Card card = hand.getCard(i);
            if (cardMatches(card, prev)) {
                // Prefer an eight first
                if (card.getRank() == 8) {
                    bestMatch = card;
                    break; // immediately play eight if possible
                }
                // Otherwise pick the highest-ranking card
                if (bestMatch == null || card.getRank() > bestMatch.getRank()) {
                    bestMatch = card;
                }
            }
        }

        // if a match was found in hand, play it
        if (bestMatch != null) {
            for (int i = 0; i < hand.size(); i++) {
                if (hand.getCard(i).equals(bestMatch)) {
                    return hand.popCard(i);
                }
            }
        }

        // otherwise draw cards until a match is found
        return drawForMatch(eights, prev);
    }
}

public class EightsCard extends Card {

    public EightsCard(int rank, int suit) {
        super(rank, suit);
    }

    /**
     * Checks whether this card matches another card in Crazy Eights.
     */
    public boolean match(EightsCard other) {
        return this.getSuit() == other.getSuit() ||
               this.getRank() == other.getRank() ||
               this.getRank() == 8;
    }

    /**
     * Returns the score value of this card according to Crazy Eights rules.
     */
    public int scoreCard() {
        int rank = getRank();
        if (rank == 8) return -20;
        else if (rank > 10) return -10;
        else return -rank;
    }
}

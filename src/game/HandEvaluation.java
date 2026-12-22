
package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cards.Card;

public class HandEvaluation {

    private HandType type;
    private List<Card> scoringCards;

    public HandEvaluation(HandType type, List<Card> scoringCards) {

        this.type = type;

        this.scoringCards = new ArrayList<Card>(scoringCards);

    }

    public HandType getType() {
        return type;
    }

    public List<Card> getScoringCards() {
    	// use unmodifiableList so that it is well encapsulated
        return Collections.unmodifiableList(scoringCards);
    }

}

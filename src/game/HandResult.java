
package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cards.Card;
/**
 * Stores the result of hand evaluator examination
 */
public class HandResult {

    private HandType type;
    private List<Card> scoringCards;

    public HandResult(HandType type, List<Card> scoringCards) {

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


package game;

import java.util.List;

import cards.Card;

import game.HandEvaluation;
import game.HandEvaluator;
import game.HandType;

public final class ScoreCalculator {

    private ScoreCalculator() {
        throw new AssertionError("Utility class cannot be instantiated.");
    }

    public static int calculateScore(List<Card> played) {

        HandEvaluation result = HandEvaluator.evaluate(played);
        HandType type = result.getType();

        int chips = 0;
        int mult = 1;

        // Base hand chips and multiplier.
        chips += getBaseChips(type);
        mult = getBaseMult(type);

        // Score each scoring card from left to right.
        for (Card card : result.getScoringCards()) {
            chips += card.getChipValue();

            // Future: Joker effects triggered by individual cards.
        }

        // Future: Joker effects triggered after the hand is scored.

        // Future: Boss Blind effects.

        return chips * mult;
    }

    private static int getBaseChips(HandType type) {

        switch (type) {
            case HIGH_CARD:
                return 5;

            case PAIR:
                return 10;

            case TWO_PAIR:
                return 20;

            case THREE_OF_A_KIND:
                return 30;

            case STRAIGHT:
                return 30;

            case FLUSH:
                return 35;

            case FULL_HOUSE:
                return 40;

            case FOUR_OF_A_KIND:
                return 60;

            case STRAIGHT_FLUSH:
                return 100;


            default:
                throw new IllegalArgumentException(
                        "Unknown hand type: " + type
                );
        }
    }

    private static int getBaseMult(HandType type) {

        switch (type) {
            case HIGH_CARD:
                return 1;

            case PAIR:
                return 2;

            case TWO_PAIR:
                return 2;

            case THREE_OF_A_KIND:
                return 3;

            case STRAIGHT:
                return 4;

            case FLUSH:
                return 4;

            case FULL_HOUSE:
                return 4;

            case FOUR_OF_A_KIND:
                return 7;

            case STRAIGHT_FLUSH:
                return 8;

            default:
                throw new IllegalArgumentException(
                        "Unknown hand type: " + type
                );
        }
    }

    // TODO: Apply Joker effects from left to right.
    private static void applyJokers() {

    }

    // TODO: Apply Boss Blind effects.
    private static void applyBossBlind() {

    }

    // TODO: Apply card-specific effects.
    private static void applyCardEffects() {

    }

    // TODO: Apply final scoring modifications.
    private static void applyFinalModifiers() {

    }
}

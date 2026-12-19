package ru.student.blackjack.attestation3.strategy;

import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;
import ru.student.blackjack.model.Rank;
import java.util.List;

/** A compact basic-strategy decision helper for hit/stand decisions. */
public final class BasicStrategy {
    public Decision decide(Hand hand, Card dealerUpCard) {
        if (hand == null || hand.size() == 0 || dealerUpCard == null)
            throw new IllegalArgumentException("Hand and dealer up-card are required");
        int total = hand.value();
        int dealer = dealerUpCard.value();
        // A hand is soft when at least one Ace can still count as 11
        // without the hand exceeding 21 (for example A + 6 = soft 17).
        int rawTotal = hand.cards().stream().mapToInt(Card::value).sum();
        boolean hasAce = hand.cards().stream().anyMatch(c -> c.rank() == Rank.ACE);
        boolean soft = hasAce && rawTotal <= 21;

        if (hand.isBlackjack() || (soft && total >= 19) || (!soft && total >= 17)) return Decision.STAND;
        if (soft) {
            if (total <= 17) return Decision.HIT;
            if (total == 18 && dealer >= 9) return Decision.HIT;
            return Decision.STAND;
        }
        if (total <= 11) return Decision.HIT;
        if (total >= 17) return Decision.STAND;
        return dealer >= 7 ? Decision.HIT : Decision.STAND;
    }

    private int handsStandThreshold(boolean soft) { return soft ? 19 : 17; }

    public enum Decision { HIT, STAND }
}

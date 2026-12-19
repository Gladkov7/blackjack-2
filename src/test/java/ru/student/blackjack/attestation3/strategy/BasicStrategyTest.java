package ru.student.blackjack.attestation3.strategy;

import org.junit.jupiter.api.Test;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;
import ru.student.blackjack.model.Rank;
import ru.student.blackjack.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

class BasicStrategyTest {

    private final BasicStrategy strategy = new BasicStrategy();

    private Card card(Rank rank) {
        return new Card(Suit.HEARTS, rank);
    }

    private Hand hand(Rank first, Rank second) {
        Hand hand = new Hand();
        hand.add(card(first));
        hand.add(card(second));
        return hand;
    }

    @Test
    void softSeventeenAgainstTenShouldHit() {
        assertEquals(BasicStrategy.Decision.HIT,
                strategy.decide(hand(Rank.ACE, Rank.SIX), card(Rank.TEN)));
    }

    @Test
    void softEighteenAgainstNineShouldHit() {
        assertEquals(BasicStrategy.Decision.HIT,
                strategy.decide(hand(Rank.ACE, Rank.SEVEN), card(Rank.NINE)));
    }

    @Test
    void softEighteenAgainstSixShouldStand() {
        assertEquals(BasicStrategy.Decision.STAND,
                strategy.decide(hand(Rank.ACE, Rank.SEVEN), card(Rank.SIX)));
    }

    @Test
    void hardSixteenAgainstTenShouldHit() {
        assertEquals(BasicStrategy.Decision.HIT,
                strategy.decide(hand(Rank.TEN, Rank.SIX), card(Rank.TEN)));
    }

    @Test
    void hardSeventeenShouldStand() {
        assertEquals(BasicStrategy.Decision.STAND,
                strategy.decide(hand(Rank.TEN, Rank.SEVEN), card(Rank.TEN)));
    }

    @Test
    void hardElevenShouldHit() {
        assertEquals(BasicStrategy.Decision.HIT,
                strategy.decide(hand(Rank.FIVE, Rank.SIX), card(Rank.TEN)));
    }

    @Test
    void hardTwelveAgainstSixShouldStand() {
        assertEquals(BasicStrategy.Decision.STAND,
                strategy.decide(hand(Rank.TEN, Rank.TWO), card(Rank.SIX)));
    }

    @Test
    void hardTwelveAgainstSevenShouldHit() {
        assertEquals(BasicStrategy.Decision.HIT,
                strategy.decide(hand(Rank.TEN, Rank.TWO), card(Rank.SEVEN)));
    }

    @Test
    void blackjackShouldStand() {
        assertEquals(BasicStrategy.Decision.STAND,
                strategy.decide(hand(Rank.ACE, Rank.KING), card(Rank.SIX)));
    }

    @Test
    void nullHandShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> strategy.decide(null, card(Rank.SIX)));
    }

    @Test
    void nullDealerCardShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> strategy.decide(hand(Rank.TEN, Rank.SIX), null));
    }

    @Test
    void emptyHandShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> strategy.decide(new Hand(), card(Rank.SIX)));
    }
}

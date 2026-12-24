package ru.student.blackjack.attestation3.strategy;

import org.junit.jupiter.api.Test;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Rank;
import ru.student.blackjack.model.Suit;

import static org.junit.jupiter.api.Assertions.*;

class HiLoCounterTest {

    private Card card(Rank rank) {
        return new Card(Suit.values()[0], rank);
    }

    @Test
    void lowCardIncreasesCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.TWO));

        assertEquals(1, counter.getRunningCount());
    }

    @Test
    void middleCardDoesNotChangeCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.EIGHT));

        assertEquals(0, counter.getRunningCount());
    }

    @Test
    void highCardDecreasesCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.TEN));

        assertEquals(-1, counter.getRunningCount());
    }

    @Test
    void aceDecreasesCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.ACE));

        assertEquals(-1, counter.getRunningCount());
    }

    @Test
    void resetClearsCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.TWO));
        counter.observe(card(Rank.THREE));
        counter.reset();

        assertEquals(0, counter.getRunningCount());
    }

    @Test
    void trueCountUsesDecksRemaining() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.TWO));
        counter.observe(card(Rank.THREE));

        assertEquals(1.0, counter.getTrueCount(2));
    }

    @Test
    void recommendedBetIncreasesWithPositiveCount() {
        HiLoCounter counter = new HiLoCounter();

        counter.observe(card(Rank.TWO));
        counter.observe(card(Rank.THREE));

        assertEquals(300, counter.recommendedBet(100, 1));
    }

    @Test
    void invalidDeckCountThrowsException() {
        HiLoCounter counter = new HiLoCounter();

        assertThrows(
            IllegalArgumentException.class,
            () -> counter.getTrueCount(0)
        );
    }
}

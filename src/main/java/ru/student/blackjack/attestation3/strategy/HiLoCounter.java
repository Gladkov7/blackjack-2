package ru.student.blackjack.attestation3.strategy;

import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Rank;

public final class HiLoCounter {

    private int runningCount;

    public void observe(Card card) {
        Rank rank = card.rank();

        if (rank.getValue() >= 2 && rank.getValue() <= 6) {
            runningCount++;
        } else if (rank.getValue() >= 10 || rank == Rank.ACE) {
            runningCount--;
        }
    }

    public int getRunningCount() {
        return runningCount;
    }

    public void reset() {
        runningCount = 0;
    }

    public double getTrueCount(int decksRemaining) {
        if (decksRemaining <= 0) {
            throw new IllegalArgumentException("Decks remaining must be positive");
        }
        return (double) runningCount / decksRemaining;
    }

    public int recommendedBet(int baseBet, int decksRemaining) {
        if (baseBet <= 0) {
            throw new IllegalArgumentException("Base bet must be positive");
        }

        int trueCount = (int) Math.floor(getTrueCount(decksRemaining));
        int multiplier = Math.max(1, Math.min(5, 1 + trueCount));

        return baseBet * multiplier;
    }
}

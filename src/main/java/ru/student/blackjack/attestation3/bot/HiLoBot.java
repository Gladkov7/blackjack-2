package ru.student.blackjack.attestation3.bot;

import ru.student.blackjack.attestation3.strategy.BasicStrategy;
import ru.student.blackjack.attestation3.strategy.HiLoCounter;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;

public final class HiLoBot implements Bot {

    private final BasicStrategy strategy = new BasicStrategy();
    private final HiLoCounter counter = new HiLoCounter();

    private final int baseBet;

    public HiLoBot(int baseBet) {
        if (baseBet <= 0) {
            throw new IllegalArgumentException("Base bet must be positive");
        }
        this.baseBet = baseBet;
    }

    @Override
    public BasicStrategy.Decision chooseAction(Hand hand, Card dealerUpCard) {
        return strategy.decide(hand, dealerUpCard);
    }

    public void observeCard(Card card) {
        counter.observe(card);
    }

    public int getRunningCount() {
        return counter.getRunningCount();
    }

    public int getRecommendedBet(int decksRemaining) {
        return counter.recommendedBet(baseBet, decksRemaining);
    }

    public void resetCount() {
        counter.reset();
    }

    @Override
    public String getName() {
        return "Hi-Lo Bot";
    }
}

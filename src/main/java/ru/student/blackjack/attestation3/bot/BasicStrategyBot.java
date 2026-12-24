package ru.student.blackjack.attestation3.bot;

import ru.student.blackjack.attestation3.strategy.BasicStrategy;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;

public final class BasicStrategyBot implements Bot {

    private final BasicStrategy strategy = new BasicStrategy();

    @Override
    public BasicStrategy.Decision chooseAction(Hand hand, Card dealerUpCard) {
        return strategy.decide(hand, dealerUpCard);
    }

    @Override
    public String getName() {
        return "Basic Strategy Bot";
    }
}

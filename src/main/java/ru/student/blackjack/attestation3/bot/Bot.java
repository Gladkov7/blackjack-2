package ru.student.blackjack.attestation3.bot;

import ru.student.blackjack.attestation3.strategy.BasicStrategy;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;

public interface Bot {
    BasicStrategy.Decision chooseAction(Hand hand, Card dealerUpCard);
    String getName();
}

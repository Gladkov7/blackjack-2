package ru.student.blackjack.attestation3.bot;

import java.util.Random;
import ru.student.blackjack.attestation3.strategy.BasicStrategy;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;

public final class RandomBot implements Bot {

    private final Random random;

    public RandomBot(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public BasicStrategy.Decision chooseAction(Hand hand, Card dealerUpCard) {
        return random.nextBoolean()
                ? BasicStrategy.Decision.HIT
                : BasicStrategy.Decision.STAND;
    }

    @Override
    public String getName() {
        return "Random Bot";
    }
}

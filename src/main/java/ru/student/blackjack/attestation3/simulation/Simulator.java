package ru.student.blackjack.attestation3.simulation;

import ru.student.blackjack.attestation3.bot.Bot;
import ru.student.blackjack.attestation3.bot.HiLoBot;
import ru.student.blackjack.attestation3.strategy.BasicStrategy;
import ru.student.blackjack.model.Card;
import ru.student.blackjack.model.Hand;
import ru.student.blackjack.model.Shoe;

public final class Simulator {

    public record Result(
            long rounds,
            long wins,
            long losses,
            long pushes,
            long blackjacks,
            double profit
    ) {
        public double winRate() {
            return rounds == 0 ? 0 : (double) wins / rounds;
        }

        public double casinoEdge() {
            return rounds == 0 ? 0 : -profit / rounds;
        }
    }

    private final int deckCount;
    private final int baseBet;
    private final long seed;

    public Simulator(int deckCount, int baseBet, long seed) {
        if (deckCount <= 0 || baseBet <= 0) {
            throw new IllegalArgumentException("Invalid simulation settings");
        }

        this.deckCount = deckCount;
        this.baseBet = baseBet;
        this.seed = seed;
    }

    public Result run(Bot bot, long rounds) {
        if (bot == null || rounds < 0) {
            throw new IllegalArgumentException("Invalid simulation arguments");
        }

        Shoe shoe = new Shoe(deckCount, seed);

        long wins = 0;
        long losses = 0;
        long pushes = 0;
        long blackjacks = 0;
        double profit = 0;

        for (long round = 0; round < rounds; round++) {

            if (shoe.remaining() < 15) {
                shoe = new Shoe(deckCount, seed + round + 1);
                if (bot instanceof HiLoBot hilo) {
                    hilo.resetCount();
                }
            }

            Hand player = new Hand();
            Hand dealer = new Hand();

            int decksRemaining = Math.max(
                    1, (int) Math.ceil((double) shoe.remaining() / 52)
            );

            int bet = baseBet;
            if (bot instanceof HiLoBot hilo) {
                bet = hilo.getRecommendedBet(decksRemaining);
            }

            Card playerFirst = shoe.draw();
            Card dealerFirst = shoe.draw();
            Card playerSecond = shoe.draw();
            Card dealerSecond = shoe.draw();

            player.add(playerFirst);
            dealer.add(dealerFirst);
            player.add(playerSecond);
            dealer.add(dealerSecond);

            observe(bot, playerFirst);
            observe(bot, dealerFirst);
            observe(bot, playerSecond);
            observe(bot, dealerSecond);

            boolean playerBlackjack = player.isBlackjack();
            boolean dealerBlackjack = dealer.isBlackjack();

            if (playerBlackjack || dealerBlackjack) {
                if (playerBlackjack && dealerBlackjack) {
                    pushes++;
                } else if (playerBlackjack) {
                    wins++;
                    blackjacks++;
                    profit += bet * 1.5;
                } else {
                    losses++;
                    profit -= bet;
                }
                continue;
            }

            while (!player.isBust()) {
                BasicStrategy.Decision decision =
                        bot.chooseAction(player, dealerFirst);

                if (decision == BasicStrategy.Decision.STAND) {
                    break;
                }

                Card card = shoe.draw();
                player.add(card);
                observe(bot, card);
            }

            if (player.isBust()) {
                losses++;
                profit -= bet;
                continue;
            }

            while (dealer.value() < 17) {
                Card card = shoe.draw();
                dealer.add(card);
                observe(bot, card);
            }

            if (dealer.isBust() || player.value() > dealer.value()) {
                wins++;
                profit += bet;
            } else if (player.value() < dealer.value()) {
                losses++;
                profit -= bet;
            } else {
                pushes++;
            }
        }

        return new Result(rounds, wins, losses, pushes, blackjacks, profit);
    }

    private void observe(Bot bot, Card card) {
        if (bot instanceof HiLoBot hilo) {
            hilo.observeCard(card);
        }
    }
}

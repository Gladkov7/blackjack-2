package ru.student.blackjack.attestation3.simulation;

import ru.student.blackjack.attestation3.bot.BasicStrategyBot;

public final class BenchmarkMain {

    public static void main(String[] args) {
        long rounds = 1_000_000L;
        int decks = 6;
        int bet = 100;
        long seed = 42L;

        Simulator simulator = new Simulator(decks, bet, seed);

        System.out.println("Blackjack benchmark");
        System.out.println("Rounds: " + rounds);

        long startSingle = System.nanoTime();

        Simulator.Result singleResult =
                simulator.run(new BasicStrategyBot(), rounds);

        long singleTime = System.nanoTime() - startSingle;

        ParallelSimulator parallel = new ParallelSimulator();

        long startParallel = System.nanoTime();

        Simulator.Result parallelResult =
                parallel.run(rounds, Runtime.getRuntime().availableProcessors(),
                        decks, bet, seed);

        long parallelTime = System.nanoTime() - startParallel;

        System.out.println("\nSingle-thread result:");
        printResult(singleResult);
        System.out.printf("Time: %.3f seconds%n", singleTime / 1e9);

        System.out.println("\nMulti-thread result:");
        printResult(parallelResult);
        System.out.printf("Time: %.3f seconds%n", parallelTime / 1e9);

        System.out.printf(
                "%nSpeedup: %.2fx%n",
                (double) singleTime / parallelTime
        );
    }

    private static void printResult(Simulator.Result result) {
        System.out.println("Rounds: " + result.rounds());
        System.out.println("Wins: " + result.wins());
        System.out.println("Losses: " + result.losses());
        System.out.println("Pushes: " + result.pushes());
        System.out.println("Blackjacks: " + result.blackjacks());
        System.out.printf("Profit: %.2f%n", result.profit());
    }
}

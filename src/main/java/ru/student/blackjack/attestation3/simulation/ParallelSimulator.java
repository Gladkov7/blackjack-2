package ru.student.blackjack.attestation3.simulation;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ru.student.blackjack.attestation3.bot.BasicStrategyBot;

public final class ParallelSimulator {

    public Simulator.Result run(
            long rounds,
            int threads,
            int deckCount,
            int baseBet,
            long seed
    ) {
        if (rounds < 0 || threads <= 0) {
            throw new IllegalArgumentException("Invalid simulation settings");
        }

        if (rounds == 0) {
            return new Simulator.Result(0, 0, 0, 0, 0, 0);
        }

        int taskCount = (int) Math.min(rounds, threads);
        long roundsPerTask = rounds / taskCount;
        long remainder = rounds % taskCount;

        ExecutorService executor = Executors.newFixedThreadPool(taskCount);

        try {
            List<Callable<Simulator.Result>> tasks = new ArrayList<>();

            for (int i = 0; i < taskCount; i++) {
                final int taskIndex = i;
                final long taskRounds =
                        roundsPerTask + (i < remainder ? 1 : 0);

                tasks.add(() -> {
                    Simulator simulator = new Simulator(
                            deckCount,
                            baseBet,
                            seed + taskIndex
                    );

                    return simulator.run(
                            new BasicStrategyBot(),
                            taskRounds
                    );
                });
            }

            List<Future<Simulator.Result>> futures =
                    executor.invokeAll(tasks);

            long wins = 0;
            long losses = 0;
            long pushes = 0;
            long blackjacks = 0;
            double profit = 0;

            for (Future<Simulator.Result> future : futures) {
                Simulator.Result result = future.get();

                wins += result.wins();
                losses += result.losses();
                pushes += result.pushes();
                blackjacks += result.blackjacks();
                profit += result.profit();
            }

            return new Simulator.Result(
                    rounds,
                    wins,
                    losses,
                    pushes,
                    blackjacks,
                    profit
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Simulation interrupted", e);

        } catch (ExecutionException e) {
            throw new IllegalStateException("Simulation failed", e.getCause());

        } finally {
            executor.shutdown();
        }
    }
}

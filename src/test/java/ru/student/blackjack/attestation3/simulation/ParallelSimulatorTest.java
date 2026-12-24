package ru.student.blackjack.attestation3.simulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParallelSimulatorTest {

    @Test
    void parallelSimulationRunsRequestedRounds() {
        ParallelSimulator simulator = new ParallelSimulator();

        Simulator.Result result =
                simulator.run(1000, 4, 6, 100, 42L);

        assertEquals(1000, result.rounds());
    }

    @Test
    void allRoundsAreCounted() {
        ParallelSimulator simulator = new ParallelSimulator();

        Simulator.Result result =
                simulator.run(1000, 4, 6, 100, 42L);

        assertEquals(
                result.rounds(),
                result.wins() + result.losses() + result.pushes()
        );
    }

    @Test
    void zeroRoundsReturnZeroResults() {
        ParallelSimulator simulator = new ParallelSimulator();

        Simulator.Result result =
                simulator.run(0, 4, 6, 100, 42L);

        assertEquals(0, result.rounds());
        assertEquals(0, result.profit());
    }

    @Test
    void invalidThreadCountIsRejected() {
        ParallelSimulator simulator = new ParallelSimulator();

        assertThrows(
                IllegalArgumentException.class,
                () -> simulator.run(100, 0, 6, 100, 42L)
        );
    }
}

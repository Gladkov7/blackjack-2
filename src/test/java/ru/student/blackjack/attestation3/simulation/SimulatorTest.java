package ru.student.blackjack.attestation3.simulation;

import org.junit.jupiter.api.Test;
import ru.student.blackjack.attestation3.bot.BasicStrategyBot;

import static org.junit.jupiter.api.Assertions.*;

class SimulatorTest {

    @Test
    void simulationRunsRequestedNumberOfRounds() {
        Simulator simulator = new Simulator(6, 100, 42L);

        Simulator.Result result =
                simulator.run(new BasicStrategyBot(), 100);

        assertEquals(100, result.rounds());
    }

    @Test
    void allRoundsHaveAResult() {
        Simulator simulator = new Simulator(6, 100, 42L);

        Simulator.Result result =
                simulator.run(new BasicStrategyBot(), 100);

        assertEquals(
                result.rounds(),
                result.wins() + result.losses() + result.pushes()
        );
    }

    @Test
    void simulationProducesFiniteProfit() {
        Simulator simulator = new Simulator(6, 100, 42L);

        Simulator.Result result =
                simulator.run(new BasicStrategyBot(), 100);

        assertTrue(Double.isFinite(result.profit()));
    }

    @Test
    void zeroRoundsAreAllowed() {
        Simulator simulator = new Simulator(6, 100, 42L);

        Simulator.Result result =
                simulator.run(new BasicStrategyBot(), 0);

        assertEquals(0, result.rounds());
        assertEquals(0.0, result.profit());
    }

    @Test
    void invalidDeckCountIsRejected() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Simulator(0, 100, 42L)
        );
    }
}

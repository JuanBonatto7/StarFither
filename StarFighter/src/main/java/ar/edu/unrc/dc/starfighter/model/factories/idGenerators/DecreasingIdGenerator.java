package ar.edu.unrc.dc.starfighter.model.factories.idGenerators;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Generates unique identifiers in decreasing order.
 * Thread-safe implementation using AtomicInteger for concurrent access.
 */
public class DecreasingIdGenerator implements IdGenerator {
    private final AtomicInteger counter;

    /**
     * Creates a DecreasingIdGenerator with the specified starting value.
     *
     * @param start the initial value for the counter
     */
    public DecreasingIdGenerator(int start) {
        this.counter = new AtomicInteger(start);
    }

    /**
     * Generates the next identifier by decrementing the counter.
     *
     * @return the next decreasing identifier
     */
    @Override
    public int nextId() {
        int nextId = counter.getAndDecrement();
        return nextId;
    }
}

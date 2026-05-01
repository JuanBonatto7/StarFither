package ar.edu.unrc.dc.starfighter.model.factories.idGenerators;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Generates unique identifiers in increasing order.
 * Thread-safe implementation using AtomicInteger for concurrent access.
 */
public class IncreasingIdGenerator implements IdGenerator {
    private final AtomicInteger counter;

    /**
     * Creates an IncreasingIdGenerator with the specified starting value.
     *
     * @param start the initial value for the counter
     */
    public IncreasingIdGenerator(int start) {
        this.counter = new AtomicInteger(start);
    }

    /**
     * Generates the next identifier by incrementing the counter.
     *
     * @return the next increasing identifier
     */
    @Override
    public int nextId() {
        int nextId = counter.getAndIncrement();
        return nextId;
    }
}

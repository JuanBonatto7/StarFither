package ar.edu.unrc.dc.starfighter.model;

import java.util.Objects;

/**
 * Generic immutable pair container holding two values of different types.
 * Used throughout the codebase for coordinate pairs and similar two-value collections.
 */
public class Tuple<T, U> {
    public T first;
    public U second;

    /** Creates tuple with two values. */
    public Tuple(T first, U second){
        this.first = first;
        this.second = second;
    }

    /** Returns first value. */
    public T getFirst(){
        return first;
    }

    /** Returns second value. */
    public U getSecond(){
        return second;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Tuple<?, ?> tuple = (Tuple<?, ?>) obj;
        return Objects.equals(first, tuple.first) && Objects.equals(second, tuple.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
}

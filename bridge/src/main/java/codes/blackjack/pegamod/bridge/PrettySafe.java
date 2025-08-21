package codes.blackjack.pegamod.bridge;

/** This is pretty safe. */
public class PrettySafe {
    /**
     * Performs an unchecked cast without raising a warning.
     *
     * @param o source object
     * @param <T> target type
     * @return the source object cast to T
     * @throws ClassCastException if the object is not of the expected type
     */
    @SuppressWarnings("unchecked")
    public static <T> T cast(Object o) {
        return (T) o;
    }
}

package codes.blackjack.pegamod.bridge;

public class PrettySafe {
    @SuppressWarnings("unchecked")
    public static <T> T cast(Object o) {
        return (T) o;
    }
}

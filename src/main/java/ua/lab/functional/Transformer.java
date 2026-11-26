package ua.lab.functional;

import java.util.Objects;

/**
 * Власний узагальнений функціональний інтерфейс: перетворює значення типу T у значення типу R.
 *
 * @param <T> тип вхідного значення
 * @param <R> тип результату
 */
@FunctionalInterface
public interface Transformer<T, R> {

    /** Єдиний абстрактний метод інтерфейсу. */
    R transform(T input);

    /** Метод за замовчуванням: виконує this, а потім next (композиція). */
    default <V> Transformer<T, V> then(Transformer<? super R, ? extends V> next) {
        Objects.requireNonNull(next, "next must not be null");
        return input -> next.transform(transform(input));
    }

    /** Статичний метод: повертає перетворювач, що не змінює значення. */
    static <T> Transformer<T, T> identity() {
        return input -> input;
    }
}

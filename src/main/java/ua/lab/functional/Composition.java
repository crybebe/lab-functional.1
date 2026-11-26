package ua.lab.functional;

import java.util.function.Function;

/** Приклади композиції функцій: andThen та compose, вплив порядку. */
public final class Composition {

    private Composition() {
    }

    // ---- Приклад 1: числа ----
    public static final Function<Integer, Integer> ADD_TWO = x -> x + 2;
    public static final Function<Integer, Integer> MULTIPLY_BY_THREE = x -> x * 3;

    /** (x + 2) * 3 : спочатку ADD_TWO, потім MULTIPLY_BY_THREE. */
    public static int addThenMultiply(int x) {
        return ADD_TWO.andThen(MULTIPLY_BY_THREE).apply(x);
    }

    /** (x * 3) + 2 : compose виконує аргумент першим. */
    public static int multiplyThenAdd(int x) {
        return ADD_TWO.compose(MULTIPLY_BY_THREE).apply(x);
    }

    // ---- Приклад 2: рядки ----
    public static final Function<String, String> REVERSE = StringTools::reverse;
    public static final Function<String, String> EXCLAIM = s -> s + "!";

    /** reverse, потім "!" : "hello" -> "olleh" -> "olleh!" */
    public static String reverseThenExclaim(String s) {
        return REVERSE.andThen(EXCLAIM).apply(s);
    }

    /** "!" , потім reverse : "hello" -> "hello!" -> "!olleh" */
    public static String exclaimThenReverse(String s) {
        return REVERSE.compose(EXCLAIM).apply(s);
    }
}

package ua.lab.functional;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/** Конвеєр: фільтрація (Predicate) -> перетворення (Function) -> побічна дія (Consumer) -> агрегування. */
public final class Pipeline {

    private Pipeline() {
    }

    /** Крок 1-2: відфільтрувати та перетворити. */
    public static <T, R> List<R> filterAndMap(List<T> data,
                                              Predicate<? super T> filter,
                                              Function<? super T, ? extends R> mapper) {
        return data.stream()
                .filter(filter)
                .<R>map(mapper)
                .toList();
    }

    /** Повний конвеєр: повертає суму перетворених значень, кожне значення передає в Consumer. */
    public static <T> double run(List<T> data,
                                 Predicate<? super T> filter,
                                 Function<? super T, Double> mapper,
                                 Consumer<? super Double> consumer) {
        List<Double> mapped = filterAndMap(data, filter, mapper);
        mapped.forEach(consumer);
        return mapped.stream().reduce(0.0, Double::sum);
    }
}

package ua.lab.functional;

import java.util.Random;
import java.util.stream.IntStream;

/**
 * Порівняння продуктивності на масиві з 10 000 елементів:
 * сума квадратів парних чисел — цикл for проти IntStream.
 */
public class Benchmark {

    private static final int SIZE = 10_000;
    private static final int WARMUP = 2_000;
    private static final int RUNS = 5_000;

    static long sink; // щоб JIT не видалив обчислення

    static long loopVersion(int[] data) {
        long sum = 0;
        for (int v : data) {
            if (v % 2 == 0) {
                sum += (long) v * v;
            }
        }
        return sum;
    }

    static long streamVersion(int[] data) {
        return IntStream.of(data)
                .filter(v -> v % 2 == 0)
                .mapToLong(v -> (long) v * v)
                .sum();
    }

    interface Task {
        long run(int[] data);
    }

    static double measure(Task task, int[] data) {
        for (int i = 0; i < WARMUP; i++) {
            sink += task.run(data);
        }
        long start = System.nanoTime();
        for (int i = 0; i < RUNS; i++) {
            sink += task.run(data);
        }
        return (System.nanoTime() - start) / (double) RUNS;
    }

    public static void main(String[] args) {
        int[] data = new Random(42).ints(SIZE, 0, 1000).toArray();

        System.out.println("Результати однакові: " + (loopVersion(data) == streamVersion(data)));
        double loopNs = measure(Benchmark::loopVersion, data);
        double streamNs = measure(Benchmark::streamVersion, data);

        System.out.printf("Розмір масиву: %d, прогонів: %d%n", SIZE, RUNS);
        System.out.printf("Цикл for : %.0f нс/прогін (%.1f мкс)%n", loopNs, loopNs / 1000);
        System.out.printf("IntStream: %.0f нс/прогін (%.1f мкс)%n", streamNs, streamNs / 1000);
        System.out.printf("Відношення stream/loop: %.2f%n", streamNs / loopNs);
    }
}

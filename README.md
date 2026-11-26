# Лабораторна робота: функціональні інтерфейси, лямбда-вирази та композиція функцій

Java 17, Maven, JUnit 5.

## Структура
- `Transformer` — власний узагальнений функціональний інтерфейс (default `then`, static `identity`)
- `StringTools` — статичний та екземплярний методи для посилань на методи
- `Pipeline` — конвеєр Predicate → Function → Consumer → агрегування
- `Composition` — `andThen` / `compose`, вплив порядку
- `Benchmark` — порівняння циклу for та IntStream на 10 000 елементів
- `Main` — демонстрація завдань 1–4
- `LabTest` — 11 модульних тестів

## Запуск
```
mvn compile exec:java -Dexec.mainClass=ua.lab.functional.Main
mvn test
```
Бенчмарк: запустити клас `ua.lab.functional.Benchmark` (з IDE або `java -cp target/classes ua.lab.functional.Benchmark`).

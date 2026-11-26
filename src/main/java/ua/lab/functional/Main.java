package ua.lab.functional;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        task2LambdasAndMethodRefs();
        task3Pipeline();
        task4Composition();
    }

    // ---------- Завдання 1-2: власний інтерфейс, лямбди, посилання на методи ----------
    static void task2LambdasAndMethodRefs() {
        System.out.println("=== Завдання 1-2: Transformer, лямбди та посилання на методи ===");

        Transformer<String, Integer> lengthLambda = s -> s.length();
        Transformer<String, Integer> lengthRef = String::length;                 // екземплярний метод довільного об'єкта
        Transformer<String, String> reverseRef = StringTools::reverse;           // статичний метод
        StringTools tools = new StringTools(">> ");
        Transformer<String, String> prefixRef = tools::addPrefix;                // екземплярний метод конкретного об'єкта

        String word = "Lambda";
        System.out.println("Лямбда  length(\"" + word + "\")       = " + lengthLambda.transform(word));
        System.out.println("Ref     String::length          = " + lengthRef.transform(word));
        System.out.println("Ref     StringTools::reverse    = " + reverseRef.transform(word));
        System.out.println("Ref     tools::addPrefix        = " + prefixRef.transform(word));

        // default-метод then()
        Transformer<String, String> chain = reverseRef.then(prefixRef);
        System.out.println("then()  reverse -> prefix       = " + chain.transform(word));
        Transformer<String, Integer> chain2 = reverseRef.then(String::length);
        System.out.println("then()  reverse -> length       = " + chain2.transform(word));

        // static-метод identity()
        System.out.println("identity().transform(\"same\")    = " + Transformer.<String>identity().transform("same"));
        System.out.println();
    }

    // ---------- Завдання 3: конвеєр ----------
    static void task3Pipeline() {
        System.out.println("=== Завдання 3: конвеєр Predicate -> Function -> Consumer -> sum ===");

        List<Employee> employees = List.of(
                new Employee("Олена", "IT", 52000, 29),
                new Employee("Іван", "HR", 28000, 41),
                new Employee("Марія", "IT", 61000, 35),
                new Employee("Петро", "Sales", 35000, 24),
                new Employee("Софія", "IT", 45000, 31),
                new Employee("Андрій", "Sales", 30000, 38));

        Predicate<Employee> isIt = e -> "IT".equals(e.department());
        Function<Employee, Double> salaryWithBonus = e -> e.salary() * 1.10;   // премія 10%
        Consumer<Double> printer = v -> System.out.printf("  зарплата з премією: %.2f%n", v);

        System.out.println("Фільтр: відділ IT; перетворення: salary * 1.10");
        double total = Pipeline.run(employees, isIt, salaryWithBonus, printer);
        System.out.printf("Сума (агрегування): %.2f%n", total);

        // те саме через посилання на методи
        List<String> names = Pipeline.filterAndMap(employees, isIt, Employee::name);
        System.out.println("Імена (Employee::name): " + names);
        System.out.println();
    }

    // ---------- Завдання 4: композиція ----------
    static void task4Composition() {
        System.out.println("=== Завдання 4: andThen / compose, вплив порядку ===");

        int x = 5;
        System.out.println("Приклад 1 (x = " + x + "): f(x)=x+2, g(x)=x*3");
        System.out.println("  f.andThen(g) = g(f(x)) = (x+2)*3 = " + Composition.addThenMultiply(x));
        System.out.println("  f.compose(g) = f(g(x)) = (x*3)+2 = " + Composition.multiplyThenAdd(x));

        String s = "hello";
        System.out.println("Приклад 2 (s = \"" + s + "\"): reverse, exclaim");
        System.out.println("  reverse.andThen(exclaim) = " + Composition.reverseThenExclaim(s));
        System.out.println("  reverse.compose(exclaim) = " + Composition.exclaimThenReverse(s));
        System.out.println();
    }
}

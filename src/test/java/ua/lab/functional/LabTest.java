package ua.lab.functional;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class LabTest {

    private final List<Employee> data = List.of(
            new Employee("A", "IT", 1000, 20),
            new Employee("B", "HR", 2000, 30),
            new Employee("C", "IT", 3000, 40));

    @Test
    void filterAndMapKeepsOnlyMatchingElements() {
        List<String> names = Pipeline.filterAndMap(data, e -> "IT".equals(e.department()), Employee::name);
        assertEquals(List.of("A", "C"), names);
    }

    @Test
    void runReturnsSumOfMappedValues() {
        double sum = Pipeline.run(data, e -> "IT".equals(e.department()), e -> e.salary() * 2, v -> { });
        assertEquals(8000.0, sum, 1e-9);
    }

    @Test
    void runPassesEveryMappedValueToConsumer() {
        List<Double> seen = new ArrayList<>();
        Pipeline.run(data, e -> e.salary() > 1500, Employee::salary, seen::add);
        assertEquals(List.of(2000.0, 3000.0), seen);
    }

    @Test
    void runOnEmptyResultReturnsZero() {
        double sum = Pipeline.run(data, e -> false, Employee::salary, v -> fail("не має викликатись"));
        assertEquals(0.0, sum, 1e-9);
    }

    @Test
    void andThenAppliesFirstFunctionFirst() {
        assertEquals(21, Composition.addThenMultiply(5));   // (5+2)*3
    }

    @Test
    void composeAppliesArgumentFunctionFirst() {
        assertEquals(17, Composition.multiplyThenAdd(5));   // (5*3)+2
    }

    @Test
    void compositionOrderChangesStringResult() {
        assertEquals("olleh!", Composition.reverseThenExclaim("hello"));
        assertEquals("!olleh", Composition.exclaimThenReverse("hello"));
        assertNotEquals(Composition.reverseThenExclaim("hello"), Composition.exclaimThenReverse("hello"));
    }

    @Test
    void transformerThenChainsInOrder() {
        Transformer<String, String> reverse = StringTools::reverse;
        Transformer<String, String> chain = reverse.then(s -> s + "!");
        assertEquals("cba!", chain.transform("abc"));
    }

    @Test
    void transformerIdentityReturnsSameValue() {
        assertEquals("x", Transformer.<String>identity().transform("x"));
    }

    @Test
    void lambdaAndMethodReferenceGiveSameResult() {
        Transformer<String, Integer> lambda = s -> s.length();
        Transformer<String, Integer> ref = String::length;
        assertEquals(lambda.transform("test"), ref.transform("test"));
    }

    @Test
    void instanceMethodReferenceUsesObjectState() {
        Transformer<String, String> t = new StringTools("#")::addPrefix;
        assertEquals("#abc", t.transform("abc"));
    }
}

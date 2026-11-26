package ua.lab.functional;

/** Допоміжний клас для демонстрації посилань на статичні та екземплярні методи. */
public class StringTools {

    private final String prefix;

    public StringTools(String prefix) {
        this.prefix = prefix;
    }

    /** Статичний метод: розвертає рядок. */
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    /** Екземплярний метод: додає префікс, що належить об'єкту. */
    public String addPrefix(String s) {
        return prefix + s;
    }
}

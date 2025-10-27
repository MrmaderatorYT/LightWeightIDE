package examples;

import java.util.*;

/**
 * Приклад Java коду для демонстрації підсвічування синтаксису
 */
public class Example {
    private String name;
    private int value;

    public Example(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public void printInfo() {
        System.out.println("Name: " + name + ", Value: " + value);
    }

    public static void main(String[] args) {
        Example example = new Example("Test", 42);
        example.printInfo();

        // Цикл з виведенням чисел
        for (int i = 0; i < 10; i++) {
            System.out.println("Number: " + i);
        }

        // Робота з колекціями
        List<String> items = new ArrayList<>();
        items.add("Item 1");
        items.add("Item 2");
        items.add("Item 3");

        items.forEach(item -> System.out.println(item));
    }
}


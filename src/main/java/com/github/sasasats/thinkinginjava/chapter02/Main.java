package com.github.sasasats.thinkinginjava.chapter02;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        task1();
        task2And15();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10(args);
        task11();
        task12();
        task13And14();
        task16();
    }

    private static void task1() {
        Task1 task1 = new Task1();
        System.out.println(task1.getInteger());
        System.out.println(task1.getCharacter());
    }

    /**
     * Метод выводящий сообщение 'Привет, мир'
     */
    public static void task2And15() {
        System.out.println("Привет, мир");
    }

    private static void task3() {
        ATypeName aTypeName = new ATypeName();
    }

    private static void task4() {
        DataOnly dataOnly = new DataOnly();
    }

    private static void task5() {
        String template = "DataOnly fields: i = %d, d = %.2f, b = %b";
        DataOnly dataOnly = new DataOnly();
        dataOnly.i = 2;
        dataOnly.d = 3.14;
        dataOnly.b = true;
        String result = template.formatted(dataOnly.i, dataOnly.d, dataOnly.b);
        System.out.println(result);
    }

    private static void task6() {
        String template = "The string '%s' takes up %d bytes";
        String str = "Hello, world";
        String result = template.formatted(str, storage(str));
        System.out.println(result);
    }

    private static void task7() {
        System.out.println(StaticTest.i);
        Incrementable.increment();
        System.out.println(StaticTest.i);
    }

    private static void task8() {
        String template = "StaticTest st1.i = %d, st2 = %d";
        StaticTest st1 = new StaticTest();
        StaticTest st2 = new StaticTest();
        System.out.println(template.formatted(st1.i, st2.i));
        StaticTest.i++;
        System.out.println(template.formatted(st1.i, st2.i));
    }

    private static void task9() {
        List<Integer> integers = new ArrayList<>();
        int integer = 42;
        integers.add(integer);
        System.out.println(integers);
    }

    private static void task10(String[] args) {
        if (args.length != 0) {
            System.out.println(args[0]);
            System.out.println(args[1]);
            System.out.println(args[2]);
        }
    }

    private static void task11() {
        AllTheColorsOfTheRainbow allTheColorsOfTheRainbow =
            new AllTheColorsOfTheRainbow();
        System.out.println(
            allTheColorsOfTheRainbow.anIntegerRepresentingColors
        );
        allTheColorsOfTheRainbow.changeTheHueOfTheColor(13);
        System.out.println(
            allTheColorsOfTheRainbow.anIntegerRepresentingColors
        );
    }

    private static void task12() {
        HelloDate helloDate = new HelloDate();
        helloDate.sayHelloAndPrintDate();
    }

    private static void task13And14() {
        System.out.println("Command to see javadoc in Linux");
        System.out.println(
            "javadoc -d /tmp/javadoc *.java && xdg-open /tmp/javadoc/index.html"
        );
        Documentation1 documentation1 = new Documentation1();
        Documentation2 documentation2 = new Documentation2();
        Documentation3 documentation3 = new Documentation3();
    }

    private static void task16() {
        Overloading.demo();
    }

    private static int storage(String s) {
        return s.length() * 2;
    }
}

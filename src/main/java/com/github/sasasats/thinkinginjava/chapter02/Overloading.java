package com.github.sasasats.thinkinginjava.chapter02;

/**
 * Класс для демонстрации перегрузки.
 */
public class Overloading {

    /**
     * Метод создающий 5 деревьев и показывающий перегрузку конструктора и метода.
     */
    public static void demo() {
        for (int i = 0; i < 5; i++) {
            Tree t = new Tree(i);
            t.info();
            t.info("Перегруженный метод");
            // Перегруженный конструктор
            new Tree();
        }
    }
}

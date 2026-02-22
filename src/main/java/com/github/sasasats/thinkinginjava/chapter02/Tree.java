package com.github.sasasats.thinkinginjava.chapter02;

/**
 * Класс для создания и вывода информации о дереве.
 */
public class Tree {

    /**
     * Поле хранящее значение высоты дерева
     */
    public int height;

    /**
     * Конструктор по умолчанию создающий росток с высотой 0 метров.
     */
    public Tree() {
        System.out.println("Сажаем росток");
        height = 0;
    }

    /**
     * Перегруженный конструктор создающий дерево определенной высоты.
     * @param initialHeight высота дерева
     */
    public Tree(int initialHeight) {
        height = initialHeight;
        System.out.println("Создание нового дерева высотой %d м.".formatted(height));
    }

    /**
     * Метод выводящий информацию о дереве.
     */
    public void info() {
        System.out.println("Дерево высотой %d м.".formatted(height));
    }

    /**
     * Перегруженный метод выводящий дополнительную информацию и информацию о дереве.
     * @param s дополнительная информация
     */
    public void info(String s) {
        System.out.println("%s: Дерево высотой %d м.".formatted(s, height));
    }
}

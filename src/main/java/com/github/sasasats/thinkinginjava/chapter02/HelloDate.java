package com.github.sasasats.thinkinginjava.chapter02;

import java.util.Date;

/** Первая программа-пример книги.
 * Выводит строку и текущее число.
 * @author Брюс Эккель
 * @author www.MindView.net
 * @version 4.0
 */
public class HelloDate {

    /** Метод для вывода приветствия и числа
     * Выводит строку 'Привет, сегодня: ' и текущее число
     */
    public void sayHelloAndPrintDate() {
        System.out.println("Привет, сегодня: ");
        System.out.println(new Date());
    }
}

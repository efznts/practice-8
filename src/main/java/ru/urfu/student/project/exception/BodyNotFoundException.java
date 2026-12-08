package ru.urfu.student.project.exception;

// Проверяемое исключение (extends Exception):
// тело с таким названием не найдено. Его нужно либо обработать, либо объявить через throws.
public class BodyNotFoundException extends Exception {
    public BodyNotFoundException(String name) {
        super("Тело с названием \"" + name + "\" не найдено");
    }
}

package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.BodyNotFoundException;
import ru.urfu.student.project.model.Measurement;
import ru.urfu.student.project.service.Barrier;
import ru.urfu.student.project.service.BodyParser;
import ru.urfu.student.project.service.BodyStorage;
import ru.urfu.student.project.service.EnergyReport;

import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/*
 * Данные хранятся в файле bodies.json (рядом с программой).
 * При запуске программа читает его, а после каждого добавления или удаления
 * записывает заново, поэтому данные не пропадают после выхода.
 */
public class Main {
    static final Path FILE = Path.of("bodies.json");
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        BodyStorage storage;
        try {
            storage = new BodyStorage(FILE);
            System.out.println("Загружено тел из файла: " + storage.size());
        } catch (UncheckedIOException e) {
            System.out.println("Ошибка: " + e.getMessage() + ". Начинаем с пустого списка");
            storage = new BodyStorage(FILE.resolveSibling("bodies-new.json"));
        }

        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().trim();
            if (choice.equals("1")) {
                showReport(storage);
            } else if (choice.equals("2")) {
                addBody(storage);
            } else if (choice.equals("3")) {
                removeBody(storage);
            } else if (choice.equals("4")) {
                EnergyReport.checkBarrier(new Barrier(150000), storage.toArray());
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Нет такого пункта");
            }
        }
        System.out.println("Программа завершена");
    }

    static void printMenu() {
        System.out.println();
        System.out.println("1 - Показать отчёт");
        System.out.println("2 - Добавить тело");
        System.out.println("3 - Удалить тело");
        System.out.println("4 - Проверить барьер");
        System.out.println("0 - Выход");
        System.out.print("Выберите пункт: ");
    }

    static void showReport(BodyStorage storage) {
        if (storage.size() == 0) {
            System.out.println("Список пуст");
            return;
        }
        List<Measurement> list = EnergyReport.measureAll(storage.toArray());
        EnergyReport.print(list);
    }

    static void addBody(BodyStorage storage) {
        System.out.println("Формат: Stone;Камень;2;10  или  Car;Лада;1000;20;2  или  Ball;Мяч;0.5;4;0.1");
        System.out.print("Введите строку: ");
        String line = in.nextLine();
        try {
            storage.add(BodyParser.parse(line));
            System.out.println("Добавлено и сохранено в файл");
        } catch (NumberFormatException e) {
            System.out.println("Число записано неверно в строке: " + line);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("В строке не хватает данных: " + line);
        } catch (IllegalArgumentException e) {
            System.out.println("Недопустимые данные: " + e.getMessage());
        }
    }

    static void removeBody(BodyStorage storage) {
        System.out.print("Введите название тела: ");
        String name = in.nextLine();
        try {
            storage.remove(name);
            System.out.println("Удалено и сохранено в файл");
        } catch (BodyNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

package ru.urfu.student.project.service;

import ru.urfu.student.project.model.Ball;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.Car;
import ru.urfu.student.project.model.Stone;

// Создаёт тело из строки вида: тип;название;масса;скорость[;дополнительное]
// Примеры: Stone;Камень;2;10   Car;Лада;1000;20;2   Ball;Мяч;0.5;4;0.1
public class BodyParser {
    public static Body parse(String line) {
        String[] p = line.split(";");
        String type = p[0];
        String name = p[1];
        double mass = Double.parseDouble(p[2]);    // NumberFormatException, если не число
        double speed = Double.parseDouble(p[3]);

        if (type.equals("Stone")) {
            return new Stone(name, mass, speed);
        } else if (type.equals("Car")) {
            return new Car(name, mass, speed, Integer.parseInt(p[4]));   // нет p[4] - ArrayIndexOutOfBoundsException
        } else if (type.equals("Ball")) {
            return new Ball(name, mass, speed, Double.parseDouble(p[4]));
        }
        throw new IllegalArgumentException("Неизвестный тип тела: " + type);
    }
}

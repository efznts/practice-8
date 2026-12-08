package ru.urfu.student.project.service;

import ru.urfu.student.project.model.Ball;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.Car;
import ru.urfu.student.project.model.Stone;

public class BodyParser {
    public static Body parse(String line) {
        String[] p = line.split(";");
        String type = p[0];
        String name = p[1];
        double mass = Double.parseDouble(p[2]);
        double speed = Double.parseDouble(p[3]);

        if (type.equals("Stone")) {
            return new Stone(name, mass, speed);
        } else if (type.equals("Car")) {
            return new Car(name, mass, speed, Integer.parseInt(p[4]));
        } else if (type.equals("Ball")) {
            return new Ball(name, mass, speed, Double.parseDouble(p[4]));
        }
        throw new IllegalArgumentException("Неизвестный тип тела: " + type);
    }
}

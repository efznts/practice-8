package ru.urfu.student.project.repository;

import ru.urfu.student.project.model.Ball;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.Car;
import ru.urfu.student.project.model.Stone;

public record BodyData(String type, String name, double mass, double speed, String extra) {

    public static BodyData from(Body body) {
        return new BodyData(body.getType(), body.getName(), body.getMass(),
                body.getSpeed(), body.getExtra());
    }

    public Body toBody() {
        return switch (type) {
            case "Stone" -> new Stone(name, mass, speed);
            case "Car" -> new Car(name, mass, speed, Integer.parseInt(extra));
            case "Ball" -> new Ball(name, mass, speed, Double.parseDouble(extra));
            default -> throw new IllegalArgumentException("Неизвестный тип тела: " + type);
        };
    }
}

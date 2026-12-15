package ru.urfu.student.project.model;

public class Ball extends Body {
    private double radius;

    public Ball(String name, double mass, double speed, double radius) {
        super(name, mass, speed);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0");
        }
        this.radius = radius;
    }

    public double energy() {
        return 0.7 * getMass() * getSpeed() * getSpeed();
    }

    public String toString() {
        return "Шар " + super.toString() + ", радиус=" + radius + " м";
    }

    public String getType() {
        return "Ball";
    }

    public String getExtra() {
        return String.valueOf(radius);
    }
}

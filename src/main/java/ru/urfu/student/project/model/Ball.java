package ru.urfu.student.project.model;

// Катящийся шар: он ещё и вращается, поэтому E = 0.7 * m * v * v
public class Ball extends Body {
    private double radius;

    public Ball(String name, double mass, double speed, double radius) {
        super(name, mass, speed);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0");
        }
        this.radius = radius;
    }

    @Override
    public double energy() {
        return 0.7 * getMass() * getSpeed() * getSpeed();
    }

    @Override
    public String toString() {
        return "Шар " + super.toString() + ", радиус=" + radius + " м";
    }

    @Override
    public String getType() {
        return "Ball";
    }

    @Override
    public String getExtra() {
        return String.valueOf(radius);
    }
}

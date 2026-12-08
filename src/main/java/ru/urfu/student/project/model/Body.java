package ru.urfu.student.project.model;

public abstract class Body implements Comparable<Body> {
    private String name;
    private double mass;
    private double speed;

    public Body(String name, double mass, double speed) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Название не указано");
        }
        if (mass <= 0) {
            throw new IllegalArgumentException("Масса должна быть больше 0");
        }
        if (speed < 0) {
            throw new IllegalArgumentException("Скорость не может быть отрицательной");
        }
        this.name = name;
        this.mass = mass;
        this.speed = speed;
    }

    public abstract double energy();

    public abstract String getType();

    public abstract String getExtra();

    public EnergyLevel getLevel() {
        return EnergyLevel.of(energy());
    }

    @Override
    public int compareTo(Body other) {
        return Double.compare(this.energy(), other.energy());
    }

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getSpeed() {
        return speed;
    }

    @Override
    public String toString() {
        return name + ": масса=" + mass + " кг, скорость=" + speed + " м/с";
    }
}

package ru.urfu.student.project.model;

// Абстрактный класс: любое движущееся тело.
// Создать просто Body нельзя - только его наследников.
// Body implements Comparable<Body> - тела можно сравнивать по энергии.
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

    // у каждого наследника своя формула
    public abstract double energy();

    // нужны для сохранения в файл: тип тела и его дополнительное значение
    public abstract String getType();

    public abstract String getExtra();

    // уровень энергии этого тела
    public EnergyLevel getLevel() {
        return EnergyLevel.of(energy());
    }

    // сортировка по возрастанию энергии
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

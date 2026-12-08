package ru.urfu.student.project.model;

// Машина: к массе добавляется 70 кг на каждого пассажира
public class Car extends Body {
    private int passengers;

    public Car(String name, double mass, double speed, int passengers) {
        super(name, mass, speed);
        if (passengers < 0) {
            throw new IllegalArgumentException("Пассажиров не может быть меньше 0");
        }
        this.passengers = passengers;
    }

    @Override
    public double energy() {
        double totalMass = getMass() + passengers * 70;
        return totalMass * getSpeed() * getSpeed() / 2;
    }

    @Override
    public String toString() {
        return "Машина " + super.toString() + ", пассажиров=" + passengers;
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public String getExtra() {
        return String.valueOf(passengers);
    }
}

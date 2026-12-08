package ru.urfu.student.project.model;

// Обычное тело: E = m * v * v / 2
public class Stone extends Body {
    public Stone(String name, double mass, double speed) {
        super(name, mass, speed);
    }

    @Override
    public double energy() {
        return getMass() * getSpeed() * getSpeed() / 2;
    }

    @Override
    public String getType() {
        return "Stone";
    }

    @Override
    public String getExtra() {
        return "";
    }
}

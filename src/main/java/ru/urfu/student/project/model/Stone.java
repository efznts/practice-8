package ru.urfu.student.project.model;

public class Stone extends Body {
    public Stone(String name, double mass, double speed) {
        super(name, mass, speed);
    }

    public double energy() {
        return getMass() * getSpeed() * getSpeed() / 2;
    }

    public String getType() {
        return "Stone";
    }

    public String getExtra() {
        return "";
    }
}

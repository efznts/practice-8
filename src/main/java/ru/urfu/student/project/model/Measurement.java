package ru.urfu.student.project.model;

public record Measurement(String name, double energy, EnergyLevel level)
        implements Comparable<Measurement> {

    public Measurement {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Название не указано");
        }
        if (energy < 0) {
            throw new IllegalArgumentException("Энергия не может быть отрицательной");
        }
    }

    @Override
    public int compareTo(Measurement other) {
        return Double.compare(this.energy, other.energy);
    }
}

package ru.urfu.student.project.model;

// Уровень энергии тела. Вариантов всего три, поэтому это enum.
// У каждого уровня два дополнительных поля: название и верхняя граница энергии.
public enum EnergyLevel {
    LOW("низкая", 1000),
    MEDIUM("средняя", 150000),
    HIGH("высокая", Double.POSITIVE_INFINITY);

    private final String title;
    private final double limit;   // энергия меньше limit - значит этот уровень

    EnergyLevel(String title, double limit) {
        this.title = title;
        this.limit = limit;
    }

    public String getTitle() {
        return title;
    }

    public double getLimit() {
        return limit;
    }

    // определяет уровень по энергии
    public static EnergyLevel of(double energy) {
        for (EnergyLevel level : values()) {
            if (energy < level.limit) {
                return level;
            }
        }
        return HIGH;
    }
}

package ru.urfu.student.project.model;

// Результат измерения энергии. Один раз посчитали - дальше он не меняется,
// поэтому это запись (record). Если энергия тела изменилась,
// создаём новую запись, а старую не трогаем.
//
// Запись нельзя от кого-то наследовать (extends), но интерфейс реализовать можно.
// Здесь Comparable, чтобы записи можно было сортировать по энергии.
public record Measurement(String name, double energy, EnergyLevel level)
        implements Comparable<Measurement> {

    // проверка данных при создании записи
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

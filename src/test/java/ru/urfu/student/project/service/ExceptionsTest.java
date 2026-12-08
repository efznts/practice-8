package ru.urfu.student.project.service;

import org.junit.jupiter.api.Test;
import ru.urfu.student.project.exception.BodyNotFoundException;
import ru.urfu.student.project.exception.EnergyLimitException;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.Car;
import ru.urfu.student.project.model.EnergyLevel;
import ru.urfu.student.project.model.Stone;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptionsTest {
    @Test
    public void testParseOk() {
        Body b = BodyParser.parse("Stone;Камень;2;10");
        assertEquals(100, b.energy(), 0.0001);
    }

    @Test
    public void testParseNotNumber() {
        assertThrows(NumberFormatException.class, () -> BodyParser.parse("Stone;Камень;abc;10"));
    }

    @Test
    public void testParseMissingData() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> BodyParser.parse("Car;Лада;1000;20"));
    }

    @Test
    public void testParseWrongMass() {
        assertThrows(IllegalArgumentException.class, () -> BodyParser.parse("Stone;Камень;-5;10"));
    }

    @Test
    public void testFindByName() throws BodyNotFoundException {
        BodyStorage storage = new BodyStorage();
        storage.add(new Stone("Камень", 2, 10));
        assertEquals("Камень", storage.findByName("Камень").getName());
    }

    @Test
    public void testNotFound() {
        BodyStorage storage = new BodyStorage();
        BodyNotFoundException e = assertThrows(BodyNotFoundException.class,
                () -> storage.findByName("Трактор"));
        assertEquals("Тело с названием \"Трактор\" не найдено", e.getMessage());
    }

    @Test
    public void testBarrierLimit() {
        Barrier barrier = new Barrier(150000);
        Body lada = new Car("Лада", 1000, 20, 2);   // 228000
        assertThrows(EnergyLimitException.class, () -> barrier.stop(lada));
        assertDoesNotThrow(() -> barrier.stop(new Stone("Камень", 2, 10)));
    }

    @Test
    public void testCheckBarrierCount() {
        Body[] bodies = {new Car("Лада", 1000, 20, 2), new Stone("Камень", 2, 10)};
        assertEquals(1, EnergyReport.checkBarrier(new Barrier(150000), bodies));
    }

    @Test
    public void testLevel() {
        assertEquals(EnergyLevel.HIGH, new Car("Лада", 1000, 20, 2).getLevel());
    }
}

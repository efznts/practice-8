package ru.urfu.student.project.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.student.project.exception.BodyNotFoundException;
import ru.urfu.student.project.model.Ball;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.Car;
import ru.urfu.student.project.model.Stone;
import ru.urfu.student.project.service.BodyStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonBodyRepositoryTest {
    @Test
    public void testSaveAndLoad(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("bodies.json");
        List<Body> bodies = List.of(
                new Stone("Камень", 2, 10),
                new Car("Лада", 1000, 20, 2),
                new Ball("Мяч", 0.5, 4, 0.1));

        JsonBodyRepository.save(file, bodies);
        List<Body> loaded = JsonBodyRepository.load(file);

        assertEquals(3, loaded.size());
        assertEquals("Камень", loaded.get(0).getName());
        assertEquals(228000, loaded.get(1).energy(), 0.0001);
        assertEquals(5.6, loaded.get(2).energy(), 0.0001);
    }

    @Test
    public void testNoFile(@TempDir Path dir) throws IOException {
        assertTrue(JsonBodyRepository.load(dir.resolve("none.json")).isEmpty());
    }

    @Test
    public void testStorageRestoresData(@TempDir Path dir) throws BodyNotFoundException {
        Path file = dir.resolve("bodies.json");

        BodyStorage first = new BodyStorage(file);
        first.add(new Stone("Камень", 2, 10));
        first.add(new Car("Лада", 1000, 20, 2));
        first.remove("Камень");

        // "новый запуск": создаём хранилище заново, данные должны вернуться из файла
        BodyStorage second = new BodyStorage(file);
        assertEquals(1, second.size());
        assertEquals("Лада", second.findByName("Лада").getName());
    }
}

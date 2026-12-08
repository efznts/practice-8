package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.BodyNotFoundException;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.repository.JsonBodyRepository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Хранит список тел. Если указан файл, то при создании читает из него данные,
// а после каждого изменения записывает их обратно.
public class BodyStorage {
    private List<Body> bodies = new ArrayList<>();
    private Path file;   // null - работаем без файла, только в памяти

    public BodyStorage() {
    }

    public BodyStorage(Path file) {
        this.file = file;
        try {
            bodies.addAll(JsonBodyRepository.load(file));
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл " + file, e);
        }
    }

    public void add(Body body) {
        bodies.add(body);
        save();
    }

    public void remove(String name) throws BodyNotFoundException {
        bodies.remove(findByName(name));
        save();
    }

    public Body findByName(String name) throws BodyNotFoundException {
        for (Body b : bodies) {
            if (b.getName().equals(name)) {
                return b;
            }
        }
        throw new BodyNotFoundException(name);
    }

    public Body[] toArray() {
        return bodies.toArray(new Body[0]);
    }

    public int size() {
        return bodies.size();
    }

    private void save() {
        if (file == null) {
            return;
        }
        try {
            JsonBodyRepository.save(file, bodies);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось сохранить данные в файл " + file, e);
        }
    }
}

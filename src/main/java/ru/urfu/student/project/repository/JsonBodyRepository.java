package ru.urfu.student.project.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.student.project.model.Body;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonBodyRepository {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static List<Body> load(Path file) throws IOException {
        List<Body> result = new ArrayList<>();
        if (!Files.exists(file) || Files.size(file) == 0) {
            return result;
        }
        List<BodyData> items = MAPPER.readValue(file.toFile(), new TypeReference<List<BodyData>>() {});
        for (BodyData data : items) {
            result.add(data.toBody());
        }
        return result;
    }

    public static void save(Path file, List<Body> bodies) throws IOException {
        List<BodyData> items = new ArrayList<>();
        for (Body b : bodies) {
            items.add(BodyData.from(b));
        }
        MAPPER.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), items);
    }
}

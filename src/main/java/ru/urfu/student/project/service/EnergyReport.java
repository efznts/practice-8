package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.EnergyLimitException;
import ru.urfu.student.project.model.Body;
import ru.urfu.student.project.model.EnergyLevel;
import ru.urfu.student.project.model.Measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// Рабочие сценарии: измерить тела, отсортировать, посчитать по уровням, проверить барьер.
public class EnergyReport {

    public static Measurement measure(Body body) {
        return new Measurement(body.getName(), body.energy(), body.getLevel());
    }

    public static List<Measurement> measureAll(Body[] bodies) {
        List<Measurement> result = new ArrayList<>();
        for (Body b : bodies) {
            result.add(measure(b));
        }
        Collections.sort(result);
        return result;
    }

    public static Map<EnergyLevel, Integer> countByLevel(List<Measurement> list) {
        Map<EnergyLevel, Integer> counts = new EnumMap<>(EnergyLevel.class);
        for (EnergyLevel level : EnergyLevel.values()) {
            counts.put(level, 0);
        }
        for (Measurement m : list) {
            counts.put(m.level(), counts.get(m.level()) + 1);
        }
        return counts;
    }

    public static String advice(EnergyLevel level) {
        return switch (level) {
            case LOW -> "Безопасно";
            case MEDIUM -> "Нужна осторожность";
            case HIGH -> "Опасно, нужна защита";
        };
    }

    public static void print(List<Measurement> list) {
        for (Measurement m : list) {
            System.out.println(m.name() + ": E = " + m.energy() + " Дж, уровень "
                    + m.level().getTitle() + " - " + advice(m.level()));
        }
    }

    // Проверяем каждое тело на барьере.
    // Непроверяемое исключение EnergyLimitException обрабатываем здесь,
    // поэтому одно "слишком сильное" тело не останавливает проверку остальных.
    // Возвращает, сколько тел барьер выдержал.
    public static int checkBarrier(Barrier barrier, Body[] bodies) {
        int stopped = 0;
        for (Body b : bodies) {
            try {
                barrier.stop(b);
                System.out.println("Барьер остановил: " + b.getName());
                stopped++;
            } catch (EnergyLimitException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        return stopped;
    }
}

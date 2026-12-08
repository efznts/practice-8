package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.EnergyLimitException;
import ru.urfu.student.project.model.Body;

// Барьер, который может остановить тело, если энергия не больше допустимой
public class Barrier {
    private double maxEnergy;

    public Barrier(double maxEnergy) {
        if (maxEnergy <= 0) {
            throw new IllegalArgumentException("Допустимая энергия должна быть больше 0");
        }
        this.maxEnergy = maxEnergy;
    }

    public double getMaxEnergy() {
        return maxEnergy;
    }

    public void stop(Body body) {
        if (body.energy() > maxEnergy) {
            throw new EnergyLimitException(body.getName(), body.energy(), maxEnergy);
        }
    }
}

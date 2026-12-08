package ru.urfu.student.project.exception;

public class EnergyLimitException extends RuntimeException {
    public EnergyLimitException(String bodyName, double energy, double limit) {
        super("Барьер не выдержит тело \"" + bodyName + "\": энергия " + energy
                + " Дж больше допустимой " + limit + " Дж");
    }
}

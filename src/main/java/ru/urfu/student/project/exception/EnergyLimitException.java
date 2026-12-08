package ru.urfu.student.project.exception;

// Непроверяемое исключение (extends RuntimeException):
// энергия тела больше, чем может выдержать барьер. Это нарушение правила предметной области.
public class EnergyLimitException extends RuntimeException {
    public EnergyLimitException(String bodyName, double energy, double limit) {
        super("Барьер не выдержит тело \"" + bodyName + "\": энергия " + energy
                + " Дж больше допустимой " + limit + " Дж");
    }
}
